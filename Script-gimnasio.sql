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
    "matricula"  VARCHAR(255),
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
CREATE UNIQUE INDEX "socio_dni_case_insensitive_unique" ON "socio" (UPPER("dni"));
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
    "username"  VARCHAR(255),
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
-- "Hoy" en los datos = miércoles 2026-11-25 (mes en curso: noviembre 2026)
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
       ('Alberto', 'Hernández López', 'AlbertoHL', 'alberto.admin@fitzone.es', '{bcrypt}$2a$10$zPKm2/EGyvU/bx7Rux4uleMgqPDNP2pyWcD/Fg6owrkqFVK72RmOa', 'ADMIN'),
       ('Socio', 'vip', 'sociovip', 'socio.vip@fitzone.es', '{bcrypt}$2a$10$C4YnIf5HDUE6a8HEuIAL6OJfb1/G1kYKfDk7f6EF2tNxUfxnxnQAy', 'SOCIO'),
       ('Socio', 'De Prueba', 'testname', 'socio.prueba@example.com', '{bcrypt}$2a$10$HplwidFO7jwMjtqU34Yon.9Hcuu8lPXUZH5kHhDzDHbratuGjDnJ2', 'SOCIO'),
       ('Ana', 'García López', 'recepcionv1', 'recepcionv1@fitzone.es', '{bcrypt}$2a$10$epHrCWII7kL50wdmhHqqB.doxEz0Gpmg2ksPc7mPczVTCY/ULnul2', 'RECEPCION'),
       ('Admin', 'Prueba','testAdmin','test.admin@fitzone.es','{bcrypt}$2a$10$koim8IRNi9qbCos7Mmg2ye.s0ObpLWlBfo5iGP58VX35/bXBsEaju','ADMIN');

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
VALUES ('12345678Z', 600111222, '2026-01-10 09:00:00', '1234BCD', true, 4, 2),    -- 1 Laura: Premium, al corriente
       ('23456789D', 600222333, '2026-01-15 10:30:00', '2345FGH', true, 5, 1),    -- 2 David: Básico, al corriente
       ('34567890V', 600333444, '2026-02-01 11:15:00', '3456JKL', true, 6, 2),    -- 3 Manuel: Premium, al corriente
       ('45678901G', 600444555, '2026-02-10 16:00:00', '4567MNP', false, 7, 1),   -- 4 Sofía: inactiva por impago (3 cuotas sin pagar)
       ('56789012B', 600555666, '2026-03-05 18:20:00', '5678RST', true, 8, 2),    -- 5 Lucía: Premium, cuota de noviembre pendiente
       ('67890123B', 600666777, '2026-03-12 12:00:00', '6789VWX', true, 9, 2),    -- 6 Adrián: cambió de Básico a Premium en octubre
       ('78901234X', 600777888, '2026-04-01 08:45:00', '7890BBL', true, 10, 2),   -- 7 Carmen: Premium, al corriente
       ('89012345E', 600888999, '2026-04-18 17:30:00', '8901CDF', true, 11, 1),   -- 8 Álvaro: Básico, al corriente
       ('90123456A', 600999000, '2026-10-20 14:00:00', '9012GHJ', true, 12, 2),   -- 9 Inés: Premium, alta en octubre (cuotas de octubre y noviembre)
       ('01234567L', 600000111, '2026-01-20 19:10:00', '0123KLM', true, 13, 1),
       ('11223344B', 612345678, '2026-12-08 14:18:17.000', null, true, 15, 2),
       ('28464435A', 654524698, '2026-12-08 14:19:28.000', '6872LPL', true, 16, 2);  -- 10 Iván: baja voluntaria a finales de octubre

