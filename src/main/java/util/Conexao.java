/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author vinic
 */
public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/smartfinance?serverTimezone=America/Sao_Paulo";

    private static final String USER = "root";

    private static final String PASSWORD = "1701";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}