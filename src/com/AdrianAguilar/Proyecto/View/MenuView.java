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
    VBox contenedorSecundario;
    static Button btnContinuar;
    double x, y;

    public MenuView(Usuario usuario) {
        this.usuario = usuario;
    }

    public void menuBienvenida(Stage primaryStage) {
        Label titulo = new Label("Bienvenido " + usuario.getRol() + " " + usuario.getNombreCompleto());
        titulo.setAlignment(Pos.CENTER);
        titulo.setMaxWidth(Double.MAX_VALUE);
        titulo.setWrapText(true);
        titulo.setTextAlignment(TextAlignment.CENTER);
        Label contenido = new Label("Presione el botón para continuar");
        contenido.setAlignment(Pos.CENTER);
        contenido.setMaxWidth(Double.MAX_VALUE);
        contenido.setTextAlignment(TextAlignment.CENTER);
        btnContinuar = new Button("Continuar");
        btnContinuar.setOnAction(
                actionEvent -> System.exit(0)
        );

        DropShadow ds = new DropShadow();
        ds.setRadius(15);
        ds.setOffsetY(5);
        btnContinuar.setEffect(ds);

        ImageView imageView = new ImageView(ImageFactory.load(Imagenes.MENU));
        imageView.setFitWidth(170);
        imageView.setFitHeight(170);
        Rectangle clip = new Rectangle(imageView.getFitWidth(), imageView.getFitHeight());
        clip.setArcHeight(150);
        clip.setArcWidth(150);
        imageView.setClip(clip);
        imageView.setEffect(ds);
        imageView.setOnMouseEntered(mouseEvent -> animacionImagen(imageView));

        contenedorSecundario = new VBox( titulo, contenido, btnContinuar);
        contenedorSecundario.setPrefSize(500, 400);
        contenedorSecundario.setAlignment(Pos.CENTER);
        contenedorSecundario.setFillWidth(false);
        contenedorSecundario.setPadding(new Insets(10));
        contenedorSecundario.setSpacing(15);

        Scene scene = new Scene(contenedorSecundario);

        contenedorSecundario.setOnMousePressed(
                mouseEvent -> {
                    x = mouseEvent.getScreenX() - primaryStage.getX();
                    y = mouseEvent.getScreenY() - primaryStage.getY();
                }
        );
        contenedorSecundario.setOnMouseDragged(
                mouseEvent -> {
                    primaryStage.setX(mouseEvent.getScreenX() - x);
                    primaryStage.setY(mouseEvent.getScreenY() - y);
                }
        );
        scene.getStylesheets().add(
                String.valueOf(getClass().getResource("estilos.css"))
        );
        titulo.getStyleClass().add("titulo");
        contenido.getStyleClass().add("label-login");
        btnContinuar.getStyleClass().add("btn-ingresar");
        contenedorSecundario.getStyleClass().add("contenedor-principal");

        scene.setFill(Color.TRANSPARENT);
        primaryStage.setScene(scene);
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
