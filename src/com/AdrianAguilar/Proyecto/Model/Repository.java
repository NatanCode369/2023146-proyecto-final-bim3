package com.AdrianAguilar.Proyecto.Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Repository {

    /**
     * Login del sistema.
     * Devuelve un Usuario si las credenciales existen.
     * En caso contrario devuelve null.
     * @param username
     * @param password
     * @return 
     */
    public Usuario login(String username, String password) {

        String sql = "{CALL sp_Login(?, ?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                return new Usuario(
                        result.getString("username"),
                        result.getString("correo"),
                        result.getString("password"),
                        result.getString("nombre_completo"),
                        Roles.valueOf(result.getString("rol"))
                );

            }

        } catch (SQLException exception) {
            System.out.println("Error al obtener el resultado de la consulta LOGIN");
        }

        return null;

    }

    /**
     * Inserta un nuevo usuario.
     * @param usuario
     * @return 
     */
    public boolean registrarUsuario(Usuario usuario) {

        String sql = "{CALL sp_CreateUsuario(?, ?, ?, ?, ?)}";

        try (

                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)

        ) {

            statement.setString(1, usuario.getNombreCompleto());
            statement.setString(2, usuario.getUsername());
            statement.setString(3, usuario.getCorreo());
            statement.setString(4, usuario.getPassword());
            statement.setString(5, usuario.getRol().name());

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }

        return false;

    }

    /**
     * Comprueba si ya existe un username.
     * @param username
     * @return 
     */
    public boolean existeUsername(String username) {

        String sql = "{CALL sp_ExistenciaUsername(?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);

            ResultSet result = statement.executeQuery();
            result.next();
    
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }

        return false;

    }

    /**
     * Comprueba si ya existe un correo.
     * @param correo
     * @return 
     */
    public boolean existeCorreo(String correo) {

        String sql = "{CALL sp_ExistenciaCorreo(?)}";

        try (

                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)

        ) {

            statement.setString(1, correo);

            ResultSet result = statement.executeQuery();
            result.next();

        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }

        return false;

    }

    /**
     * Busca un usuario por username.
     * @param username
     * @return 
     */
    public Usuario buscarUsuario(String username) {

        String sql = "{CALL sp_FindUsuario(?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);
            ResultSet result = statement.executeQuery();

            if (result.next()) {

                return new Usuario(
                        result.getString("username"),
                        result.getString("password"),
                        result.getString("correo"),
                        result.getString("nombre_completo"),
                        Roles.valueOf(result.getString("rol"))
                );
            }

        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
        return null;
    }

    /**
     * Actualiza la información de un usuario.
     * @param usuario
     * @return 
     */
    public boolean actualizarUsuario(Usuario usuario) {

        String sql = "{CALL sp_UpdateUsuario(?, ?, ?, ?, ?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, usuario.getNombreCompleto());
            statement.setString(2, usuario.getCorreo());
            statement.setString(3, usuario.getPassword());
            statement.setString(4, usuario.getRol().name());
            statement.setString(5, usuario.getUsername());

            return statement.executeUpdate() > 0;
            
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
        return false;

    }

    /**
     * Elimina un usuario.
     * @param username
     * @return 
     */
    public boolean eliminarUsuario(String username) {

        String sql = "{CALL sp_DeleteUsuario(?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, username);
            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
        return false;
    }

}