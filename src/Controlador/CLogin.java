/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MLogin;
import Vista.FrmLogin;
import java.sql.ResultSet;

/**
 * is the main class of the "CLogin" Controller in which the following methods are used
 * @author Estudiante
 */
public class CLogin {
    private MLogin loginM= new MLogin();
    public static String usuario;
    public static String clave;
    private int intentos;
    
    /**
     * Getter method for the attribute "usuario".
     * @return 
     */
    public  String getUsuario() {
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
     * Getter method for the attribute "clave".
     * @return 
     */
    public String getclave() {
        return clave;
    }

    /**
     * Setter method for the attribute "clave".
     * @param password 
     */
    public void setclave(String password) {
        this.clave = password;
    }

    /**
     * Getter method for the attribute "intentos".
     * @return 
     */
    public int getIntentos() {
        return intentos;
    }

    /**
     * Setter method for the attribute "intentos".
     * @param intentos 
     */
    public void setIntentos(int intentos) {
        this.intentos = intentos;
    }
    

    /**
     * CLogin builder without id
     * @param usuario
     * @param password 
     */
    public CLogin(String usuario, String password) {
        this.usuario = usuario;
        this.clave = password;
    }
    
    /**
     * CLogin empty builder
     */
    public CLogin() {
    }
    
    /**
     * is a ResulSet method that verify the modelLogin by model
     * @return 
     */
    public int validarLoginResultSet(){
        return loginM.ValidarLogin(usuario,clave,CConexion.getConnectionController());
    }
    
    /**
     * It is a boolean method that returns the query from the model wich update the attempts of each user.
     * @return 
     */
    public boolean guardarIntentos(){
        return loginM.guardarIntentos(intentos, usuario, CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the photograph field into a image by model
     * @return 
     */
    public ResultSet CargarImagenResultSet() {
         return loginM.CargarImagenUsuario(usuario,CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the data of the job position table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarCargoResultSet() {
         return loginM.obtenerCargoUsuario(usuario,CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that verify the attempts of each user through the model and the database connection.
     * @return 
     */
    public ResultSet obtenerIntentosResultSet(){
        return loginM.obtenerIntentos(usuario, CConexion.getConnectionController());
    }

}
