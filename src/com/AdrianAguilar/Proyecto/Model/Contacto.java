package com.AdrianAguilar.Proyecto.Model;

public class Contacto {
    private int id;
    private String nombreContacto;
    private String telefonoContacto;
    private String correoContacto;
    private String usuarioIdContacto;

    public Contacto(int id, String nombreContacto, String telefonoContacto, String correoContacto, String usuarioIdContacto) {
        this.id = id;
        this.nombreContacto = nombreContacto;
        this.telefonoContacto = telefonoContacto;
        this.correoContacto = correoContacto;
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

    public String getUsuarioIdContacto() {
        return usuarioIdContacto;
    }

    public void setUsuarioIdContacto(String usuarioIdContacto) {
        this.usuarioIdContacto = usuarioIdContacto;
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public void setCorreoContacto(String correoContacto) {
        this.correoContacto = correoContacto;
    }
}
