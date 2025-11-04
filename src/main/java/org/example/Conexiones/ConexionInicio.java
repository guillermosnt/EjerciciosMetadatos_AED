package org.example.Conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionInicio {

    private static Connection conexion = null;

    public static Connection getConexion() {
        try {
            if (conexion == null) {
                String url = "jdbc:sqlite:gamecube.sqlite";
                conexion = DriverManager.getConnection(url);
                System.out.println("\n[✅] CONEXIÓN ESTABLECIDA CORRECTAMENTE!");
            }
        } catch (SQLException e) {
            System.out.println("\n[❌] ERROR AL REALIZAR LA CONEXIÓN... " + e.getMessage());
        }
        return conexion;
    }
}
