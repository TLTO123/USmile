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
 *is the main class of the "MEmpleado" model in which the following methods are used
 * @author alexm
 */
public class MEmpleado {
    PreparedStatement ps;
    
    /**
     * is a ResulSet method that load the data of the table gender by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet cargarComboGenero(Connection con){
         try {
             String query="SELECT * FROM TbGeneros";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * is a ResulSet method that load the data of the table specialty by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet cargarComboEspecialidad(Connection con){
         try {
             String query="SELECT * FROM TbEspecialidades";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * is a ResulSet method that load the data of the table title position by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet cargarComboCargoEmp(Connection con){
         try {
             String query="SELECT * FROM TbCargos where id_cargo=3 or cargo='Practicante'";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query the entire data from table view of employees.
     * @param con
     * @return 
     */
     public ResultSet cargarTabla(Connection con){
         try {
             String query="SELECT * FROM vwEmpleado";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
     
     /**
      * Is a ResultSet method that load by sql server query the entire data from table of employees only including practicians and secretariat.
      * @param con
      * @return 
      */
     public ResultSet cargarTablaEmp(Connection con){
         try {
             String query="Select * from vwEmpleados2 where cargo='Secretaria/o' or cargo='Practicante'";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
     
     /**
      * Is a ResultSet method that load by sql server query the photograph of the employee
      * @param con
      * @param id_emp
      * @return 
      */
     public ResultSet obtenerFotoEmp(Connection con,int id_emp){
         try {
             String query="SELECT foto_emp FROM TbEmpleados WHERE id_empleado=?";
             ps=con.prepareStatement(query);
             ps.setInt(1, id_emp);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
     
     /**
      * Is a ResultSet method that load by sql server query the last inserted id of the table employee
      * @param con
      * @return 
      */
     public ResultSet obtenerUltimoIDIngresado(Connection con){
         try {
             String query="SELECT ident_current('TbEmpleados') as id_empleado";
             ps=con.prepareStatement(query);
             ResultSet rs =ps.executeQuery();
             return rs;
        } catch (Exception e) {
            return null;
        }
    }
    
     /**
      * is a Boolean method that insert by sql server query data into the table employees 
      * @param nombres
      * @param apellidos
      * @param telefono
      * @param DUI
      * @param correo
      * @param genero
      * @param cargo
      * @param con
      * @param foto
      * @return 
      */
    public boolean RegistrarDentista(String nombres,String apellidos,String telefono,String DUI,String correo, int genero, int cargo,Connection con,byte[] foto){
        try {
             String query = "INSERT INTO TbEmpleados VALUES (?,?,?,?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, nombres);
             ps.setString(2, apellidos);
             ps.setString(3, telefono);
             ps.setString(4, DUI);
             ps.setString(5, correo);
             ps.setInt(6, genero);
             ps.setInt(7, cargo);
             ps.setBytes(8, foto);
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
     * is a Boolean method that insert by sql server query data into the table employees detail
     * @param id_empleado
     * @param id_especialidad
     * @param con
     * @return 
     */
    public boolean RegistrarDetalleDentista(int id_empleado, int id_especialidad,Connection con){
        try {
             String query = "INSERT INTO TbDetalleEmpleados VALUES (?,?)";
             ps=con.prepareStatement(query);
             ps.setInt(1, id_empleado);
             ps.setInt(2, id_especialidad);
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
     * is a Boolean method that update by sql server query the selected data from the employees table
     * @param nombres
     * @param apellidos
     * @param telefono
     * @param DUI
     * @param correo
     * @param genero
     * @param cargo
     * @param con
     * @param foto
     * @param id
     * @return 
     */
     public boolean ActualizarDentista(String nombres,String apellidos,String telefono,String DUI,String correo, int genero, int cargo,Connection con,byte[] foto,int id){
        try {
             String query = "UPDATE TbEmpleados SET nombres_empleado=?, apellidos_empleado=?, telefono_emp=?, DUI_emp=?, correo_emp=?, id_genero=?, id_cargo=?, foto_emp=? WHERE id_empleado=?";
             ps=con.prepareStatement(query);
             ps.setString(1, nombres);
             ps.setString(2, apellidos);
             ps.setString(3, telefono);
             ps.setString(4, DUI);
             ps.setString(5, correo);
             ps.setInt(6, genero);
             ps.setInt(7, cargo);
             ps.setBytes(8, foto);
             ps.setInt(9, id);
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
      * is a Boolean method that update by sql server query the selected data from the employees detail table
      * @param id_empleado
      * @param id_especialidad
      * @param con
      * @return 
      */
     public boolean ActualizarDetalleDentista(int id_empleado, int id_especialidad,Connection con){
        try {
             String query = "UPDATE TbDetalleEmpleados SET id_especialidad=? WHERE id_empleado=?";
             ps=con.prepareStatement(query);
             ps.setInt(1, id_especialidad);
             ps.setInt(2, id_empleado);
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
      * is a Boolean method that delete by sql server query the selected data from the employees table
      * @param id_empleado
      * @param con
      * @return 
      */
     public boolean EliminarDentista(int id_empleado,Connection con){
        try {
             String query = "DELETE TbEmpleados WHERE id_empleado=?";
             ps=con.prepareStatement(query);
             ps.setInt(1, id_empleado);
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
      * is a Boolean method that delete by sql server query the selected data from the employees detail table
      * @param id_empleado
      * @param con
      * @return 
      */
     public boolean EliminarDetalleDentista(int id_empleado,Connection con){
        try {
             String query = "DELETE TbDetalleEmpleados WHERE id_empleado=?";
             ps=con.prepareStatement(query);
             ps.setInt(1, id_empleado);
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
     
     public ResultSet SearchCrntEmp(String nombre, Connection con) {
          try {
            String query = "SELECT * FROM vwEmpleados2 WHERE nombres_empleado like(?) or apellidos_empleado like(?) or DUI_emp like(?) AND cargo='Secretaria/o' or cargo='Practicante'";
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
     
      public ResultSet SearchCrntDent(String nombre, Connection con) {
          try {
            String query = "SELECT * FROM vwEmpleado WHERE nombres_empleado like(?) or apellidos_empleado like(?) or DUI_emp like(?)";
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
    
