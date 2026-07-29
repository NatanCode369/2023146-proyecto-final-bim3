package com.AdrianAguilar.proyecto;

import com.AdrianAguilar.proyecto.controller.SceneManagerController;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class Main extends Application {
    public static void main(String[] args) {
        Application.launch(args);
    }
    
    @Override
    public void start(Stage stage) {
        stage.initStyle(StageStyle.TRANSPARENT);
        SceneManagerController scm = SceneManagerController.getInstance();
        scm.setStage(stage);
        scm.mostrarRegistro();
    }

    /* Nota: Por el motivo de que los componentes de JavaFX no se cargaban
    la aplicación se ejecuta desde la clase Launcher */
}
