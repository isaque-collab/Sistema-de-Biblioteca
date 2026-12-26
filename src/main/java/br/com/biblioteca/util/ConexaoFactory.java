package br.com.biblioteca.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

    private static String env(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    private static final String URL = env("DB_URL", "jdbc:mysql://localhost:3306/biblioteca");
    private static final String USER = env("DB_USER","biblioteca");
    private static final String PASSWORD = env("DB_PASSWORD","biblioteca123");

    private static ConexaoFactory instance;

    private ConexaoFactory(){

    }

    public static ConexaoFactory getInstance(){
        if(instance == null){
            instance = new ConexaoFactory();
        }
        return instance;
    }

    public Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
