package com.AdrianAguilar.proyecto.controller;

import com.AdrianAguilar.proyecto.model.Contacto;
import com.AdrianAguilar.proyecto.model.Repository;
import com.AdrianAguilar.proyecto.model.Session;
import com.AdrianAguilar.proyecto.model.Usuario;
import com.AdrianAguilar.proyecto.view.MenuView;

public class ControllerMenu {
    MenuView menuView;
    Repository repository;

    public ControllerMenu(MenuView menuView) {
        this.menuView = menuView;
        this.repository = new Repository();
    }

    public void actualizarContactos(Session ss) {
        if (repository.cargarContactosUsuario(ss.getId()) != null){
            repository.cargarContactosUsuario(ss.getId());
        }
    }

    public void nuevoContacto() {
        String extension = "@kinal.edu.gt";

        menuView.getBtnCrearContacto().setOnAction(e -> {
            menuView.getFormulario().setDisable(false);

            if (menuView.getCajaCorreo().getText().endsWith(extension)) {
                repository.crearContacto(
                        new Contacto(
                                menuView.getCajaNombre().getText(),
                                menuView.getCajaTelefono().getText(),
                                menuView.getCajaCorreo().getText(),
                                menuView.getCajaDireccion().getText()
                        )
                );
            }
            menuView.getFormulario().setDisable(true);
        });

    }

    public void habilitarBotones() {
        menuView.getBtnEditarContacto().setDisable(false);
        menuView.getBtnEliminarContacto().setDisable(false);
    }

    public void deshabilitarBotones() {
        menuView.getBtnEditarContacto().setDisable(true);
        menuView.getBtnEliminarContacto().setDisable(true);
    }

    public void editarContacto(Session ss) {
        menuView.setCajasFormulario(
                new Contacto(
                        menuView.getTablaContactos().getSelectionModel()
                                .getSelectedItem().getNombreContacto(),
                        menuView.getTablaContactos().getSelectionModel()
                                .getSelectedItem().getTelefonoContacto(),
                        menuView.getTablaContactos().getSelectionModel()
                                .getSelectedItem().getCorreoContacto(),
                        menuView.getTablaContactos().getSelectionModel()
                                .getSelectedItem().getDireccionContacto()
                )
        );

        Contacto cc = new Contacto(
                menuView.getCajaNombre().getText(),
                menuView.getCajaTelefono().getText(),
                menuView.getCajaCorreo().getText(),
                menuView.getCajaDireccion().getText()
        );

        menuView.getBtnGuardarContacto().setOnAction( e -> {
            repository.actualizarContacto(cc);
            actualizarContactos(ss);
        });
    }
}
