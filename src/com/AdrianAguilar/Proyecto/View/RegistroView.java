package com.AdrianAguilar.Proyecto.View;

import com.AdrianAguilar.Proyecto.Controller.ControllerRegistro;
import com.AdrianAguilar.Proyecto.Model.ImageFactory;
import com.AdrianAguilar.Proyecto.Model.Imagenes;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RegistroView {
    private double x, y;
    private TextField cajaNombre;
    private TextField cajaUserName;
    private TextField cajaCorreo;
    private PasswordField cajaPassWord;
    private PasswordField cajaConfirmPassword;
    private final Alert alert = new Alert(Alert.AlertType.ERROR);

    public RegistroView() {
    }

    public void registro(Stage primaryStage) {
        Label titulo = new Label("Registrate");
        Label labelNombreCompleto = new Label("Ingrese su nombre nompleto");
        Label labelUserName = new Label("Ingrese un nombre de usuario");
        Label labelCorreo = new Label("Ingrese un correo");
        Label labelPass = new Label("Ingrese una contraseña");
        Label labelConfirmPass = new Label("Confirme la contraseña");

        cajaNombre = new TextField();
        cajaNombre.setPrefWidth(Double.MAX_VALUE);
        cajaNombre.setPrefHeight(20);
        cajaNombre.setPromptText("  Juan Pérez");
        
        cajaUserName = new TextField();
        cajaUserName.setPrefWidth(Double.MAX_VALUE);
        cajaUserName.setPrefHeight(20);
        cajaUserName.setPromptText("  not.juan_perez");
        
        cajaCorreo = new TextField();
        cajaCorreo.setPrefWidth(Double.MAX_VALUE);
        cajaCorreo.setPrefHeight(20);
        cajaCorreo.setPromptText("  example@gmail.com");

        cajaPassWord = new PasswordField();
        cajaPassWord.setPrefWidth(Double.MAX_VALUE);
        cajaPassWord.setPrefHeight(20);
        cajaPassWord.setPromptText("  A1B2C3");
        
        cajaConfirmPassword = new PasswordField();
        cajaConfirmPassword.setPrefWidth(Double.MAX_VALUE);
        cajaConfirmPassword.setPrefHeight(20);
        cajaConfirmPassword.setPromptText("  A1B2C3");

        Button btnRegistrar = new Button("Ingresar");
        btnRegistrar.setPrefHeight(35);
        btnRegistrar.setPrefWidth(Double.MAX_VALUE);
        btnRegistrar.setCursor(Cursor.HAND);
        btnRegistrar.setOnAction( ActionEvent -> {
            cr.registrarUsuario();
        });

        Label reenviarLogin = new Label("¿Ya tienes una cuenta? Inicia Sesión");
        reenviarLogin.setWrapText(true);
        reenviarLogin.setPrefHeight(30);
        reenviarLogin.setCursor(Cursor.HAND);
        reenviarLogin.setOnMouseClicked( e -> cr.volverLogin());

        VBox cajaFormulario = new VBox(titulo,
                labelNombreCompleto, cajaNombre,
                labelUserName, cajaUserName,
                labelCorreo, cajaCorreo,
                labelPass, cajaPassWord,
                labelConfirmPass, cajaConfirmPassword, reenviarLogin);
        cajaFormulario.setSpacing(10);

        VBox rigthBox = new VBox(cajaFormulario, btnRegistrar);
        rigthBox.setAlignment(Pos.CENTER);
        rigthBox.setPrefHeight(180);
        rigthBox.setPrefWidth(300);
        rigthBox.setPadding(new Insets(35));
        rigthBox.setSpacing(10);

        DropShadow ds = new DropShadow();
        ds.setRadius(15);
        ds.setOffsetY(5);
        rigthBox.setEffect(ds);

        Button btnCerrarPrograma = new Button("X");
        btnCerrarPrograma.setPrefHeight(25);
        btnCerrarPrograma.setPrefWidth(25);
        btnCerrarPrograma.setOnMouseClicked(
                MouseEvent -> System.exit(0)
        );

        ImageView img1 = new ImageView(ImageFactory.load(Imagenes.LOGO));
        img1.setFitHeight(240);
        img1.setFitWidth(240);
        Rectangle clip = new Rectangle(img1.getFitWidth(), img1.getFitHeight());
        clip.setArcHeight(50);
        clip.setArcWidth(50);
        img1.setClip(clip);
        img1.setEffect(ds);
        img1.setOnMouseEntered(mouseEvent -> animacionImagen(img1));

        AnchorPane contenedorMain = new AnchorPane(rigthBox, btnCerrarPrograma);
        contenedorMain.setPadding(new Insets(10));
        AnchorPane.setTopAnchor(rigthBox, 80.0);
        AnchorPane.setRightAnchor(rigthBox, 60.0);
        AnchorPane.setTopAnchor(btnCerrarPrograma, 15.0);
        AnchorPane.setRightAnchor(btnCerrarPrograma, 15.0);
        AnchorPane.setTopAnchor(img1, 100.0);
        AnchorPane.setLeftAnchor(img1, 70.0);
        contenedorMain.setOnMousePressed(
                mouseEvent -> {
                    x = mouseEvent.getScreenX() - primaryStage.getX();
                    y = mouseEvent.getScreenY() - primaryStage.getY();
                }
        );
        contenedorMain.setOnMouseDragged(
                mouseEvent -> {
                    primaryStage.setX(mouseEvent.getScreenX() - x);
                    primaryStage.setY(mouseEvent.getScreenY() - y);
                }
        );


        Scene scene = new Scene(contenedorMain, 850, 700);
        scene.getStylesheets().add(String.valueOf(getClass().getResource("estilos.css")));
        titulo.getStyleClass().add("titulo");
        rigthBox.getStyleClass().add("right-box");
        contenedorMain.getStyleClass().add("contenedor-main");
        labelUserName.getStyleClass().add("label-login");
        labelPass.getStyleClass().add("label-login");
        cajaNombre.getStyleClass().add("cajas");
        cajaUserName.getStyleClass().add("cajas");
        cajaCorreo.getStyleClass().add("cajas");
        cajaPassWord.getStyleClass().add("cajas");
        cajaConfirmPassword.getStyleClass().add("cajas");
        btnRegistrar.getStyleClass().add("btn-ingresar");
        btnCerrarPrograma.getStyleClass().add("btn-cerrar");
        img1.getStyleClass().add("img");
        reenviarLogin.getStyleClass().add("link-label");

        scene.setFill(Color.TRANSPARENT);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    ControllerRegistro cr = new ControllerRegistro(this);

    public TextField getCajaNombre() {
        return cajaNombre;
    }

    public TextField getCajaUserName() {
        return cajaUserName;
    }

    public TextField getCajaCorreo() {
        return cajaCorreo;
    }

    public PasswordField getCajaPassWord() {
        return cajaPassWord;
    }

    public PasswordField getCajaConfirmPassword() {
        return cajaConfirmPassword;
    }

    public void effectShake(Node... nodes){
        for(Node node : nodes){
            TranslateTransition t = new TranslateTransition(Duration.millis(70), node);
            t.setFromX(-8);
            t.setToX(8);
            t.setCycleCount(6);
            t.setAutoReverse(true);
            t.play();
        }
    }
    
    public void mostrarMensajeExito(String message) {
        alert.setTitle("Mensaje de verificación");
        alert.setHeaderText("Ningún error");
        alert.setContentText(message);
    }

    public void agregarEstiloError() {
            cajaUserName.getStyleClass().add("error");
            cajaPassWord.getStyleClass().add("error");
            cajaNombre.getStyleClass().add("error");
            cajaCorreo.getStyleClass().add("error");
            cajaConfirmPassword.getStyleClass().add("error");
    }
    public void quitarEstiloError() {
        cajaUserName.getStyleClass().add("error");
            cajaPassWord.getStyleClass().add("error");
            cajaNombre.getStyleClass().add("error");
            cajaCorreo.getStyleClass().add("error");
            cajaConfirmPassword.getStyleClass().add("error");
    }

    public void mostrarAlert(String message) {
        alert.setTitle("Error");
        alert.setHeaderText("Datos inválidos");
        alert.setContentText(message);
        alert.show();
    }

    public void mostrarAlert1(String message) {
        alert.setTitle("Error");
        alert.setHeaderText("Campos Obligatorios");
        alert.setContentText(message);
        alert.show();
    }

    public void animacionImagen(Node node){
        TranslateTransition tt = new TranslateTransition(Duration.millis(200), node);
        tt.setToX(-4);
        tt.setToY(4);
        tt.setCycleCount(3);
        tt.setAutoReverse(true);

        RotateTransition rt = new RotateTransition(Duration.millis(200), node);
        rt.setByAngle(360);
        rt.setCycleCount(2);

        tt.play();
        rt.play();
    }
}
