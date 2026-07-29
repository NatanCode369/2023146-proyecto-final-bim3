package com.AdrianAguilar.Proyecto.Model;

public enum Imagenes {
    LOGO("../Resources/Images/descarga1.jpg"),
    MENU("../Resources/Images/descarga.jpg");

    private final String ruta;

    Imagenes(String ruta) {
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }
}
