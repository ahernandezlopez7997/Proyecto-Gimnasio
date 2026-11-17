DROP TABLE IF EXISTS "reserva" CASCADE;
DROP TABLE IF EXISTS "acceso" CASCADE;
DROP TABLE IF EXISTS "cuota" CASCADE;
DROP TABLE IF EXISTS "actividad" CASCADE;
DROP TABLE IF EXISTS "socio" CASCADE;
DROP TABLE IF EXISTS "plan" CASCADE;
DROP TABLE IF EXISTS "monitor" CASCADE;
DROP TABLE IF EXISTS "usuario" CASCADE;

CREATE TABLE "socio"
(
    "id"         SERIAL       NOT NULL, -- tambien sirve poner "id" serial not null primary key y ahorras el alter table
    "dni"        VARCHAR(255) NOT NULL,
    "telefono"   INTEGER      NOT NULL,
    "fecha_alta" TIMESTAMP(0),
    "matricula"  VARCHAR(255) NOT NULL,
    "estado"     BOOLEAN      NOT NULL,
    "id_usuario" INTEGER      NOT NULL,
    "id_plan"    INTEGER      NOT NULL
);
ALTER TABLE
    "socio"
    ADD PRIMARY KEY ("id");
ALTER TABLE
    "socio"
    ADD CONSTRAINT "socio_dni_unique" UNIQUE ("dni");
ALTER TABLE
    "socio"
    ADD CONSTRAINT "socio_matricula_unique" UNIQUE ("matricula");
CREATE TABLE "plan"
(
    "id"             SERIAL       NOT NULL,
    "tipo"           INTEGER      NOT NULL,
    "precio_mensual" FLOAT(53)    NOT NULL,
    "nombre"         VARCHAR(255) NOT NULL
);
ALTER TABLE
    "plan"
    ADD PRIMARY KEY ("id");
CREATE TABLE "cuota"
(
    "id"         SERIAL    NOT NULL,
    "precio"     FLOAT(53) NOT NULL,
    "estado"     BOOLEAN   NOT NULL,
    "fecha"      TIMESTAMP(0),
    "fecha_pago" TIMESTAMP(0),
    "id_plan"    INTEGER   NOT NULL,
    "id_socio"   INTEGER   NOT NULL
);
ALTER TABLE
    "cuota"
    ADD PRIMARY KEY ("id");
CREATE TABLE "acceso"
(
    "id"                 SERIAL  NOT NULL,
    "fecha_hora_entrada" TIMESTAMP(0),
    "fecha_hora_salida"  TIMESTAMP(0),
    "aforo"              INTEGER,
    "permiso"            VARCHAR(255) CHECK
        ("permiso" IN ('PERMITIDO', 'INACTIVO', 'CUOTA_PENDIENTE', 'YA_DENTRO', 'AFORO_COMPLETO')),
    "id_socio"           INTEGER NOT NULL
);
ALTER TABLE
    "acceso"
    ADD PRIMARY KEY ("id");
CREATE TABLE "actividad"
(
    "id"         SERIAL       NOT NULL,
    "nombre"     VARCHAR(255) NOT NULL,
    "fecha_hora" TIMESTAMP(0),
    "duracion"   TIMESTAMP(0),
    "sala"       INTEGER      NOT NULL,
    "plazas"     INTEGER      NOT NULL,
    "id_monitor" INTEGER      NOT NULL
);
ALTER TABLE
    "actividad"
    ADD PRIMARY KEY ("id");
CREATE TABLE "reserva"
(
    "id"            SERIAL  NOT NULL,
    "fecha_reserva" TIMESTAMP(0),
    "id_socio"      INTEGER NOT NULL,
    "id_actividad"  INTEGER NOT NULL
);
ALTER TABLE
    "reserva"
    ADD PRIMARY KEY ("id");
CREATE TABLE "usuario"
(
    "id"        SERIAL                             NOT NULL,
    "nombre"    VARCHAR(255)                       NOT NULL,
    "apellidos" VARCHAR(255)                       NOT NULL,
    "username"  VARCHAR(255)                       NOT NULL,
    "email"     VARCHAR(255)                       NOT NULL,
    "password"  VARCHAR(255)                       NOT NULL,
    "rol"       VARCHAR(255) CHECK
        ("rol" IN ('ADMIN', 'RECEPCION', 'SOCIO'))
);
ALTER TABLE
    "usuario"
    ADD PRIMARY KEY ("id");
