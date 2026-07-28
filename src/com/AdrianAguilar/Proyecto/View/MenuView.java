package com.AdrianAguilar.Proyecto.View;

import com.AdrianAguilar.Proyecto.Model.ImageFactory;
import com.AdrianAguilar.Proyecto.Model.Imagenes;
import com.AdrianAguilar.Proyecto.Model.Usuario;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MenuView {

    private final Usuario usuario;

    double x, y;

    public MenuView(Usuario usuario) {
        this.usuario = usuario;
    }

    public void menuBienvenida(Stage primaryStage) {


        primaryStage.show();
    }

    public void animacionImagen(Node node){
        ScaleTransition st = new ScaleTransition(Duration.millis(200), node);
        st.setToX(2);
        st.setToY(2);
        st.setCycleCount(2);
        st.setAutoReverse(true);

        RotateTransition rt = new RotateTransition(Duration.millis(200), node);
        rt.setByAngle(360);
        rt.setCycleCount(3);

        st.play();
        rt.play();
    }
}
