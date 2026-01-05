package com.mycompany.smartocupation;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/smartocupation_db";
    private static final String USER = "root";
    private static final String PASS = "1234"; 

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private ConexionBD() {
    }
}

