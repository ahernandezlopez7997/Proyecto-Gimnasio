package es.safareyes.gimnasio.security;

import es.safareyes.gimnasio.servicios.UsuarioService;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(UsuarioService detallesService,
                                                PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider proveedor = new DaoAuthenticationProvider(detallesService);
        proveedor.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(proveedor);
    }

    @Bean
    @Order(3)
    SecurityFilterChain cadenaApi(HttpSecurity http,
                                  JWTService jwtService,
                                  UsuarioService usuarioService) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/usuarios/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/usuarios/registro").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/planes").permitAll()
                        .requestMatchers(HttpMethod.GET, "/actividades").permitAll()
                        .requestMatchers(HttpMethod.GET, "/socios/me", "/socios/me/cuotas", "/socios/me/reservas")
                        .hasRole("SOCIO")
                        .requestMatchers(HttpMethod.POST, "/socios").hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.GET, "/socios/filtro").hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.GET, "/socios/{id}", "/socios/{id}/cuotas")
                        .hasAnyRole("ADMIN", "RECEPCION", "SOCIO")
                        .requestMatchers(HttpMethod.PUT, "/socios/{id}").hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.PATCH, "/socios/{id}/estado").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/cuotas/generar").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/cuotas/pagar").hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.GET, "/cuotas/pendientes").hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.GET, "/cuotas/informes/ingresos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/accesos/entrada", "/accesos/salida")
                        .hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.GET, "/accesos/aforo").hasAnyRole("ADMIN", "RECEPCION")
                        .requestMatchers(HttpMethod.POST, "/actividades/*/reservas").hasRole("SOCIO")
                        )
                .addFilterBefore(new JWTFilter(jwtService, usuarioService),
                        UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    @Order(2)
    SecurityFilterChain cadenaIntegracion(HttpSecurity http,
                                          ApiKeyFilter apiKeyFilter) throws Exception {
        return http
                .securityMatcher("/api/v1/integracion/**")
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth.anyRequest().hasRole("INTEGRACION"))
                .addFilterBefore(apiKeyFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .build();
    }
    @Bean
    FilterRegistrationBean<ApiKeyFilter> registroApiKeyFilter(ApiKeyFilter filtro) {
        FilterRegistrationBean<ApiKeyFilter> registro = new FilterRegistrationBean<>(filtro);
        registro.setEnabled(false);
        return registro;
    }

}
