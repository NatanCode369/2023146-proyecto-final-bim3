package com.AdrianAguilar.Proyecto.Controller;

import com.AdrianAguilar.Proyecto.Model.AuthSistema;
import com.AdrianAguilar.Proyecto.Model.Usuario;
import com.AdrianAguilar.Proyecto.View.LoginView;

public class ControllerLogin {
    LoginView vl;
    AuthSistema as;

    public ControllerLogin(LoginView vl) {
        this.vl = vl;
        as = new AuthSistema();
    }

    public void validarCredenciales() {

        String username = vl.getCajaUserName().getText();
        String password = vl.getCajaPassWord().getText();

        if (username.isBlank()){
            mostrarError1();
            limpiarcajas();
            return;
        }

        if (password.isBlank()) {
            mostrarError1();
            limpiarcajas();
            return;
        }

        Usuario usuario = as.login(username, password);

        if (usuario == null) {
            mostrarError();
            return;
        }
        SceneManagerController.getInstance();
        SceneManagerController.getInstance().mostrarMenu(usuario);
    }

    public void mostrarError() {
        vl.agregarEstiloError();
        vl.effectShake(vl.getCajaPassWord(), vl.getCajaUserName());
        vl.mostrarAlert();
    }

    public void volverRegistro() {
        SceneManagerController.getInstance().mostrarRegistro();
    }

    public void mostrarError1() {
        vl.agregarEstiloError();
        vl.effectShake(vl.getCajaPassWord(), vl.getCajaUserName());
        vl.mostrarAlert1();
    }

    public void limpiarcajas(){
        vl.getCajaUserName().setOnKeyPressed(keyEvent -> {
            vl.quitarEstiloError();
        });
        vl.getCajaPassWord().setOnKeyPressed(keyEvent -> {
            vl.quitarEstiloError();
        });
    }
}