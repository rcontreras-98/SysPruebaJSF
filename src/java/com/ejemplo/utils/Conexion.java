/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author rcontreras
 */
public class Conexion {

    // Datos de conexión
    private static final String URL = "jdbc:sqlserver://STCOMPU029EC:1433;databaseName=CRUDJava;encrypt=false";
    private static final String USUARIO = "sa";
    private static final String CLAVE = "@Imelda123";

    // Método para obtener conexión
    public Connection getConexion() {
        Connection conexion = null;
        try {
            // Cargar el driver (opcional en Java 6+ pero recomendado)
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // Establecer conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("Conexión exitosa a SQL Server.");
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC de SQL Server.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error de conexión a la base de datos.");
            e.printStackTrace();
        }
        return conexion;
    }

    // Método para cerrar la conexión
    public void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión.");
                e.printStackTrace();
            }
        }
    }

    /*// Método de prueba
    public static void main(String[] args) {
        Connection conn = getConexion();
        cerrarConexion(conn);
    }*/
}
