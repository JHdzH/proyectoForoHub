create table pacientes(
    id bigint NOT NULL auto_increment,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    curp VARCHAR(18) NOT NULL UNIQUE,
    telefono VARCHAR(20) NOT NULL,

    calle VARCHAR(100) NOT NULL,
    numero VARCHAR(20) NOT NULL,
    colonia VARCHAR(100) NOT NULL,
    codigo_postal VARCHAR(12) NOT NULL,
    estado VARCHAR(100) NOT NULL,
    alcaldia VARCHAR(100) NOT NULL,

    primary key(id)
);
