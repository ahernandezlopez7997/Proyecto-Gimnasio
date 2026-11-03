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
    "permiso"            BOOLEAN NOT NULL,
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


-- 1. Tablas independientes (Padres)
INSERT INTO "usuario" ("nombre", "apellidos", "username", "email", "password", "rol")
VALUES ('Carlos', 'Gómez Pérez', 'CarlitosGP', 'carlos.gomez@email.com', 'pass1234', 'ADMIN'),
       ('Laura', 'Martínez Ruiz', 'LauMR', 'laura.mtz@email.com', 'pass1234', 'SOCIO'),
       ('David', 'Fernández López', 'DavidFL', 'david.fdez@email.com', 'pass1234', 'SOCIO'),
       ('Elena', 'Sánchez Cano', 'ElenaSC', 'elena.sanchez@email.com', 'pass1234', 'RECEPCION'),
       ('Manuel', 'Romero Torres', 'ManuRT', 'manuel.romero@email.com', 'pass1234', 'SOCIO'),
       ('Sofía', 'Navarro Gil', 'SofiNG', 'sofia.navarro@email.com', 'pass1234', 'SOCIO'),
       ('Javier', 'Díaz Castro', 'JaviDC', 'javier.diaz@email.com', 'pass1234', 'RECEPCION'),
       ('Lucía', 'Serrano Marín', 'LucySM', 'lucia.serrano@email.com', 'pass1234', 'SOCIO'),
       ('Adrián', 'Molina Ortega', 'AdriMO', 'adrian.molina@email.com', 'pass1234', 'SOCIO'),
       ('Carmen', 'Morales Delgado', 'CarmenMD', 'carmen.morales@email.com', 'pass1234', 'SOCIO'),
       ('Antonio', 'Hernández Romero', 'TonyHR', 'tony.hernandez@email.com', 'pass1234', null);

INSERT INTO "plan" ("tipo", "precio_mensual", "nombre")
VALUES (1, 29.99, 'Plan Básico Mañanas'),
       (1, 39.99, 'Plan Básico Tardes'),
       (2, 49.99, 'Plan Completo Musculación'),
       (2, 59.99, 'Plan Premium Todo Incluido'),
       (3, 19.99, 'Plan Estudiante'),
       (3, 25.00, 'Plan Senior +65'),
       (4, 79.99, 'Plan Familiar (2 personas)'),
       (4, 99.99, 'Plan VIP Personal Trainer'),
       (5, 15.00, 'Bono 10 Accesos'),
       (5, 35.00, 'Plan Fin de Semana');

INSERT INTO "monitor" ("nombre", "apellidos")
VALUES ('Elena', 'Sánchez Cano'),
       ('Javier', 'Díaz Castro'),
       ('Pablo', 'Ibáñez Vega'),
       ('Marta', 'Rubio Prieto'),
       ('Gonzalo', 'Blanco Cruz'),
       ('Nuria', 'Vidal Ortiz'),
       ('Raúl', 'Campos Marín'),
       ('Silvia', 'Guerrero Sanz'),
       ('Alberto', 'Lozano Bravo'),
       ('Rocío', 'Garrido Calvo');

-- 2. Socio (Depende de Usuario y Plan)
-- Relación 1:N: cada socio tiene un único plan (id_plan)
INSERT INTO "socio" ("dni", "telefono", "fecha_alta", "matricula", "estado", "id_usuario", "id_plan")
VALUES ('12345678A', 600111222, '2024-01-10 09:00:00', '0001BBB', true, 2, 4),
       ('23456789B', 600222333, '2024-01-15 10:30:00', '0002BBB', true, 3, 3),
       ('34567890C', 600333444, '2024-02-01 11:15:00', '0003BBB', true, 5, 1),
       ('45678901D', 600444555, '2024-02-10 16:00:00', '0004BBB', false, 6, 5),
       ('56789012E', 600555666, '2024-03-05 18:20:00', '0005BBB', true, 8, 4),
       ('67890123F', 600666777, '2024-03-12 12:00:00', '0006BBB', true, 9, 2),
       ('78901234G', 600777888, '2024-04-01 08:45:00', '0007BBB', true, 10, 3),
       ('89012345H', 600888999, '2024-04-18 17:30:00', '0008BBB', false, 1, 8),
       ('90123456I', 600999000, '2024-05-02 19:10:00', '0009BBB', true, 4, 6),
       ('01234567J', 600000111, '2024-05-20 14:00:00', '0010BBB', true, 7, 7);

