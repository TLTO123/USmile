
package Controlador;

import Modelo.MExpediente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


/**
 * is the main class of the "CExpediente" controller in which the following methods are used
 * @author Fernando Ortiz
 */
public class CExpediente {
    private PreparedStatement ps;
    Connection con = CConexion.getConnectionController();
    private MExpediente mdlexp = new MExpediente();
    
    private int ID;
    private int id_tipo_p;
    private String antecedentes;
    private String fecha;
    private int IDpaciente;
    private int IDresponsable;

    /**
     * Getter method for the attribute "ID".
     * @return 
     */
    public int getID() {
        return ID;
    }

    /**
     * Setter method for the attribute "ID".
     * @param ID 
     */
    public void setID(int ID) {
        this.ID = ID;
    }

    /**
     * Getter method for the attribute "ID_Tipo_P".
     * @return 
     */
    public int getId_tipo_p() {
        return id_tipo_p;
    }

    /**
     * Setter method for the attribute "ID_Tipo_P".
     * @param id_tipo_p 
     */
    public void setId_tipo_p(int id_tipo_p) {
        this.id_tipo_p = id_tipo_p;
    }

    /**
     * Getter method for the attribute "antecedentes".
     * @return 
     */
    public String getAntecedentes() {
        return antecedentes;
    }

    /**
     * Setter method for the attribute "antecedentes".
     * @param antecedentes 
     */
    public void setAntecedentes(String antecedentes) {
        this.antecedentes = antecedentes;
    }

    /**
     * Getter method for the attribute "Fecha".
     * @return 
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Setter method for the attribute "Fecha".
     * @param fecha 
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Getter method for the attribute "IDpaciente".
     * @return 
     */
    public int getIDpaciente() {
        return IDpaciente;
    }

    /**
     * Setter method for the attribute "IDpaciente".
     * @param IDpaciente 
     */
    public void setIDpaciente(int IDpaciente) {
        this.IDpaciente = IDpaciente;
    }

    /**
     * Getter method for the attribute "IDresponsable".
     * @return 
     */
    public int getIDresponsable() {
        return IDresponsable;
    }

    /**
     * Setter method for the attribute "IDresponsable".
     * @param IDresponsable 
     */
    public void setIDresponsable(int IDresponsable) {
        this.IDresponsable = IDresponsable;
    }
    
    /**
     * is a ResulSet method that load the data of the pathology table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarPatologiasResultSet(){
    return  mdlexp.CargarComboPatologias(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the gender table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarGenerosResultSet(){
    return  mdlexp.CargarComboGeneros(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the responsible table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarResponsablesResultSet(){
    return  mdlexp.CargarResponsable(CConexion.getConnectionController(), IDpaciente);
    }
    
    /**
     * is a ResulSet method that load the data of the relatives table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarParentescoResultSet(){
    return  mdlexp.CargarParentesco(CConexion.getConnectionController(), IDresponsable);
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of files table insertions.
     * @return 
     */
    public boolean RegistrarExpedienteController(){
    return  mdlexp.registrarExpedienteModel(fecha, IDpaciente, antecedentes, id_tipo_p, con);
    }
}
