/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MEmpleado;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 *is the main class of the "CEmpleado" Controller in which the following methods are used
 * @author alexm
 */
public class CEmpleado {
    public int id_emp;
    public String nombres_emp;
    public String apellidos_emp;
    public String telefono_emp;
    public String DUI_emp;
    public String correo_emp;
    public int genero_emp;
    public int cargo_emp;
    public int especialidad;
    public byte [] foto_emp;
    MEmpleado empleado = new MEmpleado();

    /**
     * Getter method for the attribute "ID_emp".
     * @return 
     */
    public int getId_emp() {
        return id_emp;
    }

    /**
     * Setter method for the attribute "Id_emp".
     * @param id_emp 
     */
    public void setId_emp(int id_emp) {
        this.id_emp = id_emp;
    }

    /**
     * Getter method for the attribute "Nombres_emp".
     * @return 
     */
    public String getNombres_emp() {
        return nombres_emp;
    }

    /**
     * Setter method for the attribute "Nombres_emp".
     * @param nombres_emp 
     */
    public void setNombres_emp(String nombres_emp) {
        this.nombres_emp = nombres_emp;
    }

    /**
     * Getter method for the attribute "apellidos_emp".
     * @return 
     */
    public String getApellidos_emp() {
        return apellidos_emp;
    }

    /**
     * Setter method for the attribute "apellidos_emp".
     * @param apellidos_emp 
     */
    public void setApellidos_emp(String apellidos_emp) {
        this.apellidos_emp = apellidos_emp;
    }

    /**
     * Getter method for the attribute "telefono_emp".
     * @return 
     */
    public String getTelefono_emp() {
        return telefono_emp;
    }

    /**
     * Setter method for the attribute "apellidos_emp".
     * @param telefono_emp 
     */
    public void setTelefono_emp(String telefono_emp) {
        this.telefono_emp = telefono_emp;
    }

    /**
     * Getter method for the attribute "DUI_emp".
     * @return 
     */
    public String getDUI_emp() {
        return DUI_emp;
    }

    /**
     * Setter method for the attribute "DUI_emp".
     * @param DUI_emp 
     */
    public void setDUI_emp(String DUI_emp) {
        this.DUI_emp = DUI_emp;
    }

    /**
     * Getter method for the attribute "Correo_emp".
     * @return 
     */
    public String getCorreo_emp() {
        return correo_emp;
    }

    /**
     * Setter method for the attribute "Correo_emp".
     * @param correo_emp 
     */
    public void setCorreo_emp(String correo_emp) {
        this.correo_emp = correo_emp;
    }

    /**
     * * Getter method for the attribute "Genero_emp".
     * @return 
     */
    public int getGenero_emp() {
        return genero_emp;
    }

    /**
     * Setter method for the attribute "Genero_emp".
     * @param genero_emp 
     */
    public void setGenero_emp(int genero_emp) {
        this.genero_emp = genero_emp;
    }

    /**
     * Getter method for the attribute "Cargo_emp".
     * @return 
     */
    public int getCargo_emp() {
        return cargo_emp;
    }

    /**
     * Setter method for the attribute "Cargo_emp".
     * @param cargo_emp 
     */
    public void setCargo_emp(int cargo_emp) {
        this.cargo_emp = cargo_emp;
    }

    /**
     * Getter method for the attribute "Foto_emp".
     * @return 
     */
    public byte[] getFoto_emp() {
        return foto_emp;
    }

    /**
     * Setter method for the attribute "Foto_emp".
     * @param foto_emp 
     */
    public void setFoto_emp(byte[] foto_emp) {
        this.foto_emp = foto_emp;
    }

    /**
     * Getter method for the attribute "Especialidad_emp".
     * @return 
     */
    public int getEspecialidad() {
        return especialidad;
    }

