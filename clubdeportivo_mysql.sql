DROP DATABASE IF EXISTS club_deportivo;
CREATE DATABASE club_deportivo CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE club_deportivo;

CREATE TABLE tipo_jugador (
                              id_tipo     INT         NOT NULL,
                              descripcion VARCHAR(30) NOT NULL,
                              CONSTRAINT pk_tipo_jugador PRIMARY KEY (id_tipo),
                              CONSTRAINT uq_tipo_jugador_descripcion UNIQUE (descripcion)
);

CREATE TABLE representante (
                               id              INT          NOT NULL AUTO_INCREMENT,
                               rut             VARCHAR(12)  NOT NULL,
                               nombre_completo VARCHAR(80)  NOT NULL,
                               telefono        CHAR(9)      NOT NULL,
                               CONSTRAINT pk_representante PRIMARY KEY (id),
                               CONSTRAINT uq_representante_rut UNIQUE (rut)
);

CREATE TABLE jugador (
                         id                INT          NOT NULL AUTO_INCREMENT,
                         id_tipo           INT          NOT NULL,
                         codigo_ficha      VARCHAR(6)   NOT NULL,
                         nombre_completo   VARCHAR(80)  NOT NULL,
                         pais_origen       VARCHAR(50)  NOT NULL,
                         edad              INT          NOT NULL,
                         pierna_habil      VARCHAR(12)  NOT NULL,
                         sueldo_base       INT          NOT NULL,
                         bonus_gol         INT          NOT NULL,
                         bonus_asistencia  INT          NOT NULL,
                         goles             INT          NOT NULL,
                         asistencias       INT          NOT NULL,
                         estado            BOOLEAN      NOT NULL DEFAULT TRUE,
                         id_representante  INT          NOT NULL,
                         altura_cm         INT          NULL,   -- solo Arquero
                         tipo_guantes      VARCHAR(12)  NULL,   -- solo Arquero
                         precision_pases   INT          NULL,   -- solo Jugador de Campo
                         rol_tactico       VARCHAR(12)  NULL,   -- solo Jugador de Campo
                         velocidad_punta   DECIMAL(4,1) NULL,   -- solo Delantero
                         remates_arco      INT          NULL,   -- solo Delantero
                         CONSTRAINT pk_jugador PRIMARY KEY (id),
                         CONSTRAINT uq_jugador_codigo UNIQUE (codigo_ficha),
                         CONSTRAINT fk_jugador_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_jugador (id_tipo),
                         CONSTRAINT fk_jugador_representante FOREIGN KEY (id_representante) REFERENCES representante (id),
                         CONSTRAINT ck_jugador_edad CHECK (edad BETWEEN 16 AND 40),
                         CONSTRAINT ck_jugador_sueldo CHECK (sueldo_base >= 0 AND bonus_gol >= 0 AND bonus_asistencia >= 0),
                         CONSTRAINT ck_jugador_estadisticas CHECK (goles >= 0 AND asistencias >= 0),
                         CONSTRAINT ck_jugador_altura CHECK (altura_cm BETWEEN 165 AND 210),
                         CONSTRAINT ck_jugador_precision CHECK (precision_pases BETWEEN 0 AND 100),
                         CONSTRAINT ck_jugador_velocidad CHECK (velocidad_punta BETWEEN 20 AND 40),
                         CONSTRAINT ck_jugador_remates CHECK (remates_arco >= 0)
);

INSERT INTO tipo_jugador (id_tipo, descripcion) VALUES (1, 'Arquero');
INSERT INTO tipo_jugador (id_tipo, descripcion) VALUES (2, 'Jugador de Campo');
INSERT INTO tipo_jugador (id_tipo, descripcion) VALUES (3, 'Delantero');