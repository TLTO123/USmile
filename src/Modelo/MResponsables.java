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
 * is the main class of the "Mresponsables" model in which the following methods are used
 * @author Fernando Ortiz
 */
public class MResponsables {
    
    private PreparedStatement ps;
    
    /**
     * is a ResulSet method that load the data of the table gender by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarComboGeneros(Connection con) {
        try {
            String query = "SELECT * FROM TbGeneros";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
    /**
     * is a ResultSet method that load by sql server query the entire data from table view of patients responsible.
     * @param con
     * @return 
     */
    public ResultSet CargarTablaResponsables(Connection con) {
        try {
            String query = "SELECT * FROM vwResponsable";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
    /**
     * is a Boolean method that insert by sql server query data into the table patients responsible
     * @param nombre_res
     * @param apellido_res
     * @param Dui_res
     * @param parentesco
     * @param genero_res
     * @param con
     * @return 
     */
    public boolean RegistrarResponsable(String nombre_res, String apellido_res, String Dui_res, String parentesco, int genero_res, Connection con){
    try {
             String query = "INSERT INTO TbResponsables VALUES (?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, nombre_res);
             ps.setString(2, apellido_res);
             ps.setString(3, Dui_res);
             ps.setString(4, parentesco);
             ps.setInt(5, genero_res);

             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos del responsable del paciente. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
    
    /**
     * is a Boolean method that insert by sql server query data into the table patients responsible detail
     * @param paciente
     * @param responsable
     * @param con
     * @return 
     */
    public boolean RegitrarDetalleResponsable(int paciente,int responsable,Connection con){
         try {
             String query = "INSERT INTO TbResponsablePacientes VALUES (?,?)";
             ps=con.prepareStatement(query);
             ps.setInt(1, paciente);
             ps.setInt(2, responsable);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos del responsable del paciente. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query the last inserted id of the table patients responsible
     * @param con
     * @return 
     */
    public ResultSet obtenerUltimoIDIngresado(Connection con){
         try {
             String query="SELECT ident_current('TbResponsables') as id_responsable";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    } 
    
    /**
     * is a Boolean method that delete by sql server query the selected data row from the patients responsible detail table
     * @param ID
     * @param con
     * @return 
     */
    public boolean elimnarDetalleResponsable(int ID, Connection con){
         try {  
            String query = "DELETE TbResponsablePacientes WHERE id_responsable = "+ ID;
            ps = con.prepareStatement(query);
            if (ps.executeUpdate() == 1) {
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error no se pudo eliminar el registro "+e.toString());
            return false;
        }
        catch(Exception a){
            JOptionPane.showMessageDialog(null, a.toString());
            return false;
        }
    }
    
    /**
     * is a Boolean method that delete by sql server query the selected data row from the patients responsible table
     * @param ID
     * @param con
     * @return 
     */
    public boolean eliminarResponsable(int ID, Connection con){
        try {  
            String query = "DELETE TbResponsables WHERE id_responsable = "+ ID;
            ps = con.prepareStatement(query);
            if (ps.executeUpdate() == 1) {
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error no se pudo eliminar el registro "+e.toString());
            return false;
        }
        catch(Exception a){
            JOptionPane.showMessageDialog(null, a.toString());
            return false;
        }
    }
    
}
