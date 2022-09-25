/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.MOdontograma;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 *
 * @author alexm
 */
public class COdontograma {
    MOdontograma m = new MOdontograma();
     Connection con =CConexion.getConnectionController();
     
     int idConsulta;
     String diagnostico;
     int idPieza;
     int posicion;
     int idDetalle;

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getdiagnostico() {
        return diagnostico;
    }

    public void setdiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public int getIdPieza() {
        return idPieza;
    }

    public void setIdPieza(int idPieza) {
        this.idPieza = idPieza;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }
     
     
    
    public ResultSet cargarTablaController(){
        return m.CargarTablaOdontograma(con);
    }
    
    public ResultSet cargarTablaConsultaController(){
        return m.CargarTablaConsulta(con);
    }
    
    public ResultSet searchConsultaController(String nombres){
        return m.SearchConsulta(nombres,con);
    }
    
    public ResultSet searchOdontogramaController(String nombres){
        return m.SearchOdontograma(nombres,con);
    }
    
     public ResultSet obtenerNumeroPiezaController(int numero){
        return m.obtenerNumeroPieza(numero,con);
    }
     
     public boolean registrarOdontogramaController(){
         return m.registrarOdontograma(idConsulta, diagnostico, idPieza, posicion, con);
     }
     
     public boolean ActualizarOdontogramaController(){
         return m.ActualizarOdontograma(idConsulta, diagnostico, idPieza, posicion, con,idDetalle);
     }
     
     public boolean EliminarOdontogramaController(){
         return m.EliminarOdontograma(idDetalle,con);
     }
    
}
