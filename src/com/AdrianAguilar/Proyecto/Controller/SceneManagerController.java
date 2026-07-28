package com.AdrianAguilar.Proyecto.Controller;

import com.AdrianAguilar.Proyecto.Model.Usuario;
import com.AdrianAguilar.Proyecto.View.MenuView;
import com.AdrianAguilar.Proyecto.View.LoginView;
import com.AdrianAguilar.Proyecto.View.RegistroView;
import javafx.stage.Stage;

public class SceneManagerController {

    private static SceneManagerController instancia;
    private static Stage stage;

    private SceneManagerController(){}

    public static SceneManagerController getInstance(){

        if(instancia == null){
            instancia = new SceneManagerController();
        }

        return instancia;

    }

    public void setStage(Stage stage){
        SceneManagerController.stage = stage;
    }

    public Stage getStage(){
        return stage;
    }

    private void verificarStage(){

        if(stage == null){
            throw new IllegalStateException("El Stage no ha sido inicializado.");
        }
    }

    // LOGIN
    public void mostrarLogin(){

        verificarStage();
        LoginView login = new LoginView();
        login.login(stage);

    }

    // REGISTRO
    public void mostrarRegistro(){

        verificarStage();
        RegistroView registro = new RegistroView();
        registro.registro(stage);

    }

    // MENU
    public void mostrarMenu(Usuario usuario){

        verificarStage();
        MenuView menuView = new MenuView(usuario);
        menuView.menuBienvenida(stage);

    }

}