/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import Notificaciones.NotificacionError;
import Vista.FrmPrimerUso;
import Vista.FrmPrincipal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * is the main class of the "MPaciente" model in which the following methods are used
 * @author Ariel Leon
 */
public class Mfactura {

    FrmPrimerUso fac = new FrmPrimerUso("Uhlelo");
    private PreparedStatement ps;

    /**
     * is a Boolean method that insert by sql server query data into the table bills 
     * @param id_consulta
     * @param monto_total
     * @param id_estado_factura
     * @param fecha_factura
     * @param con
     * @return 
     */
    public boolean RegistrarFactura(int id_consulta, String monto_total, int id_estado_factura, String fecha_factura, Connection con) {
        try {
            String query = "INSERT INTO TbFacturas VALUES (?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setInt(1, id_consulta);
            ps.setString(2, monto_total);
            ps.setInt(3, id_estado_factura);
            ps.setString(4, fecha_factura);
            if (ps.executeUpdate() == 1) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {

            NotificacionError error = new NotificacionError(fac, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("Error al guardar la factura");
            return false;
        }
    }

    /**
     * is a Boolean method that insert by sql server query data into the table bills detail 
     * @param cantidad
     * @param id_tipo_trabajo
     * @param iva
     * @param total_parcial
     * @param id_factura
     * @param con
     * @return 
     */
    public boolean RegistrarDetalleFactura(String cantidad, int id_tipo_trabajo, double iva, double total_parcial, int id_factura, Connection con) {
        try {
            String query = "INSERT INTO TbDetalleFacturas VALUES (?,?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setString(1, cantidad);
            ps.setInt(2, id_tipo_trabajo);
            ps.setDouble(3, iva);
            ps.setDouble(4, total_parcial);
            ps.setInt(5, id_factura);
            if (ps.executeUpdate() == 1) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {

            NotificacionError error = new NotificacionError(fac, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("Error al guardar el detalle factura");
            return false;
        }
    }

    /**
     * is a ResulSet method that load the data of the table queries by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarConsulta(Connection con) {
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

    /**
     * is a ResulSet method that load the data of the bill status by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarEstado(Connection con) {
        try {
            String query = "SELECT * FROM TbEstadoFacturas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a ResulSet method that load the data of the table bills by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarTabla(Connection con) {
        try {
            String query = "SELECT * FROM TbFacturas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a ResulSet method that load the data of the table type of job by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarTrabajo(Connection con) {
        try {
            String query = "SELECT * FROM TbTipoTrabajos";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a ResulSet method that load the data of the table bills by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarFactura(Connection con) {
        try {
            String query = "SELECT * FROM TbFacturas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a ResulSet method that load the data of the total bill amount row by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet ObetenerMonto(Connection con) {
        try {
            String query = "SELECT monto_total, id_factura FROM TbFacturas WHERE id_factura = ident_current('TbFacturas')";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

    /**
     * is a Boolean method that delete by sql server query the selected data from the bills table
     * @param ID
     * @param con
     * @return 
     */
    public boolean EliminarDetalleFactura(int ID, Connection con) {
        try {
            String query = "DELETE TbDetalleFacturas WHERE id_detalle_factura=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, ID);
            ps.execute();
            return true;
        } catch (SQLException e) {
            NotificacionError error = new NotificacionError(fac, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("Error al eliminar el detalle de la factura");
            return false;
        }
    }

    /**
     * is a ResulSet method that load the data of the table detail bills by a sqlserver query
     * @param con
     * @return 
     */
    public ResultSet CargarTablaDetalle(Connection con) {
        try {
            String query = "SELECT * FROM TbDetalleFacturas";
            ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            return rs;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
            return null;
        }
    }

}
