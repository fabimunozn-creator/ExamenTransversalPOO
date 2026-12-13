CREATE DATABASE invaderzgamer;

USE invaderzgamer;

CREATE TABLE invaderzgamer.cliente (
    rut VARCHAR(12) PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) unique NOT NULL,
    correo VARCHAR(100) unique NOT NULL,
    num_rentas INT DEFAULT 0 NULL
);

CREATE TABLE invaderzgamer.renta (
    id VARCHAR(10) PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL, -- 'Videojuego' o 'ConsolaRetro'
    nombre_producto VARCHAR(100) NOT NULL,
    plataforma VARCHAR(30) NOT NULL,
    dias_arriendo INT NOT NULL,
    fecha_arriendo DATE NOT NULL,
    estado_arriendo VARCHAR(20) NOT NULL,
    precio_por_dia INT NOT NULL,
    formato VARCHAR(20) NULL,
    genero VARCHAR(30) NULL,
    incluye_manual BOOLEAN NULL,
   
    
    cantidad_controles INT NULL,
    tipo_cableado VARCHAR(30) NULL,

    rut_cliente VARCHAR(12) NULL,
    CONSTRAINT fk_renta_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
);


INSERT INTO cliente VALUES ('111144114', 'Juan Pérez Gonzáles', '912345678', 'juan.perez@mail.com',0);
INSERT INTO cliente VALUES ('222244222', 'María González Pérez', '987654321', 'maria.gonzalez@mail.com',0);

INSERT INTO renta VALUES ('JUE-0021', 'Videojuego', 'Super Mario World', 'SNES', 5, '2026-12-01', 'Reservado', 3000, 'Cartucho', 'Plataformas', 1, NULL, NULL, '111144114');
INSERT INTO renta VALUES ('JUE-0022', 'Videojuego', 'Chrono Trigger', 'SNES', 7, '2026-12-02', 'Activo', 4500, 'Cartucho', 'RPG', 0, NULL, NULL, '222244222');
INSERT INTO renta VALUES ('CON-0021', 'ConsolaRetro', 'Sega Mega Drive', 'Mega Drive', 3, '2026-12-03', 'Reservado', 8000, NULL, NULL, NULL, 2, 'AV Compuesto', '111144114');
INSERT INTO renta VALUES ('CON-0022', 'ConsolaRetro', 'Nintendo NES', 'Nintendo NES', 4, '2026-12-04', 'Finalizado', 7500, NULL, NULL, NULL, 4, 'HDMI Adaptado', '222244222');
