package com.mycompany.gestorpedidos;

import java.sql.*;

public class ConexionBD {

    private Connection conexion;

    public ConexionBD() {
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            conexion = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost:1433;"
                    + "databaseName=gestor_pedidos;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;",
                    "sa",
                    "YourPassword123!");

            System.out.println("Conectado correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConexion() {
        return conexion;
    }

}