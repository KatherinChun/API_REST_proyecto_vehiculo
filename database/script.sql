CREATE DATABASE parqueo_db;
USE parqueo_db;

CREATE TABLE vehiculo (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    placa VARCHAR(10) NOT NULL UNIQUE,
    marca VARCHAR(50),
    modelo VARCHAR(50),
    color VARCHAR(30),
    tipo VARCHAR(20),
    fecha_registro VARCHAR(30) 
);


CREATE TABLE registro_ingreso (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    vehiculo_id BIGINT NOT NULL,
    fecha_ingreso VARCHAR(30) NOT NULL,
    FOREIGN KEY (vehiculo_id) REFERENCES vehiculo(id) ON DELETE CASCADE
);


CREATE TABLE registro_salida (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ingreso_id BIGINT NOT NULL,
    fecha_salida VARCHAR(30) NOT NULL,
    FOREIGN KEY (ingreso_id) REFERENCES registro_ingreso(id) ON DELETE CASCADE
);




CREATE PROCEDURE InsertVehiculo(
    IN placa_in VARCHAR(10),
    IN marca_in VARCHAR(50),
    IN modelo_in VARCHAR(50),
    IN color_in VARCHAR(30),
    IN tipo_in VARCHAR(20),
    IN fecha_in VARCHAR(30)
) INSERT INTO vehiculo(placa, marca, modelo, color, tipo, fecha_registro)
VALUES (placa_in, marca_in, modelo_in, color_in, tipo_in, fecha_in);

CREATE PROCEDURE UpdateVehiculo(
    IN vehiculo_id BIGINT,
    IN nueva_placa VARCHAR(10),
    IN nueva_marca VARCHAR(50),
    IN nuevo_modelo VARCHAR(50),
    IN nuevo_color VARCHAR(30),
    IN nuevo_tipo VARCHAR(20),
    IN nueva_fecha VARCHAR(30)
)UPDATE vehiculo
SET placa = nueva_placa,
    marca = nueva_marca,
    modelo = nuevo_modelo,
    color = nuevo_color,
    tipo = nuevo_tipo,
    fecha_registro = nueva_fecha
WHERE id = vehiculo_id;


CREATE PROCEDURE InsertIngreso(
    IN vehiculo_id_in BIGINT,
    IN fecha_ingreso_in VARCHAR(30)
)
INSERT INTO registro_ingreso(vehiculo_id, fecha_ingreso)
VALUES (vehiculo_id_in, fecha_ingreso_in);

CREATE PROCEDURE UpdateIngreso(
    IN ingreso_id BIGINT,
    IN nuevo_vehiculo_id BIGINT,
    IN nueva_fecha_ingreso VARCHAR(30)
)
UPDATE registro_ingreso
SET vehiculo_id = nuevo_vehiculo_id,
    fecha_ingreso = nueva_fecha_ingreso
WHERE id = ingreso_id;



CREATE PROCEDURE InsertSalida(
    IN ingreso_id_in BIGINT,
    IN fecha_salida_in VARCHAR(30)
)
INSERT INTO registro_salida(ingreso_id, fecha_salida)
VALUES (ingreso_id_in, fecha_salida_in);

CREATE PROCEDURE UpdateSalida(
    IN salida_id BIGINT,
    IN nuevo_ingreso_id BIGINT,
    IN nueva_fecha_salida VARCHAR(30)
)
UPDATE registro_salida
SET ingreso_id = nuevo_ingreso_id,
    fecha_salida = nueva_fecha_salida
WHERE id = salida_id;



CALL InsertVehiculo('ABC123', 'Toyota', 'Corolla', 'Rojo', 'Sedán', '2025-08-01');
CALL InsertVehiculo('DEF456', 'Honda', 'CR-V', 'Azul', 'SUV', '2025-08-01');
CALL InsertVehiculo('GHI789', 'Ford', 'Focus', 'Blanco', 'Sedán', '2025-08-02');
CALL InsertVehiculo('JKL012', 'Chevrolet', 'Malibu', 'Negro', 'Sedán', '2025-08-02');
CALL InsertVehiculo('MNO345', 'Nissan', 'Altima', 'Gris', 'Sedán', '2025-08-03');
CALL InsertVehiculo('PQR678', 'Mazda', 'CX-5', 'Rojo', 'SUV', '2025-08-03');
CALL InsertVehiculo('STU901', 'Hyundai', 'Tucson', 'Azul', 'SUV', '2025-08-04');
CALL InsertVehiculo('VWX234', 'Kia', 'Sorento', 'Blanco', 'SUV', '2025-08-04');
CALL InsertVehiculo('YZA567', 'Volkswagen', 'Jetta', 'Negro', 'Sedán', '2025-08-05');
CALL InsertVehiculo('BCD890', 'Subaru', 'Outback', 'Gris', 'SUV', '2025-08-05');

CALL InsertIngreso(1, '2025-08-02 08:00');
CALL InsertIngreso(2, '2025-08-02 09:30');
CALL InsertIngreso(3, '2025-08-02 10:15');
CALL InsertIngreso(4, '2025-08-02 11:00');
CALL InsertIngreso(5, '2025-08-02 12:30');
CALL InsertIngreso(6, '2025-08-02 13:45');
CALL InsertIngreso(7, '2025-08-02 14:00');
CALL InsertIngreso(8, '2025-08-02 15:20');
CALL InsertIngreso(9, '2025-08-02 16:10');
CALL InsertIngreso(10, '2025-08-02 17:00');


CALL InsertSalida(1, '2025-08-02 12:00');
CALL InsertSalida(2, '2025-08-02 13:30');
CALL InsertSalida(3, '2025-08-02 14:15');
CALL InsertSalida(4, '2025-08-02 15:00');
CALL InsertSalida(5, '2025-08-02 16:30');
CALL InsertSalida(6, '2025-08-02 17:45');
CALL InsertSalida(7, '2025-08-02 18:00');
CALL InsertSalida(8, '2025-08-02 19:20');
CALL InsertSalida(9, '2025-08-02 20:10');
CALL InsertSalida(10, '2025-08-02 21:00');


SELECT * FROM vehiculo;
SELECT * From registro_salida





