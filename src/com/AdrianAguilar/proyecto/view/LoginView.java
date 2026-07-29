package com.AdrianAguilar.proyecto.view;
import com.AdrianAguilar.proyecto.controller.ControllerLogin;
import com.AdrianAguilar.proyecto.model.ImageFactory;
import com.AdrianAguilar.proyecto.model.Imagenes;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;


public class LoginView {
    private double x, y;
    private TextField cajaUserName;
    private PasswordField cajaPassWord;
    private final Alert alert = new Alert(Alert.AlertType.ERROR);

    public LoginView() {
    }

    public void login(Stage primaryStage) {
        Label titulo = new Label("Iniciar Sesión");
        Label labelUserName = new Label("Ingrese su nombre de usuario");
        Label labelPass = new Label("Ingrese su contraseña");

        cajaUserName = new TextField();
        cajaUserName.setPrefWidth(Double.MAX_VALUE);
        cajaUserName.setPrefHeight(20);
        cajaUserName.setPromptText("  example@gmail.com");

        cajaPassWord = new PasswordField();
        cajaPassWord.setPrefWidth(Double.MAX_VALUE);
        cajaPassWord.setPrefHeight(20);
        cajaPassWord.setPromptText("  A1B2C3");

        Button btnIngresar = new Button("Ingresar");
        btnIngresar.setPrefHeight(35);
        btnIngresar.setPrefWidth(Double.MAX_VALUE);
        btnIngresar.setCursor(Cursor.HAND);
        btnIngresar.setOnAction(
                actionEvent -> cl.validarCredenciales()
        );

        Label reenviarRegistro = new Label("¿Ya tienes una cuenta? Inicia Sesión");
        reenviarRegistro.setWrapText(true);
        reenviarRegistro.setPrefHeight(30);
        reenviarRegistro.setCursor(Cursor.HAND);
        reenviarRegistro.setOnMouseClicked( e -> cl.volverRegistro());

        VBox cajaFormulario = new VBox(titulo, labelUserName, cajaUserName,
                labelPass, cajaPassWord, reenviarRegistro);
        cajaFormulario.setSpacing(10);

        VBox rigthBox = new VBox(cajaFormulario, btnIngresar);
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
        /*AnchorPane.setTopAnchor(img1, 100.0);
        AnchorPane.setLeftAnchor(img1, 70.0);*/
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


        Scene scene = new Scene(contenedorMain, 750, 500);
        scene.getStylesheets().add(String.valueOf(getClass().getResource("estilos.css")));
        titulo.getStyleClass().add("titulo");
        rigthBox.getStyleClass().add("right-box");
        contenedorMain.getStyleClass().add("contenedor-main");
        labelUserName.getStyleClass().add("label-login");
        labelPass.getStyleClass().add("label-login");
        cajaUserName.getStyleClass().add("cajas");
        cajaPassWord.getStyleClass().add("cajas");
        btnIngresar.getStyleClass().add("btn-ingresar");
        btnCerrarPrograma.getStyleClass().add("btn-cerrar");
        img1.getStyleClass().add("img");
        reenviarRegistro.getStyleClass().add("link-label");

        scene.setFill(Color.TRANSPARENT);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    ControllerLogin cl = new ControllerLogin(this);

    public TextField getCajaUserName() {
        return cajaUserName;
    }

    public PasswordField getCajaPassWord() {
        return cajaPassWord;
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

    public void agregarEstiloError() {
            cajaUserName.getStyleClass().add("error");
            cajaPassWord.getStyleClass().add("error");
    }
    public void quitarEstiloError() {
        cajaUserName.getStyleClass().remove("error");
        cajaPassWord.getStyleClass().remove("error");
    }

    public void mostrarAlert() {
        alert.setTitle("Error");
        alert.setHeaderText("Datos inválidos");
        alert.setContentText("Por favor ingrese las credenciales correctas");
        alert.show();
    }

    public void mostrarAlert1() {
        alert.setTitle("Error");
        alert.setHeaderText("Campos Obligatorios");
        alert.setContentText("Por favor llene todas las casillas");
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

