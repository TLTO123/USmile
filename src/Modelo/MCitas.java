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
 *is the main class of the "MCitas" model in which the following methods are used
 * @author kb736
 */
public class MCitas {
    
    private PreparedStatement ps;
    
    /**
     * is a ResulSet method that load the data of the appointment status by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarComboEstadoCitas(Connection con) {
        try {
            String query = "SELECT * FROM TbEstadoCitas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
    
    /**
     * IS a Boolean method that insert by sql server query data into the appointment table 
     * @param fecha
     * @param hora
     * @param id_usuario
     * @param id_pac
     * @param id_estadoCita
     * @param con
     * @return 
     */
    public boolean registrarCitasModel( String fecha, String hora, int id_usuario, int id_pac, int id_estadoCita,Connection con){
         try {
             String query = "INSERT INTO TbCitas VALUES (?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, fecha);
             ps.setString(2, hora);
             ps.setInt(3, id_usuario);
             ps.setInt(4, id_pac);
             ps.setInt(5, id_estadoCita);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos de la cita. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
     }
    
    /**
     * IS a Boolean method that delete by sql server query the selected data from the appointment table 
     * @param ID
     * @param con
     * @return 
     */
    public Boolean EliminarCita(int ID, Connection con) {
        try {  
            String query = "DELETE TbCitas WHERE id_cita = "+ ID;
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
     * Is a ResultSet method that load by sql server query the entire data from the view of appointments.
     * @param con
     * @return 
     */
    public ResultSet cargarTabla(Connection con) {
        try {            
            String query = "SELECT * FROM vwCitas";
            ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
            return null;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query the last id from the table appointments
     * @param con
     * @return 
     */
    public ResultSet obtenerUltimoID(Connection con) {
        try {            
            String query = "SELECT ident_current('TbCitas') as id_cita";
            ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
            return null;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query the selected id from the table appointments
     * @param id_cita
     * @param con
     * @return 
     */
    public ResultSet obtenerCita(int id_cita, Connection con) {
        try {            
            String query = "SELECT * FROM vwCitas WHERE id_cita = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_cita);
             ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
            return null;
        }
    }
    
    public ResultSet obtenerNCitasHoy(Connection con) {
        try {
            String query = "select count(id_cita) as 'N Citas' from TbCitas where fecha_cita=CONVERT (date, SYSDATETIME())";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
     public ResultSet obtenerNCitasAyer(Connection con) {
        try {
            String query = "SELECT count(id_cita) as 'N Citas' from TbCitas where fecha_cita= CONVERT(VARCHAR, DATEADD(d,-1,GETDATE()), 110)";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
     
     public ResultSet obtenerNCitasAnteayer(Connection con) {
        try {
            String query = "SELECT count(id_cita) as 'N Citas' from TbCitas where fecha_cita= CONVERT(VARCHAR, DATEADD(d,-2,GETDATE()), 110)";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
}
