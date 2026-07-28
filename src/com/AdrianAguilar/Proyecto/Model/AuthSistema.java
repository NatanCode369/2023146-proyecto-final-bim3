package com.AdrianAguilar.Proyecto.Model;

public class AuthSistema {

    private final Repository repository;

    public AuthSistema() {
        repository = new Repository();
    }

    /**
     * Iniciar sesión
     * @param username
     * @param password
     * @return 
     */
    public Usuario login(String username, String password) {
        return repository.login(username, password);
    }

    /**
     * Registrar usuario
     * @param usuario
     * @return 
     */
    public boolean registrarUsuario(Usuario usuario) {
        return repository.registrarUsuario(usuario);
    }

    /**
     * Verificar username repetido
     * @param username
     * @return 
     */
    public boolean existeUsername(String username) {
        return repository.existeUsername(username);
    }

    /**
     * Verificar correo repetido
     * @param email
     * @return 
     */
    public boolean existeCorreo(String email) {
        return repository.existeCorreo(email);
    }
}