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
 * is the main class of the "MConsultas" model in which the following methods are used
 * @author Fernando Ortiz
 */
public class MConsulta {

    PreparedStatement ps;

    /**
     * is a ResulSet method that load the data of the table appointment by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarComboCitas(Connection con) {
        try {
            String query = "SELECT * FROM TbCitas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a ResulSet method that load the data of the table file by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarComboExpediente(Connection con) {
        try {
            String query = "SELECT * FROM TbExpedientes";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a Boolean method that insert by sql server query data into the table queries 
     * @param motivo
     * @param id_expediente
     * @param id_cita
     * @param con
     * @return 
     */
    public boolean RegistrarConsultas(String motivo, int id_expediente, int id_cita, Connection con) {
        try {
            String query = "INSERT INTO TbConsultas VALUES (?,?,?)";
            ps = con.prepareStatement(query);
            ps.setString(1, motivo);
            ps.setInt(2, id_expediente);
            ps.setInt(3, id_cita);

            System.out.println(motivo);
            System.out.println(id_expediente);
            System.out.println(id_cita);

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

    /**
     * is a Boolean method that update by sql server query the selected data from the queries table
     * @param id_consulta
     * @param motivo
     * @param id_expediente
     * @param id_cita
     * @param con
     * @return 
     */
    public boolean ActualizarConsultas(int id_consulta, String motivo, int id_expediente, int id_cita, Connection con) {
        try {
            String query = "UPDATE TbConsultas SET motivo_consulta =?, id_expediente =?, id_cita =? WHERE id_consulta =?";
            ps = con.prepareStatement(query);
            ps.setString(1, motivo);
            ps.setInt(2, id_expediente);
            ps.setInt(3, id_cita);
            ps.setInt(4, id_consulta);
            if (ps.executeUpdate() == 1) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al Actualizar los datos de la consulta. " + e.toString());
            return false;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error crítico. " + ex.toString());
            return false;
        }
    }
    
    /**
     * is a Boolean method that delete by sql server query the selected data from the queries table
     * @param ID
     * @param con
     * @return 
     */
    public Boolean EliminarConsulta(int ID, Connection con) {
        try {  
            String query = "DELETE TbConsultas WHERE id_consulta = "+ ID;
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
     * Is a ResultSet method that load by sql server query the entire data from table of queries.
     * @param con
     * @return 
     */
    public ResultSet CargaTabla(Connection con) {
        try {
            String query = "SELECT * FROM TbConsultas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
}