ALTER TABLE
    "usuario"
    ADD CONSTRAINT "usuario_email_unique" UNIQUE ("email");
CREATE TABLE "monitor"
(
    "id"        SERIAL       NOT NULL,
    "nombre"    VARCHAR(255) NOT NULL,
    "apellidos" VARCHAR(255) NOT NULL
);
ALTER TABLE
    "monitor"
    ADD PRIMARY KEY ("id");
ALTER TABLE
    "reserva"
    ADD CONSTRAINT "reserva_id_actividad_foreign" FOREIGN KEY ("id_actividad") REFERENCES "actividad" ("id");
ALTER TABLE
    "cuota"
    ADD CONSTRAINT "cuota_id_plan_foreign" FOREIGN KEY ("id_plan") REFERENCES "plan" ("id");
ALTER TABLE
    "reserva"
    ADD CONSTRAINT "reserva_id_socio_foreign" FOREIGN KEY ("id_socio") REFERENCES "socio" ("id");
ALTER TABLE
    "actividad"
    ADD CONSTRAINT "actividad_id_monitor_foreign" FOREIGN KEY ("id_monitor") REFERENCES "monitor" ("id");
ALTER TABLE
    "acceso"
    ADD CONSTRAINT "acceso_id_socio_foreign" FOREIGN KEY ("id_socio") REFERENCES "socio" ("id");
ALTER TABLE
    "socio"
    ADD CONSTRAINT "socio_id_usuario_foreign" FOREIGN KEY ("id_usuario") REFERENCES "usuario" ("id");
ALTER TABLE
    "socio"
    ADD CONSTRAINT "socio_id_plan_foreign" FOREIGN KEY ("id_plan") REFERENCES "plan" ("id");
ALTER TABLE
    "cuota"
    ADD CONSTRAINT "cuota_id_socio_foreign" FOREIGN KEY ("id_socio") REFERENCES "socio" ("id");


-- =====================================================================
-- DATOS DE PRUEBA
-- "Hoy" en los datos = lunes 2024-06-10 (mes en curso: junio 2024)
-- =====================================================================

-- 1. Tablas independientes (Padres)

-- Usuarios: 1 admin (director), 2 recepcionistas, 10 socios y 2 usuarios sin rol (aun no son socios)
INSERT INTO "usuario" ("nombre", "apellidos", "username", "email", "password", "rol")
VALUES ('Carlos', 'Ruiz Aguilar', 'CarlosRuiz', 'carlos.ruiz@fitzone.com', 'pass1234', 'ADMIN'),         -- 1
       ('Elena', 'Sánchez Cano', 'ElenaSC', 'elena.sanchez@fitzone.com', 'pass1234', 'RECEPCION'),      -- 2
       ('Javier', 'Díaz Castro', 'JaviDC', 'javier.diaz@fitzone.com', 'pass1234', 'RECEPCION'),         -- 3
       ('Laura', 'Martínez Ruiz', 'LauMR', 'laura.mtz@email.com', 'pass1234', 'SOCIO'),                 -- 4  -> socio 1
       ('David', 'Fernández López', 'DavidFL', 'david.fdez@email.com', 'pass1234', 'SOCIO'),            -- 5  -> socio 2
       ('Manuel', 'Romero Torres', 'ManuRT', 'manuel.romero@email.com', 'pass1234', 'SOCIO'),           -- 6  -> socio 3
       ('Sofía', 'Navarro Gil', 'SofiNG', 'sofia.navarro@email.com', 'pass1234', 'SOCIO'),              -- 7  -> socio 4
       ('Lucía', 'Serrano Marín', 'LucySM', 'lucia.serrano@email.com', 'pass1234', 'SOCIO'),            -- 8  -> socio 5
       ('Adrián', 'Molina Ortega', 'AdriMO', 'adrian.molina@email.com', 'pass1234', 'SOCIO'),           -- 9  -> socio 6
       ('Carmen', 'Morales Delgado', 'CarmenMD', 'carmen.morales@email.com', 'pass1234', 'SOCIO'),      -- 10 -> socio 7
       ('Álvaro', 'Ortiz Vidal', 'AlvaroOV', 'alvaro.ortiz@email.com', 'pass1234', 'SOCIO'),            -- 11 -> socio 8
       ('Inés', 'Jiménez Cruz', 'InesJC', 'ines.jimenez@email.com', 'pass1234', 'SOCIO'),               -- 12 -> socio 9
       ('Iván', 'Campos León', 'IvanCL', 'ivan.campos@email.com', 'pass1234', 'SOCIO'),                 -- 13 -> socio 10
       ('Antonio', 'Hernández Romero', 'TonyHR', 'tony.hernandez@email.com', 'pass1234', null),         -- 14 (no socio)
       ('Irene', 'Castillo Vera', 'IreneCV', 'irene.castillo@email.com', 'pass1234', null);             -- 15 (no socio)

