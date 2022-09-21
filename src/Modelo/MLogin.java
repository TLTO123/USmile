/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import Controlador.CConexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * is the main class of the "MLogin" model in which the following methods are used
 * @author Estudiante
 */
public class MLogin {
    PreparedStatement ps;
    
    /**
     * is a public int method where the user is verify if credentials are correct
     * @param usuario
     * @param clave
     * @param con
     * @return 
     */
     public int ValidarLogin(String usuario, String clave,Connection con){
         int i=0;
         try {
             String query="Select * from VwUsuario where usuario=? AND clave=?";
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ps.setString(2, clave);
             ResultSet rs = ps.executeQuery();
             if (rs.next()) {
                 i=1;
             }else{
                 i=0;
             }
             return i;
         } catch (Exception e) {
             JOptionPane.showInputDialog(null, e.toString());
             return 0;
         }
    }
     
    /**
     * is a boolean method wich update each failed attempts into database 
     * @param intentos
     * @param usuario
     * @param con
     * @return 
     */
     public boolean guardarIntentos(int intentos, String usuario,Connection con){
          try {
             String query = "UPDATE TbUsuarios SET intentos=? WHERE usuario=?";
             ps=con.prepareStatement(query);
             ps.setInt(1, intentos);
             ps.setString(2, usuario);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
     }
     
     /**
      * is a ResultSet method wich select a user row of database and verify the number of attempts
      * @param usuario
      * @param con
      * @return 
      */
      public ResultSet obtenerIntentos(String usuario,Connection con) {
        try {
            String query = "SELECT * from TbUsuarios where usuario=?";
            ps = con.prepareStatement(query);
            ps.setString(1, usuario);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    } 
     
    /**
     * Is a ResultSet method that load by sql server query the photograph of the user
     * @param usuario
     * @param con
     * @return 
     */
    public ResultSet CargarImagenUsuario(String usuario,Connection con) {
        try {
            String query = "SELECT imagen_usuario from TbUsuarios where usuario=?";
            ps = con.prepareStatement(query);
            ps.setString(1, usuario);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    } 
    
    /**
     * is a ResulSet method that load the data of the table title position by a sqlserver query
     * @param usuario
     * @param con
     * @return 
     */
    public ResultSet obtenerCargoUsuario(String usuario,Connection con) {
        try {
            String query = "SELECT id_cargo from VwUsuario where usuario=?";
            ps = con.prepareStatement(query);
            ps.setString(1, usuario);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    } 
    
}
