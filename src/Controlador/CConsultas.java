/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MConsulta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *is the main class of the "CCitas" controller in which the following methods are used
 * @author Fernando Ortiz
 */
public class CConsultas {
    
     private PreparedStatement ps;
    Connection con = CConexion.getConnectionController();
    MConsulta mdlConsulta = new MConsulta();
    
    private int ID_Consulta;
    private String motivo;
    private int id_expediente;
    private int id_cita; 
    
    /**
     * is a ResulSet method that load the data of the appointment table through the model and the database connection.
     * @return 
     */
    public ResultSet CargasCitasResultSet(){
        return mdlConsulta.CargarComboCitas(con);
    }
    
    /**
     * is a ResulSet method that load the data of the files table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarExpedienteResultSet(){
        return mdlConsulta.CargarComboExpediente(con);
    }

    /**
     * Getter method for the attribute "ID_Consulta".
     * @return 
     */
    public int getID_Consulta() {
        return ID_Consulta;
    }

    /**
     * Setter method for the attribute "ID_Consulta".
     * @param ID_Consulta 
     */
    public void setID_Consulta(int ID_Consulta) {
        this.ID_Consulta = ID_Consulta;
    }

    /**
     * Getter method for the attribute "Motivo".
     * @return 
     */
    public String getMotivo() {
        return motivo;
    }

    /**
     * Setter method for the attribute "Motivo".
     * @param motivo 
     */
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    /**
     * Getter method for the attribute "ID_expediente".
     * @return 
     */
    public int getId_expediente() {
        return id_expediente;
    }

    /**
     * Setter method for the attribute "ID_expediente".
     * @param id_expediente 
     */
    public void setId_expediente(int id_expediente) {
        this.id_expediente = id_expediente;
    }

    /**
     * Getter method for the attribute "ID_cita".
     * @return 
     */
    public int getId_cita() {
        return id_cita;
    }

    /**
     * Setter method for the attribute "ID_cita".
     * @param id_cita 
     */
    public void setId_cita(int id_cita) {
        this.id_cita = id_cita;
    }

    /**
     * CConsultas builder with id
     * @param ID_Consulta
     * @param motivo
     * @param id_expediente
     * @param id_cita 
     */
    public CConsultas(int ID_Consulta, String motivo, int id_expediente, int id_cita) {
        this.ID_Consulta = ID_Consulta;
        this.motivo = motivo;
        this.id_expediente = id_expediente;
        this.id_cita = id_cita;
    }

    /**
     * CConsultas builder without id
     * @param motivo
     * @param id_expediente
     * @param id_cita 
     */
    public CConsultas(String motivo, int id_expediente, int id_cita) {
        this.motivo = motivo;
        this.id_expediente = id_expediente;
        this.id_cita = id_cita;
    }

    /**
     * empty builder
     */
    public CConsultas() {
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of queries table insertions.
     * @return 
     */
    public boolean IngresarConsultasController(){
    return mdlConsulta.RegistrarConsultas(motivo, id_cita, id_expediente, con);
    }
    
    /**
     * is a boolean method that calls the query of the model to update a data row from the queries table through the id and the connection.
     * @return 
     */
    public boolean ActualizarConsultasController(){
    return mdlConsulta.ActualizarConsultas(ID_Consulta, motivo, id_expediente, id_cita, con);
    }
    
    /**
     * is a boolean method that calls the query of the model to remove a data row from the queries table through the id and the connection.
     * @return 
     */
    public boolean EliminarConsultaController(){
    return mdlConsulta.EliminarConsulta(ID_Consulta, con);
    }
    
    /**
     * is a ResulSet method that load the query wich select the entire data from the table queries by model
     * @return 
     */
    public ResultSet CargarTabla(){
    return mdlConsulta.CargaTabla(CConexion.getConnectionController());
    }
}