-- Solo hay dos planes: Basico (sala de musculacion) y Premium (musculacion + clases dirigidas)
INSERT INTO "plan" ("tipo", "precio_mensual", "nombre")
VALUES (1, 29.99, 'Básico'),     -- 1
       (2, 49.99, 'Premium');    -- 2

INSERT INTO "monitor" ("nombre", "apellidos")
VALUES ('Diego', 'Herrera Pons'),
       ('Alicia', 'Montero Gil'),
       ('Pablo', 'Ibáñez Vega'),
       ('Marta', 'Rubio Prieto'),
       ('Gonzalo', 'Blanco Cruz'),
       ('Nuria', 'Vidal Ortiz'),
       ('Raúl', 'Campos Marín'),
       ('Silvia', 'Guerrero Sanz'),
       ('Alberto', 'Lozano Bravo'),
       ('Rocío', 'Garrido Calvo');

-- 2. Socio (Depende de Usuario y Plan)
-- Relación 1:N: cada socio tiene un único plan actual (id_plan)
-- DNI con letra correcta (resto del numero entre 23). Cada socio apunta a un usuario con rol SOCIO.
INSERT INTO "socio" ("dni", "telefono", "fecha_alta", "matricula", "estado", "id_usuario", "id_plan")
VALUES ('12345678Z', 600111222, '2024-01-10 09:00:00', '1234BCD', true, 4, 2),    -- 1 Laura: Premium, al corriente
       ('23456789D', 600222333, '2024-01-15 10:30:00', '2345FGH', true, 5, 1),    -- 2 David: Básico, al corriente
       ('34567890V', 600333444, '2024-02-01 11:15:00', '3456JKL', true, 6, 2),    -- 3 Manuel: Premium, al corriente
       ('45678901G', 600444555, '2024-02-10 16:00:00', '4567MNP', false, 7, 1),   -- 4 Sofía: inactiva por impago (3 cuotas sin pagar)
       ('56789012B', 600555666, '2024-03-05 18:20:00', '5678RST', true, 8, 2),    -- 5 Lucía: Premium, cuota de junio pendiente
       ('67890123B', 600666777, '2024-03-12 12:00:00', '6789VWX', true, 9, 2),    -- 6 Adrián: cambió de Básico a Premium en mayo
       ('78901234X', 600777888, '2024-04-01 08:45:00', '7890BBL', true, 10, 2),   -- 7 Carmen: Premium, al corriente
       ('89012345E', 600888999, '2024-04-18 17:30:00', '8901CDF', true, 11, 1),   -- 8 Álvaro: Básico, al corriente
       ('90123456A', 600999000, '2024-05-20 14:00:00', '9012GHJ', true, 12, 2),   -- 9 Inés: Premium, alta en mayo (primera cuota en junio)
       ('01234567L', 600000111, '2024-01-20 19:10:00', '0123KLM', false, 13, 1);  -- 10 Iván: baja voluntaria a finales de mayo

