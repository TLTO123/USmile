/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MCitas;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 *
 * @author kb736
 */

/**
 * is the main class of the "CCitas" controller in which the following methods are used
 * @author Fernando Ortiz
 */
public class CCitas {
    private MCitas mcita= new MCitas();
    private Connection con = CConexion.getConnectionController();
    
    private String fecha;
    private String hora;
    private int id_usuario;
    private int id_pac;
    private int id_estadoCita;
    private int id_cita;

    /**
     * Getter method for the variable "fecha".
     * @return 
     */
    public String getFecha() {
        return fecha;
    }
    
    /**
     * Setter method for the variable "fecha".
     * @param fecha 
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
    /**
     * Getter method for the variable "hora".
     * @return 
     */
    public String getHora() {
        return hora;
    }
    
    /**
     * Setter method for the variable "hora".
     * @param hora 
     */
    public void setHora(String hora) {
        this.hora = hora;
    }

    /**
     * Getter method for the variable "id_usuario".
     * @return 
     */
    public int getId_usuario() {
        return id_usuario;
    }

    /**
     * Setter method for the variable "id_usuario".
     * @param id_usuario 
     */
    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    /**
     * Getter method for the variable "id_pac".
     * @return 
     */
    public int getId_pac() {
        return id_pac;
    }

    /**
     * Setter method for the variable "id_pac".
     * @param id_pac 
     */
    public void setId_pac(int id_pac) {
        this.id_pac = id_pac;
    }

    /**
     * Getter method for the variable "Id_estadoCita".
     * @return 
     */
    public int getId_estadoCita() {
        return id_estadoCita;
    }

    /**
     * Setter method for the variable "Id_estadoCita".
     * @param id_estadoCita 
     */
    public void setId_estadoCita(int id_estadoCita) {
        this.id_estadoCita = id_estadoCita;
    }

    /**
     * Getter method for the variable "Id_cita".
     * @return 
     */
    public int getId_cita() {
        return id_cita;
    }

    /**
     * Setter method for the variable "Id_cita".
     * @param id_cita 
     */
    public void setId_cita(int id_cita) {
        this.id_cita = id_cita;
    }
    
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of appointments insertion.
     * @return 
     */
    public boolean registrarCitasControlller(){
        return mcita.registrarCitasModel(fecha, hora, id_usuario, id_pac, id_estadoCita, con);
    }
    
    /**
     * is a boolean method that calls the query of the model to remove a data from the appointments through the id and the connection.
     * @return 
     */
    public boolean EliminarCitasController(){
    return mcita.EliminarCita(id_cita, con);
    }
    
    /**
     * is a ResulSet method that load the data of the appointment status through the model and the database connection.
     * @return 
     */
    public ResultSet CargarEstadoCitasResultSet() {
         return mcita.CargarComboEstadoCitas(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the entire data from the table appointments by the model with a parameter of connection.
     * @return 
     */
    public ResultSet Cargartabla() {
        return mcita.cargarTabla(con);
    }
    
    /**
     * is a ResultSet method that load the query wich select the last ID from the table appointments by the model with a parameter of connection.
     * @return 
     */
    public ResultSet ObtenerUltimoIDController(){
        return mcita.obtenerUltimoID(con);
    }
    
    /**
     * is a ResultSet method that load the query wich select the ID from the table appointments by the model with a parameter of connection.
     * @return 
     */
    public ResultSet ObtenerCitaIDController(){
        return mcita.obtenerCita(id_cita, con);
    }
    
    public ResultSet obtenerNCitasHoyController(){
        return mcita.obtenerNCitasHoy(con);
    }
    
    public ResultSet obtenerNCitasAyerController(){
        return mcita.obtenerNCitasAyer(con);
    }
    
    public ResultSet obtenerNCitasAnteayerController(){
        return mcita.obtenerNCitasAnteayer(con);
    }
    
}
