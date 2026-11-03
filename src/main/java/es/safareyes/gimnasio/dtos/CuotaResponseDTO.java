package es.safareyes.gimnasio.dtos;

public record CuotaResponseDTO(
        Integer id,
        Double precio,
        String fecha,
        String fechaPago,
        Boolean estado,
        PlanResponseDTO plan,
        SocioResponseDTO idSocio
) {
}
