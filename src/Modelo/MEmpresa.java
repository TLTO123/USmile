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
 * is the main class of the "MEmpresa" model in which the following methods are used
 * @author alexm
 */
public class MEmpresa {
    PreparedStatement ps;
    
     
     /**
      * is a ResulSet method that verify if exist any user in database
      * @param con
      * @return 
      */
     public  ResultSet comprobarExistenciaEmpresa( Connection con){
        try {
             String query="SELECT * FROM TbEmpresas";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
        
    }
     
     /**
      * is a ResulSet method that load the data of the table type of company by a sqlserver query
      * @param con
      * @return 
      */
      public ResultSet CargaComboTipoEmpresa(Connection con) {
        try {
            String query = "SELECT * FROM TbTipoEmpresas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }  
     
      /**
       * is a Boolean method that insert by sql server query data into the table company 
       * @param nombreEmpresa
       * @param NIT
       * @param representante
       * @param NRC
       * @param Direccion
       * @param logo
       * @param tipo_empresa
       * @param con
       * @return 
       */
     public boolean registrarEmpresaModel(String nombreEmpresa,String NIT,String representante,String NRC,String Direccion,byte[] logo,int tipo_empresa,Connection con){
         try {
             String query = "INSERT INTO TbEmpresas VALUES (?,?,?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, nombreEmpresa);
             ps.setString(2, NIT);
             ps.setString(3, representante);
             ps.setString(4, NRC);
             ps.setString(5, Direccion);
             ps.setBytes(6, logo);
             ps.setInt(7, tipo_empresa);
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
      * is a Boolean method that update by sql server query the selected data from the company table
      * @param id_empresa
      * @param nombre_empresa
      * @param NIT
      * @param representante_legal
      * @param NRC
      * @param direccion
      * @param logo
      * @param id_tipo_empresa
      * @param con
      * @return 
      */
      public boolean ActualizarEmpresaModel(int id_empresa, String nombre_empresa, String NIT, String representante_legal, String NRC,String direccion, byte[] logo, int id_tipo_empresa, Connection con){
        try {
            String query = "UPDATE TbEmpresas SET nombre_empresa = ?, NIT = ?, representante_legal = ?, NRC = ?, direccion= ?, logo = ?, id_tipo_empresa = ? WHERE id_empresa = ?";
            ps = con.prepareStatement(query);
            ps.setString(1, nombre_empresa);
            ps.setString(2, NIT);
            ps.setString(3, representante_legal);
            ps.setString(4, NRC);
            ps.setString(5, direccion);
            ps.setBytes(6, logo);
            ps.setInt(7, id_tipo_empresa);
            ps.setInt(8, id_empresa);
            ps.execute(); 
            if (ps.executeUpdate()==1) {
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al actualizar los datos. " + e.toString());
            return false;
        } catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
    
      /**
       * is a Boolean method that delete by sql server query the selected data from the company table
       * @param id_empresa
       * @param con
       * @return 
       */
    public boolean EliminarEmpresaModel(int id_empresa, Connection con){
        try {
            String query = "DELETE TbEmpresas WHERE id_empresa = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_empresa);
            ps.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error al eliminar los datos. " + e.toString());
            return false;
        } catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
    
    /**
     * is a ResultSet method that load by sql server query the entire data from table of company.
     * @param con
     * @return 
     */
    public ResultSet cargarTabla(Connection con) {
        try {            
            String query = "SELECT * FROM TbEmpresas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
            return null;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query the photograph of the company
     * @param id_empresa
     * @param con
     * @return 
     */
    public ResultSet CargarImagenEmpresa(int id_empresa,Connection con) {
        try {
            String query = "SELECT logo from TbEmpresas where id_empresa=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_empresa);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
}
