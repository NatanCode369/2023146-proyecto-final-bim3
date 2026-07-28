package com.AdrianAguilar.Proyecto.Controller;

import com.AdrianAguilar.Proyecto.Model.Usuario;
import com.AdrianAguilar.Proyecto.View.Menu;
import com.AdrianAguilar.Proyecto.View.ViewLogin;
import com.AdrianAguilar.Proyecto.View.ViewRegistro;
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
        ViewLogin login = new ViewLogin();
        login.login(stage);

    }

    // REGISTRO
    public void mostrarRegistro(){

        verificarStage();
        ViewRegistro registro = new ViewRegistro();
        registro.registro(stage);

    }

    // MENU
    public void mostrarMenu(Usuario usuario){

        verificarStage();
        Menu menu = new Menu(usuario);
        menu.menuBienvenida(stage);

    }

}