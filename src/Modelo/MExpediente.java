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
import java.util.Date;
import javax.swing.JOptionPane;

/**
 *is the main class of the "MExpediente" model in which the following methods are used
 * @author kb736
 */
public class MExpediente {
    private PreparedStatement ps;

    public ResultSet CargarComboPatologias(Connection con) {
        try {
            String query = "SELECT * FROM TbTipoPatologias";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }

    }
    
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
     * is a ResulSet method that load the data of the table responsible by a sqlserver query
     * @param con
     * @param IDpaciente
     * @return 
     */
    public ResultSet CargarResponsable(Connection con, int IDpaciente) {
        try {
            String query = "SELECT * FROM TbResponsablePacientes WHERE id_pac=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, IDpaciente);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }

    }
    
    /**
     * is a ResulSet method that load the data of the table relative by a sqlserver query
     * @param con
     * @param IDresponsable
     * @return 
     */
    public ResultSet CargarParentesco(Connection con, int IDresponsable) {
        try {
            String query = "SELECT * FROM TbResponsables WHERE id_responsable = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, IDresponsable);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }

    }
    
    /**
     * is a Boolean method that insert by sql server query data into the table files 
     * @param fecha
     * @param IDpaciente
     * @param antecedentes
     * @param tipoP
     * @param con
     * @return 
     */
    public boolean registrarExpedienteModel(String fecha, int IDpaciente, String antecedentes, int tipoP,Connection con) {
        try {
             String query = "INSERT INTO TbExpedientes VALUES (?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, fecha);
             ps.setInt(2, IDpaciente);
             ps.setString(3, antecedentes);
             ps.setInt(4, tipoP);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos del expediente. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
}
