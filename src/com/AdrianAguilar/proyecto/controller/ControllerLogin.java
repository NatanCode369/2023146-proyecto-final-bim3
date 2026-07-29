package com.AdrianAguilar.proyecto.controller;

import com.AdrianAguilar.proyecto.model.Repository;
import com.AdrianAguilar.proyecto.model.Session;
import com.AdrianAguilar.proyecto.model.Usuario;
import com.AdrianAguilar.proyecto.view.LoginView;

public class ControllerLogin {
    LoginView vl;
    Repository repo;
    Session ss;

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

        Usuario usuario = repo.login(username, password);
        if (usuario == null) {
            mostrarError();
            return;
        }

        ss = new Session(usuario.getUsername(), usuario.getPassword(), usuario.getId());
        SceneManagerController.getInstance();
        SceneManagerController.getInstance().mostrarMenu();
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

    public Session getSs() {
        return ss;
    }
}