-- 3. Actividad (Depende de Monitor)
INSERT INTO "actividad" ("nombre", "fecha_hora", "duracion", "sala", "plazas", "id_monitor")
VALUES ('Spinning Intensivo', '2024-06-01 10:00:00', '2024-06-01 00:45:00', 1, 20, 1),
       ('Yoga Flow', '2024-06-01 11:00:00', '2024-06-01 01:00:00', 3, 15, 2),
       ('Body Pump', '2024-06-01 18:00:00', '2024-06-01 00:50:00', 2, 25, 3),
       ('Pilates Avanzado', '2024-06-02 09:30:00', '2024-06-02 00:55:00', 3, 12, 4),
       ('Crossfit Express', '2024-06-02 17:00:00', '2024-06-02 01:00:00', 4, 15, 5),
       ('Zumba Dance', '2024-06-03 19:00:00', '2024-06-03 00:50:00', 1, 30, 6),
       ('Aquagym', '2024-06-04 11:30:00', '2024-06-04 00:45:00', 5, 18, 7),
       ('Boxeo Funcional', '2024-06-04 20:00:00', '2024-06-04 01:15:00', 4, 16, 8),
       ('GAP (Glúteos/Abs/Pierna)', '2024-06-05 18:30:00', '2024-06-05 00:45:00', 2, 20, 9),
       ('Cycling Mañana', '2024-06-06 08:30:00', '2024-06-06 00:45:00', 1, 20, 10);

-- 4. Cuota (Depende de Plan y Socio)
INSERT INTO "cuota" ("precio", "estado", "fecha", "fecha_pago", "id_plan", "id_socio")
VALUES (59.99, true, '2024-05-01 00:00:00', '2024-05-02 10:15:00', 4, 1),
       (49.99, true, '2024-05-01 00:00:00', '2024-05-01 12:00:00', 3, 2),
       (29.99, true, '2024-05-01 00:00:00', '2024-05-03 09:30:00', 1, 3),
       (19.99, false, '2024-05-01 00:00:00', null, 5, 4),
       (59.99, true, '2024-05-01 00:00:00', '2024-05-02 16:40:00', 4, 5),
       (39.99, true, '2024-05-01 00:00:00', '2024-05-05 11:20:00', 2, 6),
       (49.99, true, '2024-05-01 00:00:00', '2024-05-01 08:00:00', 3, 7),
       (99.99, false, '2024-05-01 00:00:00', null, 8, 8),
       (25.00, true, '2024-05-01 00:00:00', '2024-05-04 18:00:00', 6, 9),
       (79.99, true, '2024-04-01 00:00:00', '2024-04-02 13:10:00', 7, 10);

-- 5. Acceso (Depende de Socio)
INSERT INTO "acceso" ("fecha_hora_entrada", "fecha_hora_salida", "aforo", "permiso", "id_socio")
VALUES ('2024-05-25 08:00:00', '2024-05-25 09:30:00', 15, true, 1),
       ('2024-05-25 10:00:00', '2024-05-25 11:45:00', 22, true, 2),
       ('2024-05-25 11:30:00', '2024-05-25 12:30:00', 30, true, 3),
       (null, null, 45, false, 4),
       ('2024-05-25 18:00:00', '2024-05-25 19:30:00', 60, true, 5),
       ('2024-05-26 09:00:00', '2024-05-26 10:15:00', 12, true, 6),
       ('2024-05-26 10:30:00', '2024-05-26 12:00:00', 25, true, 7),
       (null, null, 50, false, 8),
       ('2024-05-27 07:30:00', '2024-05-27 08:45:00', 8, true, 9),
       ('2024-05-27 19:00:00', null, 55, true, 10);

-- 6. Reserva (Depende de Socio y Actividad)
INSERT INTO "reserva" ("id", "fecha_reserva", "id_socio", "id_actividad")
VALUES (1001, '2024-05-28 10:00:00', 1, 1),
       (1002, '2024-05-28 10:15:00', 2, 2),
       (1003, '2024-05-28 11:30:00', 3, 3),
       (1004, '2024-05-29 09:00:00', 5, 4),
       (1005, '2024-05-29 14:20:00', 6, 5),
       (1006, '2024-05-30 08:10:00', 7, 6),
       (1007, '2024-05-30 16:45:00', 9, 7),
       (1008, '2024-05-31 12:00:00', 10, 8),
       (1009, '2024-05-31 17:30:00', 1, 9),
       (1010, '2024-06-01 07:00:00', 2, 10);