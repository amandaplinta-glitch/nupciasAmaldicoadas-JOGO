package com.mycompany.nupciasamaldicoadas.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL = "jdbc:postgresql://localhost:5432/jogo_tlp2";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgresql"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
