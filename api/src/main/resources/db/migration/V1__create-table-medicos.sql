CREATE TABLE medicos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    documento VARCHAR(12) NOT NULL UNIQUE,
    especialidad VARCHAR(100) NOT NULL,

    calle VARCHAR(100) NOT NULL,
    numero VARCHAR(20) NOT NULL,
    colonia VARCHAR(100) NOT NULL,
    codigo_postal VARCHAR(12) NOT NULL,
    estado VARCHAR(100) NOT NULL,
    alcaldia VARCHAR(100) NOT NULL,

    PRIMARY KEY (id)
);