    /**
     * Setter method for the attribute "Especialidad_emp".
     * @param especialidad 
     */
    public void setEspecialidad(int especialidad) {
        this.especialidad = especialidad;
    }
    
    
    /**
     * is a ResulSet method that load the data of the gender table through the model and the database connection.
     * @return 
     */
    public ResultSet cargarGeneroResultSet(){
        return empleado.cargarComboGenero(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the speciality table through the model and the database connection.
     * @return 
     */
     public ResultSet cargarEspeciaResultSet(){
        return empleado.cargarComboEspecialidad(CConexion.getConnectionController());
    }
     
     /**
      * is a ResulSet method that load the data of the job position table through the model and the database connection.
      * @return 
      */
     public ResultSet cargarCargoEmpResultSet(){
         return empleado.cargarComboCargoEmp(CConexion.getConnectionController());
     }
     
     /**
      * is a ResulSet method that load the query wich select the entire data from the table employees by model
      * @return 
      */
     public ResultSet cargarTablaController(){
         return empleado.cargarTabla(CConexion.getConnectionController());
     }
     
     /**
      * is a ResulSet method that load the query wich select the filter data from the table employees by model
      * @return 
      */
     public ResultSet cargarTablaEmpController(){
         return empleado.cargarTablaEmp(CConexion.getConnectionController());
     }
     
     /**
      * is a ResulSet method that load the query wich select the photograph field into a image by model
      * @return 
      */
     public ResultSet obtenerFotoResultSet(){
         return empleado.obtenerFotoEmp(CConexion.getConnectionController(),id_emp);
     }
     
     /**
      * is a ResulSet method that load the query wich select the the last inserted id by model
      * @return 
      */
     public ResultSet obtenerUltimoIDResultSet(){
         return empleado.obtenerUltimoIDIngresado(CConexion.getConnectionController());
     }
    
     /**
      * It is a boolean method that returns the query from the model with parameters previously created by the attributes of employees table insertions.
      * @return 
      */
    public boolean registrarDentistaController(){
        return empleado.RegistrarDentista(nombres_emp, apellidos_emp, telefono_emp, DUI_emp, correo_emp, genero_emp, cargo_emp, CConexion.getConnectionController(),foto_emp);
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of employees detail table insertions.
     * @return 
     */
    public boolean registrarDetalleDentistaController(){
        return empleado.RegistrarDetalleDentista(id_emp, especialidad, CConexion.getConnectionController());
    }
    
    /**
     * is a boolean method that calls the query of the model to update a data row from the employees table through the id and the connection.
     * @return 
     */
    public boolean ActualizarDentistaController(){
        return empleado.ActualizarDentista(nombres_emp, apellidos_emp, telefono_emp, DUI_emp, correo_emp, genero_emp, cargo_emp, CConexion.getConnectionController(),foto_emp,id_emp);
    }
    
    /**
     * is a boolean method that calls the query of the model to update a data row from the employees detail table through the id and the connection.
     * @return 
     */
    public boolean ActualizarDetalleDentistaController(){
        return empleado.ActualizarDetalleDentista(id_emp, especialidad, CConexion.getConnectionController());
    }
    
    /**
     * is a boolean method that calls the query of the model to remove a data row from the employees table through the id and the connection.
     * @return 
     */
    public boolean EliminarDentistaController(){
        return empleado.EliminarDentista(id_emp, CConexion.getConnectionController());
    }
    
    /**
     * is a boolean method that calls the query of the model to remove a data row from the employees detail table through the id and the connection.
     * @return 
     */
    public boolean EliminarDetalleDentistaController(){
        return empleado.EliminarDetalleDentista(id_emp, CConexion.getConnectionController());
    }
    
    Connection con = CConexion.getConnectionController();
        
        public ResultSet SearchCrntDent(String letra){
        return empleado.SearchCrntDent(letra,con);
    }
    
    public ResultSet SearchCrntEmp(String letra){
        return empleado.SearchCrntEmp(letra,con);
    }
}
