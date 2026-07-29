package com.AdrianAguilar.proyecto.controller;

import com.AdrianAguilar.proyecto.model.Contacto;
import com.AdrianAguilar.proyecto.model.Repository;
import com.AdrianAguilar.proyecto.view.LoginView;

public class ControllerLogin {
    LoginView vl;
    Repository repo;

    public ControllerLogin(LoginView vl) {
        this.vl = vl;
        repo = new Repository();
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

        if (repo.login(username, password)) {
            mostrarError();
            return;
        }


        SceneManagerController.getInstance();
        SceneManagerController.getInstance().mostrarMenu(new Contacto(usuario.getId()));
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