-- 3. Actividad (Depende de Monitor). Todas son futuras respecto a "hoy" (2024-06-10)
INSERT INTO "actividad" ("nombre", "fecha_hora", "duracion", "sala", "plazas", "id_monitor")
VALUES ('Spinning Intensivo', '2024-06-11 10:00:00', '2024-06-11 00:45:00', 1, 20, 1),     -- 1
       ('Yoga Flow', '2024-06-11 18:30:00', '2024-06-11 01:00:00', 3, 15, 2),             -- 2
       ('Pilates Avanzado', '2024-06-12 09:30:00', '2024-06-12 00:55:00', 3, 12, 4),      -- 3
       ('Body Pump', '2024-06-12 19:00:00', '2024-06-12 00:50:00', 2, 25, 3),             -- 4
       ('Crossfit Express', '2024-06-13 17:00:00', '2024-06-13 01:00:00', 4, 15, 5),      -- 5
       ('Zumba Dance', '2024-06-13 19:00:00', '2024-06-13 00:50:00', 1, 30, 6),           -- 6
       ('Aquagym', '2024-06-14 11:30:00', '2024-06-14 00:45:00', 5, 18, 7),               -- 7
       ('Boxeo Funcional', '2024-06-14 20:00:00', '2024-06-14 01:15:00', 4, 16, 8),       -- 8
       ('GAP (Glúteos/Abs/Pierna)', '2024-06-14 18:30:00', '2024-06-14 00:45:00', 2, 20, 9), -- 9
       ('Cycling Mañana', '2024-06-15 08:30:00', '2024-06-15 00:45:00', 1, 20, 10);       -- 10

-- 4. Cuota (Depende de Plan y Socio)
-- Una cuota por socio y mes, generada el día 1 con el precio del plan vigente. estado: true = pagada.
-- Abril, mayo y junio de 2024. Socios dados de alta tras el día 1 empiezan en el mes siguiente.
INSERT INTO "cuota" ("precio", "estado", "fecha", "fecha_pago", "id_plan", "id_socio")
VALUES
    -- Socio 1 (Premium)
    (49.99, true, '2024-01-01 00:00:00', '2024-04-02 09:15:00', 2, 1),
    (49.99, true, '2024-02-01 00:00:00', '2024-05-03 10:00:00', 2, 1),
    (49.99, true, '2024-03-01 00:00:00', '2024-06-02 11:30:00', 2, 1),
    -- Socio 2 (Básico)
    (29.99, true, '2024-01-01 00:00:00', '2024-04-01 12:00:00', 1, 2),
    (29.99, true, '2024-02-01 00:00:00', '2024-05-02 08:30:00', 1, 2),
    (29.99, true, '2024-03-01 00:00:00', '2024-06-03 09:45:00', 1, 2),
    -- Socio 3 (Premium)
    (49.99, true, '2024-02-01 00:00:00', '2024-04-04 17:20:00', 2, 3),
    (49.99, true, '2024-03-01 00:00:00', '2024-05-02 16:40:00', 2, 3),
    (49.99, true, '2024-04-01 00:00:00', '2024-06-01 10:05:00', 2, 3),
    -- Socio 4 (Básico): tres cuotas sin pagar -> inactiva
    (29.99, false, '2024-04-01 00:00:00', null, 1, 4),
    (29.99, false, '2024-05-01 00:00:00', null, 1, 4),
    (29.99, false, '2024-06-01 00:00:00', null, 1, 4),
    -- Socio 5 (Premium): junio pendiente
    (49.99, true, '2024-03-01 00:00:00', '2024-04-05 13:10:00', 2, 5),
    (49.99, true, '2024-04-01 00:00:00', '2024-05-06 18:00:00', 2, 5),
    (49.99, false, '2024-05-01 00:00:00', null, 2, 5),
    -- Socio 6: Básico en abril, cambio a Premium visible desde la cuota de mayo
    (29.99, true, '2024-03-01 00:00:00', '2024-04-03 11:20:00', 1, 6),
    (49.99, true, '2024-04-01 00:00:00', '2024-05-02 12:45:00', 2, 6),
    (49.99, true, '2024-05-01 00:00:00', '2024-06-04 08:10:00', 2, 6),
    -- Socio 7 (Premium)
    (49.99, true, '2024-04-01 00:00:00', '2024-04-02 19:00:00', 2, 7),
    (49.99, true, '2024-05-01 00:00:00', '2024-05-01 08:00:00', 2, 7),
    (49.99, true, '2024-06-01 00:00:00', '2024-06-02 17:30:00', 2, 7),
    -- Socio 8 (Básico): alta el 18 de abril, primera cuota en mayo
    (29.99, true, '2024-04-01 00:00:00', '2024-05-03 14:25:00', 1, 8),
    (29.99, true, '2024-05-01 00:00:00', '2024-06-05 10:50:00', 1, 8),
    -- Socio 9 (Premium): alta el 20 de mayo, primera cuota en junio
    (49.99, true, '2024-05-01 00:00:00', '2024-06-03 16:15:00', 2, 9),
    -- Socio 10 (Básico): baja a finales de mayo, sin cuota de junio
    (29.99, true, '2024-01-01 00:00:00', '2024-04-02 20:00:00', 1, 10),
    (29.99, true, '2024-05-01 00:00:00', '2024-05-06 19:30:00', 1, 10);

