CREATE TABLE IF NOT EXISTS socio (
                         id bigint(20) NOT NULL AUTO_INCREMENT PRIMARY KEY,
                         apellidos varchar(255) NOT NULL,
                         fecha_nacimiento date NOT NULL,
                         nombres varchar(255) NOT NULL,
                         run varchar(13) NOT NULL,
                         telefono int(11) NOT NULL,
                         notificacion_id bigint(20) DEFAULT NULL,
                         plansuscripcion_id bigint(20));

INSERT INTO socio (id, apellidos, fecha_nacimiento,nombres, run, telefono,notificacion_id,plansuscripcion_id) VALUES
(1, 'Antiguay Araya', '2006-08-10', 'Marcelo Ignacio', '22.185.379-2', 974064520, 1, 1),
(2, 'Canales Sepulveda', '2003-02-03', 'Joaquin Antonio', '19.542.230-k', 998237634, 2, 2),
(3, 'Sarmiento Castro', '2001-01-24', 'Manu', '21.235.123-2', 947272781, 2, 3);