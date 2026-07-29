package com.AdrianAguilar.proyecto.view;

import com.AdrianAguilar.proyecto.controller.ControllerMenu;
import com.AdrianAguilar.proyecto.model.Contacto;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MenuView {

    private Contacto contacto;
    double x, y;
    private Button btnCrearContacto;
    private Button btnEditarContacto;
    private Button btnEliminarContacto;
    private Button btnCerrarSesion;
    private Button btnGuardarContacto;
    private VBox formulario;
    private TableView<Contacto> tablaContactos;
    private TextField cajaNombre;
    private TextField cajaTelefono;
    private TextField cajaCorreo;
    private TextField cajaDireccion;


    public MenuView(Contacto contacto) {
        this.contacto = contacto;
    }

    public void initialize() {
        cm.actualizarContactos(contacto);
        ObservableList<Contacto> list = FXCollections.observableArrayList();
        tablaContactos.setItems(list);
    }

    public void menuBienvenida(Stage primaryStage) {
        btnCrearContacto = new Button(" Nuevo Contacto ");
        btnCrearContacto.setPadding(new Insets(5));
        btnCrearContacto.setAlignment(Pos.CENTER);
        btnCrearContacto.setPrefSize(35, 20);
        btnCrearContacto.setOnAction(e -> cm.nuevoContacto());

        btnEditarContacto = new Button(" Nuevo Contacto ");
        btnEditarContacto.setPadding(new Insets(5));
        btnEditarContacto.setAlignment(Pos.CENTER);
        btnEditarContacto.setPrefSize(35, 20);
        btnEditarContacto.setOnAction(e -> cm.editarContacto());

        btnEliminarContacto = new Button(" Nuevo Contacto ");
        btnEliminarContacto.setPadding(new Insets(5));
        btnEliminarContacto.setAlignment(Pos.CENTER);
        btnEliminarContacto.setPrefSize(35, 20);

        btnCerrarSesion = new Button(" Nuevo Contacto ");
        btnCerrarSesion.setPadding(new Insets(5));
        btnCerrarSesion.setAlignment(Pos.CENTER);
        btnCerrarSesion.setPrefSize(35, 20);

        ToolBar barraSuperior = new ToolBar(
                btnCrearContacto, btnEditarContacto, btnEliminarContacto, btnCerrarSesion
        );
        barraSuperior.setOrientation(Orientation.HORIZONTAL);
        barraSuperior.setPrefSize(650, 100);

        DropShadow ds = new DropShadow();
        ds.setRadius(15);
        ds.setOffsetY(5);
        barraSuperior.setEffect(ds);

        Label tituloFormulario = new Label("Información de Contacto");
        cajaNombre = new TextField();
        cajaNombre.setPrefWidth(Double.MAX_VALUE);
        cajaNombre.setPrefHeight(20);
        cajaNombre.setPromptText("Ingrese un nombre para el contacto");

        cajaTelefono = new TextField();
        cajaTelefono.setPrefWidth(Double.MAX_VALUE);
        cajaTelefono.setPrefHeight(20);
        cajaTelefono.setPromptText("Ingrese el número de teléfono");

        cajaCorreo = new TextField();
        cajaCorreo.setPrefWidth(Double.MAX_VALUE);
        cajaCorreo.setPrefHeight(20);
        cajaCorreo.setPromptText("Ingrese el correo del contacto");

        cajaDireccion = new TextField();
        cajaDireccion.setPrefWidth(Double.MAX_VALUE);
        cajaDireccion.setPrefHeight(20);
        cajaDireccion.setPromptText("Ingrese la dirección del contacto");

        formulario = new VBox(tituloFormulario, cajaNombre,
                cajaTelefono, cajaCorreo, cajaDireccion);
        formulario.setSpacing(10);
        formulario.setPadding(new Insets(5, 15, 5, 15));
        formulario.setPrefSize(250, 300);
        formulario.setAlignment(Pos.CENTER);
        formulario.setDisable(true);

        Label titutloContenedor = new Label("Contactos");
        tablaContactos.setOnMouseEntered(e -> cm.habilitarBotones());
        tablaContactos.setOnMouseExited(e -> cm.deshabilitarBotones());
        VBox contenedorTabla = new VBox(titutloContenedor, tablaContactos);
        contenedorTabla.setSpacing(10);
        contenedorTabla.setPadding(new Insets(5, 15, 5, 15));
        contenedorTabla.setPrefSize(400, 300);
        contenedorTabla.setAlignment(Pos.CENTER);

        SplitPane contenedorCentral = new SplitPane(contenedorTabla, formulario);
        contenedorCentral.setOrientation(Orientation.HORIZONTAL);
        contenedorCentral.setPadding(new Insets(8));
        contenedorCentral.setPrefSize(650, 400 );

        BorderPane contenedorPrincipal = new BorderPane();
        contenedorPrincipal.setTop(barraSuperior);
        contenedorPrincipal.setCenter(contenedorCentral);
        contenedorPrincipal.setPrefSize(650, 400);

        // Aplicaciónde estilos CSS
        btnCrearContacto.getStyleClass().add("action-button");
        btnEditarContacto.getStyleClass().add("action-button");
        btnEliminarContacto.getStyleClass().add("action-button");
        btnCerrarSesion.getStyleClass().add("danger-button");
        tituloFormulario.getStyleClass().add("form-title");
        titutloContenedor.getStyleClass().add("section-title");
        barraSuperior.getStyleClass().add("custom-toolbar");
        formulario.getStyleClass().add("form-container");
        contenedorTabla.getStyleClass().add("table-container");

        //Creación de la escena y configuración del Stage
        Scene scene = new Scene(contenedorPrincipal);

        scene.setFill(Color.TRANSPARENT);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    ControllerMenu cm = new ControllerMenu(this);

    public Button getBtnCrearContacto() {
        return btnCrearContacto;
    }

    public void setBtnCrearContacto(Button btnCrearContacto) {
        this.btnCrearContacto = btnCrearContacto;
    }

    public Button getBtnEditarContacto() {
        return btnEditarContacto;
    }

    public void setBtnEditarContacto(Button btnEditarContacto) {
        this.btnEditarContacto = btnEditarContacto;
    }

    public Button getBtnEliminarContacto() {
        return btnEliminarContacto;
    }

    public void setBtnEliminarContacto(Button btnEliminarContacto) {
        this.btnEliminarContacto = btnEliminarContacto;
    }

    public Button getBtnCerrarSesion() {
        return btnCerrarSesion;
    }

    public void setBtnCerrarSesion(Button btnCerrarSesion) {
        this.btnCerrarSesion = btnCerrarSesion;
    }

    public Button getBtnGuardarContacto() {
        return btnGuardarContacto;
    }

    public void setBtnGuardarContacto(Button btnGuardarContacto) {
        this.btnGuardarContacto = btnGuardarContacto;
    }

    public VBox getFormulario() {
        return formulario;
    }

    public void setFormulario(VBox formulario) {
        this.formulario = formulario;
    }

    public TableView<Contacto> getTablaContactos() {
        return tablaContactos;
    }

    public void setTablaContactos(TableView<Contacto> tablaContactos) {
        this.tablaContactos = tablaContactos;
    }

    public TextField getCajaNombre() {
        return cajaNombre;
    }

    public void setCajaNombre(TextField cajaNombre) {
        this.cajaNombre = cajaNombre;
    }

    public TextField getCajaTelefono() {
        return cajaTelefono;
    }

    public void setCajaTelefono(TextField cajaTelefono) {
        this.cajaTelefono = cajaTelefono;
    }

    public TextField getCajaCorreo() {
        return cajaCorreo;
    }

    public void setCajaCorreo(TextField cajaCorreo) {
        this.cajaCorreo = cajaCorreo;
    }

    public TextField getCajaDireccion() {
        return cajaDireccion;
    }

    public void setCajaDireccion(TextField cajaDireccion) {
        this.cajaDireccion = cajaDireccion;
    }
    
    public void setCajasFormulario(Contacto contacto) {
        getCajaNombre().setText(contacto.getCorreoContacto());
        getCajaTelefono().setText(contacto.getTelefonoContacto());
        getCajaCorreo().setText(contacto.getCorreoContacto());
        getCajaDireccion().setText(contacto.getDireccionContacto());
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
