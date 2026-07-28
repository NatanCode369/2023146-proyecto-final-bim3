package com.AdrianAguilar.Proyecto.Controller;

import com.AdrianAguilar.Proyecto.Model.Repository;
import com.AdrianAguilar.Proyecto.Model.Roles;
import com.AdrianAguilar.Proyecto.Model.Usuario;
import com.AdrianAguilar.Proyecto.View.ViewRegistro;

public class ControllerRegistro {

    private final ViewRegistro vr;
    private final Repository repository;

    public ControllerRegistro(ViewRegistro vr) {
        this.vr = vr;
        this.repository = new Repository();
    }

    public void registrarUsuario() {

        String nombre = vr.getCajaNombre().getText().trim();
        String username = vr.getCajaUserName().getText().trim();
        String correo = vr.getCajaCorreo().getText().trim();
        String password = vr.getCajaPassWord().getText();
        String confirmar = vr.getCajaConfirmPassword().getText();

        if (nombre.isBlank() || username.isBlank() || correo.isBlank() 
                || password.isBlank() || confirmar.isBlank()) {
            mostrarError1("Debe completar todos los campos.");
            limpiarCajas();
            return;
        }

        if (!password.equals(confirmar)) {
            mostrarError("Las contraseñas no coinciden.");
            limpiarCajas();
            return;
        }

        if (repository.existeUsername(username)) {
            mostrarError("El nombre de usuario ya existe.");
            limpiarCajas();
            return;
        }

        if (repository.existeCorreo(correo)) {
            mostrarError("El correo ya está registrado.");
            limpiarCajas();
            return;
        }

        Usuario usuario = new Usuario();

        usuario.setNombreCompleto(nombre);
        usuario.setUsername(username);
        usuario.setCorreo(correo);
        usuario.setPassword(password);
        usuario.setRol(Roles.USER);

        if (repository.registrarUsuario(usuario)) {

            vr.mostrarMensajeExito("Usuario registrado correctamente.");
            SceneManagerController.getInstance().mostrarLogin();

        } else {
            mostrarError("No fue posible registrar el usuario.");
        }
    }

    public void volverLogin() {
        SceneManagerController.getInstance().mostrarLogin();
    }
    
    public void mostrarError(String message) {
        vr.agregarEstiloError();
        vr.effectShake(vr.getCajaNombre(), vr.getCajaUserName(),
                vr.getCajaCorreo(),vr.getCajaPassWord(), vr.getCajaConfirmPassword());
        vr.mostrarAlert(message);
    }

    public void mostrarError1(String message) {
        vr.agregarEstiloError();
        vr.effectShake(vr.getCajaNombre(), vr.getCajaUserName(),
                vr.getCajaCorreo(),vr.getCajaPassWord(), vr.getCajaConfirmPassword());
        vr.mostrarAlert1(message);
    }

    public void limpiarCajas(){
        vr.getCajaUserName().setOnKeyPressed(keyEvent -> {
            vr.quitarEstiloError();
        });
        vr.getCajaPassWord().setOnKeyPressed(keyEvent -> {
            vr.quitarEstiloError();
        });
        vr.getCajaNombre().setOnKeyPressed(keyEvent -> {
            vr.quitarEstiloError();
        });
        vr.getCajaCorreo().setOnKeyPressed(keyEvent -> {
            vr.quitarEstiloError();
        });
        vr.getCajaConfirmPassword().setOnKeyPressed(keyEvent -> {
            vr.quitarEstiloError();
        });
    }

}