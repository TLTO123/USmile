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
 * is the main class of the "MPaciente" model in which the following methods are used
 * @author Fernando Ortiz
 */
public class MPaciente {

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
     * is a ResulSet method that load the data of the table civil status by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargaComboEstadoCiviles(Connection con) {
        try {
            String query = "SELECT * FROM TbEstadoCiviles";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
       
    /**
     * is a Boolean method that insert by sql server query data into the table patients 
     * @param nombre_pac
     * @param apellido_pac
     * @param telefono_pac
     * @param correo_pac
     * @param nacimiento_pac
     * @param direccion_pac
     * @param foto_pac
     * @param DUI_pac
     * @param id_genero
     * @param id_estado_civil
     * @param con
     * @return 
     */
    
    public boolean registrarPacientesModel(String nombre_pac, String apellido_pac, String telefono_pac, String correo_pac, String nacimiento_pac, String direccion_pac, byte[] foto_pac, String DUI_pac, int id_genero, int id_estado_civil, Connection con) {
        try {
             String query = "INSERT INTO TbPacientes VALUES (?,?,?,?,?,?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, nombre_pac);
             ps.setString(2, apellido_pac);
             ps.setString(3, telefono_pac);
             ps.setString(4, correo_pac);
             ps.setString(5, nacimiento_pac);
             ps.setString(6, direccion_pac);
             ps.setBytes(7, foto_pac);
             ps.setString(8, DUI_pac);
             ps.setInt(9, id_genero);
             ps.setInt(10, id_estado_civil);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al ingresar los datos del paciente. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
    
    /**
     * is a Boolean method that update by sql server query the selected data from the patients table
     * @param id_pac
     * @param nombre_pac
     * @param apellido_pac
     * @param telefono_pac
     * @param correo_pac
     * @param nacimiento_pac
     * @param direccion_pac
     * @param foto_pac
     * @param DUI_pac
     * @param id_genero
     * @param id_estado_civil
     * @param con
     * @return 
     */
    public boolean ActualizarPacientesModel(int id_pac, String nombre_pac, String apellido_pac, String telefono_pac, String correo_pac, String nacimiento_pac, String direccion_pac, byte[] foto_pac, String DUI_pac, int id_genero, int id_estado_civil, Connection con) {
        try {
             String query = "UPDATE TbPacientes SET nombres_pac=?, apellidos_pac=?, telefono_pac=?, correo_pac=?, nacimiento_pac=?, direccion_pac=?, foto_pac=?, DUI_pac=?, id_genero =?, id_estado_civil=? WHERE id_pac =?";
             ps=con.prepareStatement(query);
             ps.setString(1, nombre_pac);
             ps.setString(2, apellido_pac);
             ps.setString(3, telefono_pac);
             ps.setString(4, correo_pac);
             ps.setString(5, nacimiento_pac);
             ps.setString(6, direccion_pac);
             ps.setBytes(7, foto_pac);
             ps.setString(8, DUI_pac);
             ps.setInt(9, id_genero);
             ps.setInt(10, id_estado_civil);
             ps.setInt(11, id_pac);
             if (ps.executeUpdate()==1) {
                 return true;
             }else{
                 return false;
             }
         } catch (SQLException e) {
             JOptionPane.showMessageDialog(null, "Error al Actualizar los datos del paciente. "+e.toString());
            return false;
         }catch(Exception ex) {
           JOptionPane.showMessageDialog(null, "Error crítico. "+ex.toString());
           return false;
        }
    }
    
    /**
     * is a Boolean method that delete by sql server query the selected data from the patients table
     * @param ID
     * @param con
     * @return 
     */
     public Boolean EliminarPaciente(int ID, Connection con) {
        try {  
            String query = "DELETE TbPacientes WHERE id_pac = "+ ID;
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
      * is a Boolean method that delete by sql server query the selected data from the patients responsible table
      * @param ID
      * @param con
      * @return 
      */
      public Boolean EliminarDetalleResponsable(int ID, Connection con) {
        try {  
            String query = "DELETE TbResponsablePacientes WHERE id_pac = "+ ID;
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
     * is a ResultSet method that load by sql server query the entire data from table view of patients.
     * @param con
     * @return 
     */
    public ResultSet CargaTabla(Connection con) {
        try {
            String query = "SELECT * FROM vwPaciente";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
    /**
     * is a ResultSet method that load by sql server query the entire data from table of patients.
     * @param con
     * @return 
     */
    public ResultSet CargaTabla2(Connection con) {
        try {
            String query = "SELECT * FROM TbPacientes";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query a specify data row using the id of the table patients
     * @param con
     * @param idpac
     * @return 
     */
        public ResultSet ObtenerPaciente(Connection con, int idpac) {
        try {
            String query = "SELECT * FROM TbPacientes WHERE id_pac=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, idpac);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
        
        /**
         * Is a ResultSet method that load by sql server query a specify data row using the id of the table patients responsible
         * @param con
         * @param idpac
         * @return 
         */
        public ResultSet ObtenerResponsableEliminar(Connection con, int idpac) {
        try {
            String query = "SELECT * FROM TbResponsablePacientes WHERE id_pac=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, idpac);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
        
        /**
         * Is a ResultSet method that load by sql server query the last inserted id of the table patients
         * @param con
         * @return 
         */
       public ResultSet obtenerUltimoIDIngresado(Connection con){
         try {
             String query="SELECT TOP 1 id_pac as 'id_paciente' FROM TbPacientes ORDER BY id_pac DESC";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    } 
       
     public ResultSet SearchCrnt(String nombre, Connection con) {
        try {
            String query = "SELECT * FROM vwPaciente WHERE nombres_pac like(?) or apellidos_pac like(?) or DUI_pac like(?)";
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

}