-- 3. Actividad (Depende de Monitor). Todas son futuras respecto a "hoy" (2026-11-25)
-- Diciembre de 2026: al menos dos actividades cada día del mes.
INSERT INTO "actividad" ("nombre", "fecha_hora", "duracion", "sala", "plazas", "id_monitor")
VALUES ('Spinning Intensivo', '2026-12-01 10:00:00', '2026-12-01 00:45:00', 1, 20, 1),     -- 1
       ('Yoga Flow', '2026-12-01 18:30:00', '2026-12-01 01:00:00', 3, 15, 2),             -- 2
       ('Pilates Avanzado', '2026-12-02 09:30:00', '2026-12-02 00:55:00', 3, 12, 4),      -- 3
       ('Body Pump', '2026-12-02 19:00:00', '2026-12-02 00:50:00', 2, 25, 3),             -- 4
       ('Crossfit Express', '2026-12-03 17:00:00', '2026-12-03 01:00:00', 4, 15, 5),      -- 5
       ('Zumba Dance', '2026-12-03 19:00:00', '2026-12-03 00:50:00', 1, 30, 6),           -- 6
       ('Aquagym', '2026-12-04 11:30:00', '2026-12-04 00:45:00', 5, 18, 7),               -- 7
       ('Boxeo Funcional', '2026-12-04 20:00:00', '2026-12-04 01:15:00', 4, 16, 8),       -- 8
       ('GAP (Glúteos/Abs/Pierna)', '2026-12-04 18:30:00', '2026-12-04 00:45:00', 2, 20, 9), -- 9
       ('Cycling Mañana', '2026-12-05 08:30:00', '2026-12-05 00:45:00', 1, 20, 10);       -- 10

