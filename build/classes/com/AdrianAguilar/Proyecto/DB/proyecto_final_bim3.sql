Drop database proyecto_final_bim3_in4am;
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

INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
	VALUES ('Adrián Aguilar', 'adrian_aguilar', 'aaguilar-2023146@kinal.edu.gt', '2023146', 'USER');
    
INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
	VALUES ('Eduardo Marroquín', 'eduardo_marroquin', 'emarroquin-2023206@kinal.edu.gt', '2023206', 'ADMIN');

INSERT INTO usuarios(nombre_completo, username, correo, password, rol)
	VALUES ('Víctor Álvarez', 'victor_alvarez', 'valvarez-2023003@kinal.edu.gt', '2023003', 'ADMIN');
    
    select * from usuarios;
    
################################################ VIEW ##########################################################
CREATE VIEW usuarios_view AS
	SELECT nombre_completo `Nombre`,
		username `Username`,
        correo `Correo Institucional`,
        password `Contraseña`,
        rol `Rol` FROM usuarios;
    
################################################### C R U D ############################################################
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