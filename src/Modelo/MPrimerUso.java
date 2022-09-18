/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author alexm
 */
public class MPrimerUso {
    PreparedStatement ps;
    
     public int comprobarExistenciaEmpresa(Connection con) {
        try {
            String query = "SELECT * FROM TbEmpresas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return 2;
            } else {
                return 1;
            }
        } catch (Exception e) {
            return -1;
        }       
    }
     
     public int ComprobarUsuario(Connection con) {
        try {
            String query = "SELECT * FROM TbUsuarios";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return 1; // Existe
            }else{
                return 0; // No existe
            }
        } catch (Exception e) {
            return -1; // Error de procedimiento
        }
    }
    
}
