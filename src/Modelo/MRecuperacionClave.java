/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author alexm
 */
public class MRecuperacionClave {
   PreparedStatement ps;
    
    public ResultSet obtenerUsuarioAdmin(String usuario, String clave/*, String correo*/, Connection con){
         try {
             //String query="SELECT * FROM VwUsuario where usuario=? and clave=? AND correo_emp = ?";      
             String query="SELECT * FROM VwUsuario where usuario=? and clave=?";      
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ps.setString(2, clave);
             //ps.setString(3, correo);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
        
    }
    
    public ResultSet comprobarCargoUsuario(String usuario, Connection con){
         try {
             String query="SELECT * FROM VwUsuario where usuario=?";      
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
        
    }
    
     public ResultSet obtenerUsuarioCorreo(String usuario, Connection con){
         try {
             String query="SELECT * FROM VwUsuario where usuario=?";      
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
        
    }
     
     public ResultSet obtenerPreguntaSeguridad(String usuario, Connection con){
          try {
             String query="SELECT * FROM vwPreguntaSeguridad where usuario=?";      
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
     }
    
    public boolean ActualizarUsuario(String usuario, String clave, Connection con){
         try {
             String query="UPDATE VwUsuario SET clave=? where usuario=?";      
             ps=con.prepareStatement(query);
             ps.setString(1, clave);
             ps.setString(2, usuario);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
        } catch (Exception e) {
            return false;
        }
        
    }
    
    public ResultSet cargarPregunta(Connection con){
        try {
             String query="SELECT * FROM TbPreguntasSeguridad";      
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
    
    public boolean RegistrarPregunta(int id_pregunta, int id_usuario, String respuesta, Connection con) {
        try {
            String query = "INSERT INTO TbRespuestasPreguntaSeguridad VALUES (?,?,?)";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_pregunta);
            ps.setInt(2, id_usuario);
            ps.setString(3, respuesta);
            if (ps.executeUpdate() == 1) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al ingresar los datos de la consulta. " + e.toString());
            return false;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error crítico. " + ex.toString());
            return false;
        }
    }
    
}
