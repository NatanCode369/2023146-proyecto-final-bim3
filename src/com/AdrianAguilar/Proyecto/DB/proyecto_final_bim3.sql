CREATE DATABASE IF NOT EXISTS proyecto_final_bim3_in4am;
USE proyecto_final_bim3_in4am;

CREATE TABLE usuarios(
	id INT AUTO_INCREMENT PRIMARY KEY,
	nombre_completo VARCHAR(100) NOT NULL,
	username VARCHAR(30) NOT NULL UNIQUE,
	correo VARCHAR(100) NOT NULL CHECK(length(correo) > 8) UNIQUE,
	password VARCHAR(255) NOT NULL,
	rol ENUM('ADMIN','USER') DEFAULT 'USER'
);

CREATE TABLE contactos(
    id_contacto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL CHECK (length(telefono) = 8),
    correo VARCHAR(100) NOT NULL CHECK(length(correo) > 8) UNIQUE,
    direccion VARCHAR(150) NOT NULL,
    id_usuario INT,
    FOREIGN KEY(id_usuario) REFERENCES usuarios(id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
	VALUES ('Adrián Aguilar', 'adrian_aguilar', 'aaguilar-2023146@kinal.edu.gt', '2023146', 'USER');
    
INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
	VALUES ('Eduardo Marroquín', 'eduardo_marroquin', 'emarroquin-2023206@kinal.edu.gt', '2023206', 'ADMIN');

INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
	VALUES ('Víctor Álvarez', 'victor_alvarez', 'valvarez-2023003@kinal.edu.gt', '2023003', 'ADMIN');


INSERT INTO contactos(nombre, telefono, correo, direccion, id_usuario)
VALUES ('Prof. Kenneth', '26252807', 'kennethvelasquez@kinal.edu.gt', 'Mixco Zona 13', 3);

INSERT INTO contactos(nombre, telefono, correo, direccion, id_usuario)
VALUES ('Adrián KINAL', '20231460', 'aaguilar-2023146@kinal.edu.gt', 'Villa Nueva Zona 12', 3);

INSERT INTO contactos(nombre, telefono, correo, direccion, id_usuario)
VALUES ('Adrián', '20231460', 'aaguilar-2023146@kinal.edu.gt', 'Villa Nueva Zona 12', 3);

################################################ VIEW ##########################################################
CREATE VIEW usuarios_view AS
	SELECT nombre_completo `Nombre`,
		username `Username`,
        correo `Correo Institucional`,
        password `Contraseña`,
        rol `Rol` FROM usuarios;
    
################################################### CRUD Usuarios ############################################################
DELIMITER $$
CREATE PROCEDURE sp_CreateUsuario(IN nombre_completo_p VARCHAR(100),
								IN username_p VARCHAR(30),
								IN correo_p VARCHAR(100),
								IN password_p VARCHAR(255),
								IN rol_p VARCHAR(10)
)
BEGIN
    INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
    VALUES (nombre_completo_p, username_p, correo_p, password_p, rol_p);
END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_ReadUsuarios()
    BEGIN
		SELECT * FROM usuarios_view;
    END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_UpdateUsuario(IN nombre_completo_p VARCHAR(100),
                                    IN correo_p VARCHAR(100),
                                    IN password_p VARCHAR(255),
                                    IN rol_p ENUM('USER'),
                                    IN username_p VARCHAR(30))
	BEGIN
		UPDATE usuarios
			SET nombre_completo = nombre_completo_p,
				correo = correo_p,
                password = password_p,
                rol = rol_p
                WHERE username = username_p;
    END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_DeleteUsuario(IN username_p VARCHAR(30))
    BEGIN
		DELETE FROM usuarios
        WHERE username = username_p;
    END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_FindUsuario(IN username_p VARCHAR(30))
    BEGIN
		SELECT * FROM usuarios_view WHERE username = username_p;
	END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_ExistenciaUsername(IN username_p VARCHAR(30))
	BEGIN
		SELECT id  FROM usuarios WHERE username = username_p;
    END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_ExistenciaCorreo(IN correo_p VARCHAR(100))
	BEGIN
		SELECT id  FROM usuarios WHERE correo = correo_p;
    END $$
DELIMITER ;

DELIMITER $$
	CREATE PROCEDURE sp_Login(IN username_p VARCHAR(30), IN password_p VARCHAR(255))
    BEGIN
		SELECT * FROM usuarios_view WHERE username = username_p AND password = password_p;
    END $$
DELIMITER ;

################################################### CRUD Contactos #####################################################
DELIMITER $$
CREATE PROCEDURE sp_CreateContacto(DELIMITER $$
    CREATE PROCEDURE sp_CreateUsuario(IN nombre_p VARCHAR(100),
                                    IN telefono_p VARCHAR(20),
                                    IN correo_p VARCHAR(100),
                                    IN direccion_p VARCHAR(150),
                                    IN id_usuario_p INT)
    )
    BEGIN
    INSERT INTO contactos(nombre, telefono, correo, direccion, id_usuario)
    VALUES (nombre_p, telefono_p, correo_p, direccion_p, id_usuario_p);
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE sp_ReadUsuarios(IN id_usuario_p INT)
    BEGIN
        SELECT nombre `Nombre`,
           telefono `Teléfono`,
           correo `Correo`,
           direccion `Dirección`
        FROM contactos
        WHERE  id_usuario = id_usuario_p;
    END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE sp_UpdateUsuario(IN nombre_p VARCHAR(100),
                                  IN telefono_p VARCHAR(20),
                                  IN correo_p VARCHAR(100),
                                  IN direccion_p VARCHAR(150),
                                  IN id_contacto_p INT,
                                  IN id_usuario_p INT)
BEGIN
UPDATE contactos
SET nombre = nombre_p,
    telefono = telefono_p,
    correo = correo_p,
    direccion = direccion_p
WHERE id_contacto = contactos.id_contacto_p
    AND id_usuario = id_usuario_p ;
END $$
DELIMITER ;

DELIMITER $$
CREATE PROCEDURE sp_DeleteUsuario(IN id_contacto_p INT,
                                  IN id_usuario_p INT)
BEGIN
DELETE FROM contactos
WHERE id_contacto = contactos.id_contacto_p
  AND id_usuario = id_usuario_p ;
END $$
DELIMITER ;

BEGIN
INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
VALUES (nombre_completo_p, username_p, correo_p, password_p, rol_p);
END $$
DELIMITER ;