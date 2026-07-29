package com.AdrianAguilar.proyecto.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Repository {

    /**
     * Login del sistema.
     * Devuelve un Usuario si las credenciales existen.
     * En caso contrario devuelve null.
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
                        result.getInt("id"),
                        result.getString("Username"),
                        result.getString("Correo Institucional"),
                        result.getString("Contraseña"),
                        result.getString("Nombre")
                );
            }

        } catch (SQLException exception) {
            exception.getMessage();
        }
        return null;
    }

    /**
     * Inserta un nuevo usuario.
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
     * Inserta un nuevo usuario.
     */
    public void crearContacto(Contacto contacto) {

        String sql = "{CALL sp_CreateUsuario(?, ?, ?, ?, ?)}";

        try (

                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)

        ) {

            statement.setString(1, contacto.getNombreContacto());
            statement.setString(2, contacto.getTelefonoContacto());
            statement.setString(3, contacto.getCorreoContacto());
            statement.setString(4, contacto.getDireccionContacto());
            statement.setInt(5, contacto.getUsuarioIdContacto());

            statement.executeUpdate();

        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }

    }

    public ResultSet cargarContactosUsuario(int id){
        String sql = "{CALL sp_ReadContactos(?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, id);
            if (statement.execute()){
                try(ResultSet rs = statement.getResultSet()) {
                    while (rs.next()){
                        new Contacto(
                                rs.getString("Nombre"),
                                rs.getString("Teléfono"),
                                rs.getString("Correo"),
                                rs.getString("Dirección"),
                                rs.getInt("id_usuario")
                        );
                    }
                }
            }

        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
        return null;
    }

     //Actualiza la información de un usuario.
    public void actualizarContacto(Contacto contacto) {

        String sql = "{CALL sp_UpdateContacto(?, ?, ?, ?, ?, ?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, contacto.getNombreContacto());
            statement.setString(2, contacto.getTelefonoContacto());
            statement.setString(3, contacto.getCorreoContacto());
            statement.setString(4, contacto.getDireccionContacto());
            statement.setInt(5, contacto.getId());
            statement.setInt(6, contacto.getUsuarioIdContacto());

            statement.executeUpdate();

        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }

    }


     //Elimina un usuario.
    public boolean eliminarContacto(Contacto contacto) {

        String sql = "{CALL sp_DeleteContacto(?, ?)}";

        try (
                Connection connection = Conexion.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setInt(1, contacto.getId());
            statement.setInt(2, contacto.getUsuarioIdContacto());
            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.out.println(exception.getMessage());
        }
        return false;
    }

}