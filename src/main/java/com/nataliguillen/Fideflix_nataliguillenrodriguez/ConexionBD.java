package com.nataliguillen.Fideflix_nataliguillenrodriguez;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Atributos
    private static final String URL = "jdbc:mysql://localhost:3306/fideflix";
    private static final String USUARIO = "fideflix_user";
    private static final String CONTRASENA = "Fideflix2026!";

    // Conexion
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

}