-- Actividades adicionales para completar al menos dos cada día de diciembre.
INSERT INTO "actividad" ("nombre", "fecha_hora", "duracion", "sala", "plazas", "id_monitor")
VALUES
       ('Yoga Flow', '2026-12-05 10:00:00', '2026-12-05 01:00:00', 3, 15, 2),
       ('Body Pump', '2026-12-05 18:30:00', '2026-12-05 00:50:00', 2, 25, 3),
       ('Spinning Intensivo', '2026-12-06 10:00:00', '2026-12-06 00:45:00', 1, 20, 1),
       ('Yoga Flow', '2026-12-06 18:30:00', '2026-12-06 01:00:00', 3, 15, 2),
       ('Pilates Avanzado', '2026-12-07 10:00:00', '2026-12-07 00:55:00', 3, 12, 4),
       ('Body Pump', '2026-12-07 18:30:00', '2026-12-07 00:50:00', 2, 25, 3),
       ('Crossfit Express', '2026-12-08 10:00:00', '2026-12-08 01:00:00', 4, 15, 5),
       ('Zumba Dance', '2026-12-08 18:30:00', '2026-12-08 00:50:00', 1, 30, 6),
       ('Aquagym', '2026-12-09 10:00:00', '2026-12-09 00:45:00', 5, 18, 7),
       ('Boxeo Funcional', '2026-12-09 18:30:00', '2026-12-09 01:15:00', 4, 16, 8),
       ('GAP (Glúteos/Abs/Pierna)', '2026-12-10 10:00:00', '2026-12-10 00:45:00', 2, 20, 9),
       ('Cycling Mañana', '2026-12-10 18:30:00', '2026-12-10 00:45:00', 1, 20, 10),
       ('Yoga Flow', '2026-12-11 10:00:00', '2026-12-11 01:00:00', 3, 15, 2),
       ('Body Pump', '2026-12-11 18:30:00', '2026-12-11 00:50:00', 2, 25, 3),
       ('Spinning Intensivo', '2026-12-12 10:00:00', '2026-12-12 00:45:00', 1, 20, 1),
       ('Pilates Avanzado', '2026-12-12 18:30:00', '2026-12-12 00:55:00', 3, 12, 4),
       ('Crossfit Express', '2026-12-13 10:00:00', '2026-12-13 01:00:00', 4, 15, 5),
       ('Zumba Dance', '2026-12-13 18:30:00', '2026-12-13 00:50:00', 1, 30, 6),
       ('Aquagym', '2026-12-14 10:00:00', '2026-12-14 00:45:00', 5, 18, 7),
       ('Yoga Flow', '2026-12-14 18:30:00', '2026-12-14 01:00:00', 3, 15, 2),
       ('Boxeo Funcional', '2026-12-15 10:00:00', '2026-12-15 01:15:00', 4, 16, 8),
       ('GAP (Glúteos/Abs/Pierna)', '2026-12-15 18:30:00', '2026-12-15 00:45:00', 2, 20, 9),
       ('Cycling Mañana', '2026-12-16 10:00:00', '2026-12-16 00:45:00', 1, 20, 10),
       ('Body Pump', '2026-12-16 18:30:00', '2026-12-16 00:50:00', 2, 25, 3),
       ('Spinning Intensivo', '2026-12-17 10:00:00', '2026-12-17 00:45:00', 1, 20, 1),
       ('Pilates Avanzado', '2026-12-17 18:30:00', '2026-12-17 00:55:00', 3, 12, 4),
       ('Crossfit Express', '2026-12-18 10:00:00', '2026-12-18 01:00:00', 4, 15, 5),
       ('Yoga Flow', '2026-12-18 18:30:00', '2026-12-18 01:00:00', 3, 15, 2),
       ('Aquagym', '2026-12-19 10:00:00', '2026-12-19 00:45:00', 5, 18, 7),
       ('Zumba Dance', '2026-12-19 18:30:00', '2026-12-19 00:50:00', 1, 30, 6),
       ('Boxeo Funcional', '2026-12-20 10:00:00', '2026-12-20 01:15:00', 4, 16, 8),
       ('Body Pump', '2026-12-20 18:30:00', '2026-12-20 00:50:00', 2, 25, 3),
       ('GAP (Glúteos/Abs/Pierna)', '2026-12-21 10:00:00', '2026-12-21 00:45:00', 2, 20, 9),
       ('Cycling Mañana', '2026-12-21 18:30:00', '2026-12-21 00:45:00', 1, 20, 10),
       ('Spinning Intensivo', '2026-12-22 10:00:00', '2026-12-22 00:45:00', 1, 20, 1),
       ('Yoga Flow', '2026-12-22 18:30:00', '2026-12-22 01:00:00', 3, 15, 2),
       ('Pilates Avanzado', '2026-12-23 10:00:00', '2026-12-23 00:55:00', 3, 12, 4),
       ('Zumba Dance', '2026-12-23 18:30:00', '2026-12-23 00:50:00', 1, 30, 6),
       ('Crossfit Express', '2026-12-24 10:00:00', '2026-12-24 01:00:00', 4, 15, 5),
       ('Body Pump', '2026-12-24 18:30:00', '2026-12-24 00:50:00', 2, 25, 3),
       ('Aquagym', '2026-12-25 10:00:00', '2026-12-25 00:45:00', 5, 18, 7),
       ('Yoga Flow', '2026-12-25 18:30:00', '2026-12-25 01:00:00', 3, 15, 2),
       ('Boxeo Funcional', '2026-12-26 10:00:00', '2026-12-26 01:15:00', 4, 16, 8),
       ('GAP (Glúteos/Abs/Pierna)', '2026-12-26 18:30:00', '2026-12-26 00:45:00', 2, 20, 9),
       ('Cycling Mañana', '2026-12-27 10:00:00', '2026-12-27 00:45:00', 1, 20, 10),
       ('Pilates Avanzado', '2026-12-27 18:30:00', '2026-12-27 00:55:00', 3, 12, 4),
       ('Spinning Intensivo', '2026-12-28 10:00:00', '2026-12-28 00:45:00', 1, 20, 1),
       ('Zumba Dance', '2026-12-28 18:30:00', '2026-12-28 00:50:00', 1, 30, 6),
       ('Crossfit Express', '2026-12-29 10:00:00', '2026-12-29 01:00:00', 4, 15, 5),
       ('Yoga Flow', '2026-12-29 18:30:00', '2026-12-29 01:00:00', 3, 15, 2),
       ('Aquagym', '2026-12-30 10:00:00', '2026-12-30 00:45:00', 5, 18, 7),
       ('Body Pump', '2026-12-30 18:30:00', '2026-12-30 00:50:00', 2, 25, 3),
       ('Boxeo Funcional', '2026-12-31 10:00:00', '2026-12-31 01:15:00', 4, 16, 8),
       ('Cycling Mañana', '2026-12-31 18:30:00', '2026-12-31 00:45:00', 1, 20, 10);

