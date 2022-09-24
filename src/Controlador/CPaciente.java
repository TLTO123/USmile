/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MPaciente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * is the main class of the "CPacientes" Controller in which the following methods are used
 * @author Fernando Ortiz
 */
public class CPaciente {
    private PreparedStatement ps;
    Connection con = CConexion.getConnectionController();
    private MPaciente mdlpac = new MPaciente();
   
    private int ID_pac;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String nacimiento;
    private String direccion;
    private byte[] foto;
    private String dui;
    private int id_genero;
    private int id_estado_civil;
    
    /**
     * is a ResulSet method that load the data of the gender table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarGenerosResultSet(){
    return  mdlpac.CargarComboGeneros(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the civil status table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarEstadoCivilResultSet(){
    return mdlpac.CargaComboEstadoCiviles(con);
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of patients table insertions.
     * @return 
     */
    public boolean RegistrarPacienteController(){
    return  mdlpac.registrarPacientesModel(nombre, apellido, telefono, correo, nacimiento, direccion, foto, dui, id_genero, id_estado_civil, con);
    }

    /**
     * is a boolean method that calls the query of the model to update a data row from the patients table through the id and the connection.
     * @return 
     */
    public boolean ActualizarPacienteController(){
    return mdlpac.ActualizarPacientesModel(ID_pac, nombre, apellido, telefono, correo, nacimiento, direccion, foto, dui, id_genero, id_estado_civil, con);
    }
    
    /**
     * is a boolean method that calls the query of the model to remove a data row from the patients table through the id and the connection.
     * @return 
     */
    public boolean EliminarPacienteController(){
    return mdlpac.EliminarPaciente(ID_pac, con);
    }
    
    /**
     * is a boolean method that calls the query of the model to remove a data row from the patients responsible table through the id and the connection.
     * @return 
     */
    public boolean eliminarDetalleResponsable(){
        return mdlpac.EliminarDetalleResponsable(ID_pac, con);
    }
    
    /**
     * is a ResulSet method that verify the patients through the model and the database connection.
     * @return 
     */
    public ResultSet ObtenerPacienteController(){
    return mdlpac.ObtenerPaciente(con, ID_pac);
    }
    
    /**
     * is a ResulSet method that load the query wich select the the last inserted id by model
     * @return 
     */
    public ResultSet obtenerUltimoIDController(){
        return mdlpac.obtenerUltimoIDIngresado(con);
    }
    
    /**
     * is a ResulSet method that load the query wich select the responsible to eliminate by model
     * @return 
     */
    public ResultSet obtenerResponsableEliminar(){
        return mdlpac.ObtenerResponsableEliminar(con, ID_pac);
    }
    
    
    public Connection getCon() {
        return con;
    }


    public void setCon(Connection con) {
        this.con = con;
    }


    public MPaciente getMdlpac() {
        return mdlpac;
    }

    public void setMdlpac(MPaciente mdlpac) {
        this.mdlpac = mdlpac;
    }

    /**
     * Getter method for the attribute "idpac".
     * @return 
     */
    public int getID_pac() {
        return ID_pac;
    }

    /**
     * Setter method for the attribute "idpac".
     * @param ID_pac 
     */
    public void setID_pac(int ID_pac) {
        this.ID_pac = ID_pac;
    }

    /**
     * Getter method for the attribute "nombre".
     * @return 
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter method for the attribute "nombre".
     * @param nombre 
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Getter method for the attribute "apellido".
     * @return 
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Setter method for the attribute "apellido".
     * @param apellido 
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Getter method for the attribute "telefono".
     * @return 
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Setter method for the attribute "telefono".

     * @param telefono 
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    /**
     * Getter method for the attribute "correo".
     * @return 
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Setter method for the attribute "correo".
     * @param correo 
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Getter method for the attribute "nacimiento".
     * @return 
     */
    public String getNacimiento() {
        return nacimiento;
    }

    /**
     * Setter method for the attribute "nacimiento".
     * @param nacimiento 
     */
    public void setNacimiento(String nacimiento) {
        this.nacimiento = nacimiento;
    }

    /**
     * Getter method for the attribute "Direccion".
     * @return 
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Setter method for the attribute "Direccion".
     * @param direccion 
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Getter method for the attribute "foto".
     * @return 
     */
    public byte[] getFoto() {
        return foto;
    }

    /**
     * Setter method for the attribute "foto".
     * @param foto 
     */
    public void setFoto(byte[] foto) {
        this.foto = foto;
    }

    /**
     * Getter method for the attribute "DUI".
     * @return 
     */
    public String getDui() {
        return dui;
    }

    /**
     * Setter method for the attribute "DUI".
     * @param dui 
     */
    public void setDui(String dui) {
        this.dui = dui;
    }

    /**
     * Getter method for the attribute "id_genero".
     * @return 
     */
    public int getId_genero() {
        return id_genero;
    }

    /**
     * Setter method for the attribute "id_genero".
     * @param id_genero 
     */
    public void setId_genero(int id_genero) {
        this.id_genero = id_genero;
    }

    /**
     * Getter method for the attribute "id_estado_civil".
     * @return 
     */
    public int getId_estado_civil() {
        return id_estado_civil;
    }

    /**
     * Setter method for the attribute "id_estado_civil".
     * @param id_estado_civil 
     */
    public void setId_estado_civil(int id_estado_civil) {
        this.id_estado_civil = id_estado_civil;
    }

    /**
     * CPaciente builder without id
     * @param nombre
     * @param apellido
     * @param telefono
     * @param correo
     * @param nacimiento
     * @param direccion
     * @param foto
     * @param dui
     * @param id_genero
     * @param id_estado_civil 
     */
    public CPaciente(String nombre, String apellido, String telefono, String correo, String nacimiento, String direccion, byte[] foto, String dui, int id_genero, int id_estado_civil) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.nacimiento = nacimiento;
        this.direccion = direccion;
        this.foto = foto;
        this.dui = dui;
        this.id_genero = id_genero;
        this.id_estado_civil = id_estado_civil;
    }

    /**
     * CPaciente builder with id
     * @param ID_pac
     * @param nombre
     * @param apellido
     * @param telefono
     * @param correo
     * @param nacimiento
     * @param direccion
     * @param foto
     * @param dui
     * @param id_genero
     * @param id_estado_civil 
     */
    public CPaciente(int ID_pac, String nombre, String apellido, String telefono, String correo, String nacimiento, String direccion, byte[] foto, String dui, int id_genero, int id_estado_civil) {
        this.ID_pac = ID_pac;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.nacimiento = nacimiento;
        this.direccion = direccion;
        this.foto = foto;
        this.dui = dui;
        this.id_genero = id_genero;
        this.id_estado_civil = id_estado_civil;
    }

    /**
     * empty builder
     */
    public CPaciente() {
    }
    
    /**
     * is a ResulSet method that load the query wich select the filter data from the table patients by model
     * @return 
     */
    public ResultSet Cargartabla() {
        return mdlpac.CargaTabla(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the filter data from the table patients responsible by model
     * @return 
     */
    public ResultSet Cargartabla2() {
        return mdlpac.CargaTabla2(CConexion.getConnectionController());
    }
    
    public ResultSet SearchCrnt(String letra){
        return mdlpac.SearchCrnt(letra, con);
    }
}
