package com.AdrianAguilar.Proyecto.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String USER = "IN4AM";
    private static final String PASSWORD = "@dmin4AM";
    private static final String URL ="jdbc:mysql://localhost:3306/proyecto_final_bim3_in4am";

    public static void conectarDBstatic() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el Driver JDBC.");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
