/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author alexm
 */
public class MConexionNG {
    public static String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
   
    static Connection con=null;
    
    public static Connection conectar(String user,String IP,String Port,String DB, String pw){
        try{
            Class.forName(driver);
           String url="jdbc:sqlserver://" + IP + ":" + Port + ";"
                    + "database = " + DB + ";";
            con = DriverManager.getConnection(url,user,pw);
        }catch(Exception e){
            System.out.println(e);
        }     
        System.out.println(con);
        return con;
    }
    
}
