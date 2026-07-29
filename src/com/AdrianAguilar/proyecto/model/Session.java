package com.AdrianAguilar.proyecto.model;

public class Session {
    private String username;
    private String password;
    private int id;

    public Session(String username, String password, int id) {
        this.username = username;
        this.password = password;
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
