package com.AdrianAguilar.Proyecto.Model;

public class Contacto {
    private int id;
    private String nombreContacto;
    private String telefonoContacto;
    private String correoContacto;
    private String direccionContacto;
    private int usuarioIdContacto;

    public Contacto(int id, String nombreContacto, String telefonoContacto, String correoContacto
            , int usuarioIdContacto, String direccionContacto) {
        this.id = id;
        this.nombreContacto = nombreContacto;
        this.telefonoContacto = telefonoContacto;
        this.correoContacto = correoContacto;
        this.usuarioIdContacto = usuarioIdContacto;
        this.direccionContacto = direccionContacto;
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