-- 4. Cuota (Depende de Plan y Socio)
-- Una cuota por socio y mes, generada el día 1 con el precio del plan vigente. estado: true = pagada.
-- Desde el primer mes de cada socio hasta noviembre de 2026 (mes en curso).
-- Cada socio paga la cuota del mes en el que se da de alta (se abona en el momento del alta). El resto se abonan entre el día 1 y el 6 de su mes.
INSERT INTO "cuota" ("precio", "estado", "fecha", "fecha_pago", "id_plan", "id_socio")
VALUES
    -- Socio 1 Laura (Premium)
    (49.99, true, '2026-01-01 00:00:00', '2026-01-10 09:10:00', 2, 1),
    (49.99, true, '2026-02-01 00:00:00', '2026-02-06 16:29:00', 2, 1),
    (49.99, true, '2026-03-01 00:00:00', '2026-03-01 19:40:00', 2, 1),
    (49.99, true, '2026-04-01 00:00:00', '2026-04-02 10:51:00', 2, 1),
    (49.99, true, '2026-05-01 00:00:00', '2026-05-03 13:02:00', 2, 1),
    (49.99, true, '2026-06-01 00:00:00', '2026-06-04 16:13:00', 2, 1),
    (49.99, true, '2026-07-01 00:00:00', '2026-07-05 19:24:00', 2, 1),
    (49.99, true, '2026-08-01 00:00:00', '2026-08-06 10:35:00', 2, 1),
    (49.99, true, '2026-09-01 00:00:00', '2026-09-01 13:46:00', 2, 1),
    (49.99, true, '2026-10-01 00:00:00', '2026-10-02 16:57:00', 2, 1),
    (49.99, true, '2026-11-01 00:00:00', '2026-11-03 19:08:00', 2, 1),
    -- Socio 2 David (Básico)
    (29.99, true, '2026-01-01 00:00:00', '2026-01-15 10:40:00', 1, 2),
    (29.99, true, '2026-02-01 00:00:00', '2026-02-03 18:36:00', 1, 2),
    (29.99, true, '2026-03-01 00:00:00', '2026-03-04 09:47:00', 1, 2),
    (29.99, true, '2026-04-01 00:00:00', '2026-04-05 12:58:00', 1, 2),
    (29.99, true, '2026-05-01 00:00:00', '2026-05-06 15:09:00', 1, 2),
    (29.99, true, '2026-06-01 00:00:00', '2026-06-01 18:20:00', 1, 2),
    (29.99, true, '2026-07-01 00:00:00', '2026-07-02 09:31:00', 1, 2),
    (29.99, true, '2026-08-01 00:00:00', '2026-08-03 12:42:00', 1, 2),
    (29.99, true, '2026-09-01 00:00:00', '2026-09-04 15:53:00', 1, 2),
    (29.99, true, '2026-10-01 00:00:00', '2026-10-05 18:04:00', 1, 2),
    (29.99, true, '2026-11-01 00:00:00', '2026-11-06 09:15:00', 1, 2),
    -- Socio 3 Manuel (Premium)
    (49.99, true, '2026-02-01 00:00:00', '2026-02-01 11:25:00', 2, 3),
    (49.99, true, '2026-03-01 00:00:00', '2026-03-01 11:54:00', 2, 3),
    (49.99, true, '2026-04-01 00:00:00', '2026-04-02 14:05:00', 2, 3),
    (49.99, true, '2026-05-01 00:00:00', '2026-05-03 17:16:00', 2, 3),
    (49.99, true, '2026-06-01 00:00:00', '2026-06-04 08:27:00', 2, 3),
    (49.99, true, '2026-07-01 00:00:00', '2026-07-05 11:38:00', 2, 3),
    (49.99, true, '2026-08-01 00:00:00', '2026-08-06 14:49:00', 2, 3),
    (49.99, true, '2026-09-01 00:00:00', '2026-09-01 17:00:00', 2, 3),
    (49.99, true, '2026-10-01 00:00:00', '2026-10-02 08:11:00', 2, 3),
    (49.99, true, '2026-11-01 00:00:00', '2026-11-03 11:22:00', 2, 3),
    -- Socio 4 Sofía (Básico): tres cuotas sin pagar -> inactiva
    (29.99, true, '2026-02-01 00:00:00', '2026-02-10 16:10:00', 1, 4),
    (29.99, true, '2026-03-01 00:00:00', '2026-03-04 13:01:00', 1, 4),
    (29.99, true, '2026-04-01 00:00:00', '2026-04-05 16:12:00', 1, 4),
    (29.99, true, '2026-05-01 00:00:00', '2026-05-06 19:23:00', 1, 4),
    (29.99, true, '2026-06-01 00:00:00', '2026-06-01 10:34:00', 1, 4),
    (29.99, true, '2026-07-01 00:00:00', '2026-07-02 13:45:00', 1, 4),
    (29.99, true, '2026-08-01 00:00:00', '2026-08-03 16:56:00', 1, 4),
    (29.99, false, '2026-09-01 00:00:00', null, 1, 4),
    (29.99, false, '2026-10-01 00:00:00', null, 1, 4),
    (29.99, false, '2026-11-01 00:00:00', null, 1, 4),
    -- Socio 5 Lucía (Premium): cuota de noviembre pendiente
    (49.99, true, '2026-03-01 00:00:00', '2026-03-05 18:30:00', 2, 5),
    (49.99, true, '2026-04-01 00:00:00', '2026-04-02 18:19:00', 2, 5),
    (49.99, true, '2026-05-01 00:00:00', '2026-05-03 09:30:00', 2, 5),
    (49.99, true, '2026-06-01 00:00:00', '2026-06-04 12:41:00', 2, 5),
    (49.99, true, '2026-07-01 00:00:00', '2026-07-05 15:52:00', 2, 5),
    (49.99, true, '2026-08-01 00:00:00', '2026-08-06 18:03:00', 2, 5),
    (49.99, true, '2026-09-01 00:00:00', '2026-09-01 09:14:00', 2, 5),
    (49.99, true, '2026-10-01 00:00:00', '2026-10-02 12:25:00', 2, 5),
    (49.99, false, '2026-11-01 00:00:00', null, 2, 5),
    -- Socio 6 Adrián: Básico hasta septiembre, Premium desde octubre
    (29.99, true, '2026-03-01 00:00:00', '2026-03-12 12:10:00', 1, 6),
    (29.99, true, '2026-04-01 00:00:00', '2026-04-05 08:26:00', 1, 6),
    (29.99, true, '2026-05-01 00:00:00', '2026-05-06 11:37:00', 1, 6),
    (29.99, true, '2026-06-01 00:00:00', '2026-06-01 14:48:00', 1, 6),
    (29.99, true, '2026-07-01 00:00:00', '2026-07-02 17:59:00', 1, 6),
    (29.99, true, '2026-08-01 00:00:00', '2026-08-03 08:10:00', 1, 6),
    (29.99, true, '2026-09-01 00:00:00', '2026-09-04 11:21:00', 1, 6),
    (49.99, true, '2026-10-01 00:00:00', '2026-10-05 14:32:00', 2, 6),
    (49.99, true, '2026-11-01 00:00:00', '2026-11-06 17:43:00', 2, 6),
    -- Socio 7 Carmen (Premium)
    (49.99, true, '2026-04-01 00:00:00', '2026-04-01 08:55:00', 2, 7),
    (49.99, true, '2026-05-01 00:00:00', '2026-05-03 13:44:00', 2, 7),
    (49.99, true, '2026-06-01 00:00:00', '2026-06-04 16:55:00', 2, 7),
    (49.99, true, '2026-07-01 00:00:00', '2026-07-05 19:06:00', 2, 7),
    (49.99, true, '2026-08-01 00:00:00', '2026-08-06 10:17:00', 2, 7),
    (49.99, true, '2026-09-01 00:00:00', '2026-09-01 13:28:00', 2, 7),
    (49.99, true, '2026-10-01 00:00:00', '2026-10-02 16:39:00', 2, 7),
    (49.99, true, '2026-11-01 00:00:00', '2026-11-03 19:50:00', 2, 7),
    -- Socio 8 Álvaro (Básico): alta el 18 de abril, primera cuota en abril
    (29.99, true, '2026-04-01 00:00:00', '2026-04-18 17:40:00', 1, 8),
    (29.99, true, '2026-05-01 00:00:00', '2026-05-06 15:51:00', 1, 8),
    (29.99, true, '2026-06-01 00:00:00', '2026-06-01 18:02:00', 1, 8),
    (29.99, true, '2026-07-01 00:00:00', '2026-07-02 09:13:00', 1, 8),
    (29.99, true, '2026-08-01 00:00:00', '2026-08-03 12:24:00', 1, 8),
    (29.99, true, '2026-09-01 00:00:00', '2026-09-04 15:35:00', 1, 8),
    (29.99, true, '2026-10-01 00:00:00', '2026-10-05 18:46:00', 1, 8),
    (29.99, true, '2026-11-01 00:00:00', '2026-11-06 09:57:00', 1, 8),
    -- Socio 9 Inés (Premium): alta el 20 de octubre, primeras cuotas octubre y noviembre
    (49.99, true, '2026-10-01 00:00:00', '2026-10-20 14:10:00', 2, 9),
    (49.99, true, '2026-11-01 00:00:00', '2026-11-03 11:04:00', 2, 9),
    -- Socio 10 Iván (Básico): baja a finales de octubre, sin cuota de noviembre
    (29.99, true, '2026-01-01 00:00:00', '2026-01-20 19:20:00', 1, 10),
    (29.99, true, '2026-02-01 00:00:00', '2026-02-03 10:32:00', 1, 10),
    (29.99, true, '2026-03-01 00:00:00', '2026-03-04 13:43:00', 1, 10),
    (29.99, true, '2026-04-01 00:00:00', '2026-04-05 16:54:00', 1, 10),
    (29.99, true, '2026-05-01 00:00:00', '2026-05-06 19:05:00', 1, 10),
    (29.99, true, '2026-06-01 00:00:00', '2026-06-01 10:16:00', 1, 10),
    (29.99, true, '2026-07-01 00:00:00', '2026-07-02 13:27:00', 1, 10),
    (29.99, true, '2026-08-01 00:00:00', '2026-08-03 16:38:00', 1, 10),
    (29.99, true, '2026-09-01 00:00:00', '2026-09-04 19:49:00', 1, 10),
    (29.99, true, '2026-10-01 00:00:00', '2026-10-05 10:00:00', 1, 10);