-- 5. Acceso (Depende de Socio)
-- Se guardan todos los intentos, también los rechazados (sin entrada ni salida, con el motivo en "permiso").
-- Entradas de hoy sin fecha_hora_salida = socios que están dentro del gimnasio ahora mismo (ids 6 a 10).
-- Los valores de aforo son orientativos.
INSERT INTO "acceso" ("fecha_hora_entrada", "fecha_hora_salida", "aforo", "permiso", "id_socio")
VALUES
    -- Histórico (ya salieron)
    ('2024-06-07 18:00:00', '2024-06-07 19:30:00', 74, 'PERMITIDO', 1),
    ('2024-06-07 18:10:00', '2024-06-07 19:15:00', 75, 'PERMITIDO', 6),
    ('2024-06-08 10:00:00', '2024-06-08 11:45:00', 40, 'PERMITIDO', 7),
    -- Hoy, ya salieron
    ('2024-06-10 07:30:00', '2024-06-10 08:45:00', 18, 'PERMITIDO', 3),
    ('2024-06-10 12:30:00', '2024-06-10 13:45:00', 45, 'PERMITIDO', 6),
    -- Hoy, dentro ahora mismo (sin salida)
    ('2024-06-10 17:30:00', null, 62, 'PERMITIDO', 1),
    ('2024-06-10 17:45:00', null, 71, 'PERMITIDO', 2),
    ('2024-06-10 18:05:00', null, 84, 'PERMITIDO', 7),
    ('2024-06-10 18:10:00', null, 85, 'PERMITIDO', 8),
    ('2024-06-10 18:20:00', null, 98, 'PERMITIDO', 9),
    -- Intentos rechazados
    ('2024-06-10 18:10:00', null, 103, 'YA_DENTRO', 9),           -- Inés ya está dentro y vuelve a pasar el DNI
    (null, null, 95, 'INACTIVO', 4),             -- Sofía: socia inactiva por impago
    (null, null, 100, 'CUOTA_PENDIENTE', 5),     -- Lucía: no ha pagado la cuota de junio
    (null, null, 101, 'INACTIVO', 10),           -- Iván: se dio de baja
    (null, null, 150, 'AFORO_COMPLETO', 3);      -- Manuel: aforo máximo (150) alcanzado

-- 6. Reserva (Depende de Socio y Actividad)
-- Solo socios Premium, activos y al corriente de pago (1, 3, 6, 7, 9). Máximo 3 reservas futuras por socio,
-- sin repetir clase. El id lo genera SERIAL.
INSERT INTO "reserva" ("fecha_reserva", "id_socio", "id_actividad")
VALUES ('2024-06-05 10:00:00', 1, 1),
       ('2024-06-06 18:20:00', 1, 4),
       ('2024-06-09 12:00:00', 1, 5),
       ('2024-06-05 11:30:00', 3, 2),
       ('2024-06-08 09:00:00', 3, 3),
       ('2024-06-04 19:10:00', 6, 1),
       ('2024-06-07 14:00:00', 6, 6),
       ('2024-06-09 20:15:00', 6, 9),
       ('2024-06-06 08:45:00', 7, 4),
       ('2024-06-08 17:30:00', 7, 7),
       ('2024-06-10 09:00:00', 9, 2);