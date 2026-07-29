package com.AdrianAguilar.proyecto.model;

public class Contacto {
    private int id;
    private String nombreContacto;
    private String telefonoContacto;
    private String correoContacto;
    private String direccionContacto;
    private int usuarioIdContacto;

    public Contacto(String nombreContacto, String telefonoContacto, String correoContacto
            , String direccionContacto) {
        this.nombreContacto = nombreContacto;
        this.telefonoContacto = telefonoContacto;
        this.correoContacto = correoContacto;
        this.direccionContacto = direccionContacto;
    }

    public Contacto(String nombreContacto, String telefonoContacto, String correoContacto, String direccionContacto, int usuarioIdContacto) {
        this.nombreContacto = nombreContacto;
        this.telefonoContacto = telefonoContacto;
        this.correoContacto = correoContacto;
        this.direccionContacto = direccionContacto;
        this.usuarioIdContacto = usuarioIdContacto;
    }

    public Contacto(int usuarioIdContacto) {
        this.usuarioIdContacto = usuarioIdContacto;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getNombreContacto() {
        return nombreContacto;
    }

    public void setNombreContacto(String nombreContacto) {
        this.nombreContacto = nombreContacto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioIdContacto() {
        return usuarioIdContacto;
    }

    public void setUsuarioIdContacto(int usuarioIdContacto) {
        this.usuarioIdContacto = usuarioIdContacto;
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public void setCorreoContacto(String correoContacto) {
        this.correoContacto = correoContacto;
    }

    public String getDireccionContacto() {
        return direccionContacto;
    }

    public void setDireccionContacto(String direccionContacto) {
        this.direccionContacto = direccionContacto;
    }
}
