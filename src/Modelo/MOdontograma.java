/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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
public class MOdontograma {
    
    PreparedStatement ps;
    
    public ResultSet CargarTablaOdontograma(Connection con) {
        try {
            String query = "SELECT * FROM VwOdontograma";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
     public ResultSet CargarTablaConsulta(Connection con) {
        try {
            String query = "SELECT * FROM VwConsultas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
     
     public ResultSet obtenerNumeroPieza(int numero,Connection con) {
        try {
            String query = "select id_pieza from TbPiezasDentales where numero_pieza="+numero;
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
     
     public ResultSet SearchConsulta(String nombre, Connection con) {
        try {
            String query = "SELECT * FROM VwConsultas WHERE [N° de consulta] like(?) or [Apellidos del paciente] like(?) or [N° de cita] like(?)";
            ps = con.prepareStatement(query);
            ps.setString(1, nombre);
            ps.setString(2, nombre);
            ps.setString(3, nombre);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            return  null;
        }
     }
     
     public ResultSet SearchOdontograma(String nombre, Connection con) {
        try {
            String query = "SELECT * FROM VwOdontograma WHERE [N° de consulta] like(?) or [Diagnóstico] like(?) or [Número de pieza] like(?)";
            ps = con.prepareStatement(query);
            ps.setString(1, nombre);
            ps.setString(2, nombre);
            ps.setString(3, nombre);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            return  null;
        }
     }
     
     public boolean registrarOdontograma(int idConsulta, String diagnostico, int idPieza, int posicion,Connection con) {
        try {
             String query = "INSERT INTO TbDetalleConsultas VALUES (?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setInt(1, idConsulta);
             ps.setString(2, diagnostico);
             ps.setInt(3, idPieza);
             ps.setInt(4, posicion);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos del odontograma. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
     
     public boolean ActualizarOdontograma(int idConsulta, String diagnostico, int idPieza, int posicion,Connection con,int idDetalle) {
        try {
             String query = "UPDATE TbDetalleConsultas SET id_consulta=?,diagnostico=?,id_pieza=?,posicion=? WHERE id_detalle_consulta=?";
             ps=con.prepareStatement(query);
             ps.setInt(1, idConsulta);
             ps.setString(2, diagnostico);
             ps.setInt(3, idPieza);
             ps.setInt(4, posicion);
             ps.setInt(5, idDetalle);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos del odontograma. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
     
     public Boolean EliminarOdontograma(int ID, Connection con) {
        try {  
            String query = "DELETE TbDetalleConsultas WHERE id_detalle_consulta = "+ ID;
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
