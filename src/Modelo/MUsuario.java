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
 * is the main class of the "MUsuario" model in which the following methods are used
 * @author alexm
 */
public class MUsuario {
    
    PreparedStatement ps;
    
    /**
     * is a ResulSet method that load the data of the table user stares by a sqlserver query
     * @param con
     * @return 
     */
     public ResultSet CargaComboEstadoUsuario(Connection con) {
        try {
            String query = "SELECT * FROM TbEstadoUsuarios";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }  
     
     /**
      * is a ResulSet method that verify if exist any user in database
      * @param con
      * @return 
      */
      public ResultSet ComprobarUsuario(Connection con) {
        try {
            String query = "SELECT * FROM TbUsuarios";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            return null;
        }
    }  
     
      /**
       * is a ResulSet method that load the data of the table company by a sqlserver query
       * @param con
       * @return 
       */
      public ResultSet CargaComboEmpresa(Connection con) {
        try {
            String query = "SELECT * FROM TbEmpresas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    } 
     
      /**
       * is a Boolean method that insert by sql server query data into the table users 
       * @param usuario
       * @param clave
       * @param estadoUsuario
       * @param Empresa
       * @param Empleado
       * @param imagenUsuario
       * @param intentos
       * @param con
       * @return 
       */
     public boolean registrarUsuarioModel(String usuario,String clave,int estadoUsuario,int Empresa , int Empleado,byte[] imagenUsuario,int intentos,Connection con){
         try {
             String query = "INSERT INTO TbUsuarios VALUES (?,?,?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ps.setString(2, clave);
             ps.setInt(3, estadoUsuario);
             ps.setInt(4, Empresa);
             ps.setInt(5, Empleado);
             ps.setBytes(6, imagenUsuario);
             ps.setInt(7, intentos);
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
      * is a ResulSet method that load the data of the table employees by a sqlserver query
      * @param con
      * @return 
      */
     public ResultSet CargaComboEmpleado(Connection con) {
        try {
            String query = "SELECT * FROM TbEmpleados";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
    
     /**
      * is a ResultSet method that load by sql server query the entire data from table of users.
      * @param con
      * @return 
      */
    public ResultSet cargarTabla(Connection con) {
        try {            
            String query = "SELECT * FROM TbUsuarios";
            ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
            return null;
        }
    }
    
    /**
     * s a ResultSet method that load by sql server query the entire data from table view of users.
     * @param con
     * @return 
     */
    public ResultSet cargarTablaVista(Connection con) {
        try {            
            String query = "SELECT * FROM VwUsuario";
            ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
            return null;
        }
    }
    
    /**
     * Is a ResultSet method that load by sql server query the photograph of the user
     * @param id_usuario
     * @param con
     * @return 
     */
    public ResultSet CargarImagenUsuario(int id_usuario,Connection con) {
        try {
            String query = "SELECT imagen_usuario from TbUsuarios where id_usuario=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_usuario);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }
     
    public boolean registrarUsuarioModel2(String usuario,String clave,int estadoUsuario,int Empresa , int Empleado,byte[] imagenUsuario,int intentos,Connection con){
         try {
             String query = "INSERT INTO TbUsuarios VALUES (?,?,?,?,?,?,?)";
             ps=con.prepareStatement(query);
             ps.setString(1, usuario);
             ps.setString(2, clave);
             ps.setInt(3, estadoUsuario);
             ps.setInt(4, Empresa);
             ps.setInt(5, Empleado);
             ps.setBytes(6, imagenUsuario);
             ps.setInt(7, intentos);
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
     * is a Boolean method that update by sql server query the selected data from the users table
     * @param id_usuario
     * @param usuario
     * @param clave
     * @param estadoUsuario
     * @param empresa
     * @param empleado
     * @param imagenUsuario
     * @param intentos
     * @param con
     * @return 
     */
    public boolean ActualizarUsuarioModel(int id_usuario, String usuario, String clave, int estadoUsuario,int empresa,int empleado, byte[] imagenUsuario, int intentos, Connection con){
        try {
            String query = "UPDATE TbUsuarios SET usuario = ?, clave = ?, id_estado_u = ?, id_empresa = ?, id_empleado= ?, imagen_usuario = ?, intentos = ? WHERE id_usuario = ?";
            ps = con.prepareStatement(query);
            ps.setString(1, usuario);
            ps.setString(2, clave);
            ps.setInt(3, estadoUsuario);
            ps.setInt(4, empresa);
            ps.setInt(5, empleado);
            ps.setBytes(6, imagenUsuario);
            ps.setInt(7, intentos);
            ps.setInt(8, id_usuario);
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
     * is a Boolean method that delete by sql server query the selected data from the users table
     * @param id_usuario
     * @param con
     * @return 
     */
    public boolean EliminarUsuarioModel(int id_usuario, Connection con){
        try {
            String query = "DELETE TbUsuarios WHERE id_usuario = ?";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_usuario);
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
    
    public ResultSet SearchCrnt(String nombre, Connection con) {
          try {
            String query = "SELECT * FROM TbUsuarios WHERE usuario like(?)";
            ps = con.prepareStatement(query);
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            return  null;
        }
    }
    
}