-- 5. Acceso (Depende de Socio)
-- Se guardan todos los intentos, también los rechazados (sin entrada ni salida, con el motivo en "permiso").
-- Entradas de hoy sin fecha_hora_salida = socios que están dentro del gimnasio ahora mismo (ids 1, 2, 7 y 8).
-- Los valores de aforo son orientativos.
INSERT INTO "acceso" ("fecha_hora_entrada", "fecha_hora_salida", "permiso", "id_socio")
VALUES
    -- Histórico (ya salieron): viernes 20 y sábado 21 de noviembre
    ('2026-11-20 18:00:00', '2026-11-20 19:30:00', 'PERMITIDO', 1),
    ('2026-11-20 18:10:00', '2026-11-20 19:15:00', 'PERMITIDO', 6),
    ('2026-11-21 10:00:00', '2026-11-21 11:45:00', 'PERMITIDO', 7),
    -- Hoy, ya salieron
    ('2026-11-25 07:30:00', '2026-11-25 08:45:00', 'PERMITIDO', 3),
    ('2026-11-25 12:30:00', '2026-11-25 13:45:00', 'PERMITIDO', 6);

-- 6. Reserva (Depende de Socio y Actividad)
-- Solo socios Premium, activos y al corriente de pago (1, 3, 6, 7, 9). Máximo 3 reservas futuras por socio,
-- sin repetir clase. El id lo genera SERIAL.
INSERT INTO "reserva" ("fecha_reserva", "id_socio", "id_actividad")
VALUES ('2026-11-19 10:00:00', 1, 1),
       ('2026-11-20 18:20:00', 1, 4),
       ('2026-11-23 12:00:00', 1, 5),
       ('2026-11-19 11:30:00', 3, 2),
       ('2026-11-22 09:00:00', 3, 3),
       ('2026-11-18 19:10:00', 6, 1),
       ('2026-11-21 14:00:00', 6, 6),
       ('2026-11-23 20:15:00', 6, 9),
       ('2026-11-20 08:45:00', 7, 4),
       ('2026-11-22 17:30:00', 7, 7),
       ('2026-11-24 09:00:00', 9, 2);
