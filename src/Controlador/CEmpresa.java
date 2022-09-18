/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MEmpresa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author alexm
 */
public class CEmpresa{
    private PreparedStatement ps;
    private MEmpresa mempresa= new MEmpresa();
    private Connection con = CConexion.getConnectionController();
    
    private int Id_empresa;
    private String nombreEmpresa;
    private String NIT;
    private String representante;
    private String NRC;
    private String direccion;
    private byte[] logo;
    private int tipoEmpresa;


    /**
     * Getter method for the attribute "NombreEmpresa".
     * @return 
     */
    
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    /**
     * Setter method for the attribute "NombreEmpresa".
     * @param nombreEmpresa 
     */
    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    /**
     *  Getter method for the attribute "NIT".
     * @return 
     */
    public String getNIT() {
        return NIT;
    }

    /**
     *  Setter method for the attribute "NIT".
     * @param NIT 
     */
    public void setNIT(String NIT) {
        this.NIT = NIT;
    }

    /**
     *  Getter method for the attribute "Representante".
     * @return 
     */
    public String getRepresentante() {
        return representante;
    }

    /**
     * Setter method for the attribute "Representante".
     * @param representante 
     */
    public void setRepresentante(String representante) {
        this.representante = representante;
    }

    /**
     * Getter method for the attribute "NCR".
     * @return 
     */
    public String getNRC() {
        return NRC;
    }

    /**
     * Setter method for the attribute "NCR".
     * @param NRC 
     */
    public void setNRC(String NRC) {
        this.NRC = NRC;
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
     * Getter method for the attribute "Logo".
     * @return 
     */
    public byte[] getLogo() {
        return logo;
    }

    /**
     * Setter method for the attribute "Logo".
     * @param logo 
     */
    public void setLogo(byte[] logo) {
        this.logo = logo;
    }

    /**
     * Getter method for the attribute "tipoEmpresa".
     * @return 
     */
    public int getTipoEmpresa() {
        return tipoEmpresa;
    }

    /**
     * Setter method for the attribute "tipoEmpresa".
     * @param tipoEmpresa 
     */
    public void setTipoEmpresa(int tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
    }

    /**
     * Getter method for the attribute "Id_empresa".
     * @return 
     */
    public int getId_empresa() {
        return Id_empresa;
    }

    /**
     * Setter method for the attribute "Id_empresa".
     * @param Id_empresa 
     */
    public void setId_empresa(int Id_empresa) {
        this.Id_empresa = Id_empresa;
    }
    
    
    /**
     * empty builder
     */
    public CEmpresa() {
    }

    /**
     * CEmpresa builder without id
     * @param nombreEmpresa
     * @param NIT
     * @param representante
     * @param NRC
     * @param direccion
     * @param logo
     * @param tipoEmpresa 
     */
    public CEmpresa(String nombreEmpresa, String NIT, String representante, String NRC, String direccion, byte[] logo, int tipoEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.NIT = NIT;
        this.representante = representante;
        this.NRC=NRC;
        this.representante=representante;
        this.direccion = direccion;
        this.logo=logo;
        this.tipoEmpresa = tipoEmpresa;
    }
    
    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of company table insertions.
     * @return 
     */
    public boolean registrarEmpresaControlller(){
        return mempresa.registrarEmpresaModel(nombreEmpresa, NIT, representante, NRC, direccion, logo, tipoEmpresa, CConexion.getConnectionController());
    }
     
    /**
     * is a ResulSet method that load the query wich verify data from the table company by model
     * @return 
     */
      public ResultSet comprobarEmpresaController(){
        return mempresa.comprobarExistenciaEmpresa(CConexion.getConnectionController());
    }
     
      /**
       * is a ResulSet method that load the data of the type of company table through the model and the database connection.
       * @return 
       */
     public ResultSet CargarTipoEmpresaResultSet() {
         return mempresa.CargaComboTipoEmpresa(CConexion.getConnectionController());
    }
     
     /**
      * is a boolean method that calls the query of the model to update a data row from the company table through the id and the connection.
      * @return 
      */
     public boolean ActualizarEmpresaController(){
        return mempresa.ActualizarEmpresaModel(Id_empresa, nombreEmpresa, NIT, representante,NRC,direccion, logo, tipoEmpresa, CConexion.getConnectionController());
    }
    
     /**
      * is a boolean method that calls the query of the model to remove a data row from the company table through the id and the connection.
      * @return 
      */
    public boolean EliminarEmpresaController(){
        return mempresa.EliminarEmpresaModel(Id_empresa, CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the photograph field into a image by model
     * @return 
     */
    public ResultSet CargarImagenResultSet() {
         return mempresa.CargarImagenEmpresa(Id_empresa,CConexion.getConnectionController());
    }
    
    /**
     * is a ResulSet method that load the query wich select the entire data from the table company by model
     * @return 
     */
    public ResultSet Cargartabla() {
        return mempresa.cargarTabla(CConexion.getConnectionController());
    }
     
}
