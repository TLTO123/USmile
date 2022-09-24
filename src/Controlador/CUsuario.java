/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MUsuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *is the main class of the "CUsuario" controller in which the following methods are used
 * @author alexm
 */
public class CUsuario {
    private PreparedStatement ps;
    private MUsuario musuario= new MUsuario();
    private Connection con = CConexion.getConnectionController();
    
    private int Id_usuario;
    private String usuario;
    private String clave;
    private int intentos;
    private int estadoUsuario;
    private int empresa;
    private int empleado;
    private byte[] imagenUsuario;

    /**
     * Getter method for the variable "ID_usuario".
     * @return 
     */
    public int getId_usuario() {
        return Id_usuario;
    }
    /**
     * Setter method for the attribute "ID_usuario".
     * @param Id_usuario 
     */
    public void setId_usuario(int Id_usuario) {
        this.Id_usuario = Id_usuario;
    }

    /**
     * Getter method for the attribute "usuario".
     * @return 
     */
    public String getUsuario() {
        return usuario;
    }
    
    /**
     * Setter method for the attribute "usuario".
     * @param usuario 
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * Getter method for the attribute "Clave".
     * @return 
     */
    public String getClave() {
        return clave;
    }

    /**
     * Setter method for the attribute "Clave".
     * @param clave 
     */
    public void setClave(String clave) {
        this.clave = clave;
    }

    /**
     * Getter method for the attribute "Intentos".
     * @return 
     */
    public int getIntentos() {
        return intentos;
    }

    /**
     * Setter method for the attribute "Intetos".
     * @param intentos 
     */
    public void setIntentos(int intentos) {
        this.intentos = intentos;
    }

    /**
     * Getter method for the attribute "estadosUsuario".
     * @return 
     */
    public int getEstadoUsuario() {
        return estadoUsuario;
    }

    /**
     * Setter method for the attribute "estadosUsuario".
     * @param estadoUsuario 
     */
    public void setEstadoUsuario(int estadoUsuario) {
        this.estadoUsuario = estadoUsuario;
    }

    /**
     * Getter method for the attribute "Empresa".
     * @return 
     */
    public int getEmpresa() {
        return empresa;
    }

    /**
     * Setter method for the attribute "Empresa".
     * @param empresa 
     */
    public void setEmpresa(int empresa) {
        this.empresa = empresa;
    }

    /**
     * Getter method for the attribute "Empleado".
     * @return 
     */
    public int getEmpleado() {
        return empleado;
    }

    /**
     * Setter method for the attribute "Empleado".
     * @param empleado 
     */
    public void setEmpleado(int empleado) {
        this.empleado = empleado;
    }

    /**
     * Getter method for the attribute "ImagenUsuario".
     * @return 
     */
    public byte[] getImagenUsuario() {
        return imagenUsuario;
    }

    /**
     * Setter method for the attribute "ImagenUsuario".
     * @param imagenUsuario 
     */
    public void setImagenUsuario(byte[] imagenUsuario) {
        this.imagenUsuario = imagenUsuario;
    }

    /**
     * empty builder 
     */
    public CUsuario() {
    }

    /**
     * CUsuario builder without id
     * @param usuario
     * @param clave
     * @param estadoUsuario
     * @param empresa
     * @param empleado
     * @param imagenUsuario
     * @param intentos 
     */
    public CUsuario(String usuario, String clave, int estadoUsuario, int empresa, int empleado, byte[] imagenUsuario,int intentos) {
        this.usuario = usuario;
        this.clave = clave;
        this.intentos = intentos;
        this.estadoUsuario = estadoUsuario;
        this.empresa = empresa;
        this.empleado = empleado;
        this.imagenUsuario = imagenUsuario;
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of users table insertions.
     * @return 
     */
    public boolean registrarUsuarioControlller(){
        return musuario.registrarUsuarioModel(usuario, clave,  estadoUsuario, empresa, empleado, imagenUsuario,intentos, CConexion.getConnectionController());
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of users table insertions.
     * @return 
     */
     public boolean registrarUsuarioControlller2(){
        return musuario.registrarUsuarioModel2(usuario, clave,  estadoUsuario, empresa, empleado, imagenUsuario,intentos, CConexion.getConnectionController());
    }
    
     /**
      * is a boolean method that calls the query of the model to update a data row from the users table through the id and the connection.
      * @return 
      */
    public boolean ActualizarUsuarioController(){
        return musuario.ActualizarUsuarioModel(Id_usuario, usuario, clave, estadoUsuario,empresa,empleado, imagenUsuario, intentos, CConexion.getConnectionController());
    }
    
    /**
     *  is a boolean method that calls the query of the model to remove a data row from the users table through the id and the connection.
     * @return 
     */
    public boolean EliminarUsuarioController(){
        return musuario.EliminarUsuarioModel(Id_usuario, CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the users state table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarEstadoUsuarioResultSet() {
         return musuario.CargaComboEstadoUsuario(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the company table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarEmpresaResultSet() {
         return musuario.CargaComboEmpresa(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the employees table through the model and the database connection.
     * @return 
     */
     public ResultSet CargarEmpleadoResultSet(){
        return musuario.CargaComboEmpleado(CConexion.getConnectionController());
    }
    
     /**
      * is a ResulSet method that load the query wich select the photograph field into a image by model
      * @return 
      */
    public ResultSet CargarImagenResultSet() {
         return musuario.CargarImagenUsuario(Id_usuario,CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the entire data from the table users by model
     * @return 
     */
    public ResultSet Cargartabla() {
        return musuario.cargarTabla(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the entire data from the table view users by model
     * @return 
     */
    public ResultSet CargartablaVista() {
        return musuario.cargarTablaVista(CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich verify data from the table queries by model
     * @return 
     */
    public ResultSet ComprobarUsuarioResultSet() {
         return musuario.ComprobarUsuario(CConexion.getConnectionController());
    }
    
    public ResultSet SearchCrnt(String letra){
        return musuario.SearchCrnt(letra, con);
    }
         
}
