/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.Mfactura;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 * is the main class of the "CFacturas" Controller in which the following methods are used
 * @author Ariel Leon
 */
public class Cfactura {

    Mfactura mdlfac = new Mfactura();
    Connection con = CConexion.getConnectionController();

    /**
     * bills attribute
     */
    //Atributos de factura
    public int id_factura;
    public int id_consulta;
    public String monto_total;
    public int id_estado_factura;
    public String fecha_factura;

    /**
     * bills detail attributes
     */
    //Atributos de detalle factura
    public int id_detalle_factura;
    public String cantidad;
    public int id_tipo_trabajo;
    public double IVA;
    public double total_parcial;
    public int id_factura2;

    /**
     * Getter and Setter to bills Attributes
     * @return 
     */
    //getter y setter factura         
    public int getId_factura() {
        return id_factura;
    }

    public void setId_factura(int id_factura) {
        this.id_factura = id_factura;
    }

    public int getId_consulta() {
        return id_consulta;
    }

    public void setId_consulta(int id_consulta) {
        this.id_consulta = id_consulta;
    }

    public String getMonto_total() {
        return monto_total;
    }

    public void setMonto_total(String monto_total) {
        this.monto_total = monto_total;
    }

    public int getId_estado_factura() {
        return id_estado_factura;
    }

    public void setId_estado_factura(int id_estado_factura) {
        this.id_estado_factura = id_estado_factura;
    }

    public String getFecha_factura() {
        return fecha_factura;
    }

    public void setFecha_factura(String fecha_factura) {
        this.fecha_factura = fecha_factura;
    }

    /**
     * Getter and Setter for bills detail
     * @return 
     */
    //getter y setter Detalle Factura
    public int getId_detalle_factura() {
        return id_detalle_factura;
    }

    public void setId_detalle_factura(int id_detalle_factura) {
        this.id_detalle_factura = id_detalle_factura;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public int getId_tipo_trabajo() {
        return id_tipo_trabajo;
    }

    public void setId_tipo_trabajo(int id_tipo_trabajo) {
        this.id_tipo_trabajo = id_tipo_trabajo;
    }

    public double isIVA() {
        return IVA;
    }

    public void setIVA(double IVA) {
        this.IVA = IVA;
    }

    public double isTotal_parcial() {
        return total_parcial;
    }

    public void setTotal_parcial(double total_parcial) {
        this.total_parcial = total_parcial;
    }

    public int getId_factura2() {
        return id_factura2;
    }

    public void setId_factura2(int id_factura2) {
        this.id_factura2 = id_factura2;
    }

    public boolean FechaController() {
        return mdlfac.RegistrarFactura(id_consulta, monto_total, id_estado_factura, fecha_factura, con);
    }

    public boolean DetalleFacturaControler() {
        return mdlfac.RegistrarDetalleFactura(cantidad, id_tipo_trabajo, IVA, total_parcial, id_factura2, con);
    }

    public ResultSet CargarConsultaResultSet() {
        return mdlfac.CargarConsulta(con);
    }

    public ResultSet CargarEstadoResultSet() {
        return mdlfac.CargarEstado(con);
    }

    public ResultSet CargarTrabajoResultSet() {
        return mdlfac.CargarTrabajo(con);
    }

    public ResultSet CargarFacturaResultSet() {
        return mdlfac.CargarFactura(con);
    }

    public ResultSet ObtenerMontoResultSet() {
        return mdlfac.ObetenerMonto(con);
    }

    public ResultSet CargarTabla() {
        return mdlfac.CargarTabla(con);
    }

    public ResultSet CargarTablaDetalle() {
        return mdlfac.CargarTablaDetalle(con);
    }

    public boolean EliminarDetalleFactura() {
        return mdlfac.EliminarDetalleFactura(id_detalle_factura, con);
    }
}
