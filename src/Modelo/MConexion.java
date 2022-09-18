/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author alexm
 */
public class MConexion {

    public static Connection getConnection(String IP, String Port, String DB, String User, String Password) {
        Connection con;
        try {
            String url = "jdbc:sqlserver://" + IP + ":" + Port + ";"
                    + "database = " + DB + ";"
                    + "user = " + User + ";"
                    + "password = " + Password + ";"
                    + "loginTimeOut = 30";
            con = DriverManager.getConnection(url);
            return con;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return null;
        }
        
       
    }

}
