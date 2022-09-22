/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MResponsables;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * is the main class of the "CResponsables" Controller in which the following
 * methods are used
 *
 * @author Fernando Ortiz
 */
public class CResponsables {

    private PreparedStatement ps;
    Connection con = CConexion.getConnectionController();
    private MResponsables mdlResponsables = new MResponsables();

    private int id_pac;
    private int id_res;
    private String nombre_res;
    private String apellido_res;
    private String Dui_res;
    private String parentesco;
    private int genero_res;

    public Connection getCon() {
        return con;
    }

    public void setCon(Connection con) {
        this.con = con;
    }

    /**
     * Getter method for the attribute "nombre_res".
     *
     * @return
     */
    public String getNombre_res() {
        return nombre_res;
    }

    /**
     * Setter method for the attribute "nombre_res".
     *
     * @param nombre_res
     */
    public void setNombre_res(String nombre_res) {
        this.nombre_res = nombre_res;
    }

    /**
     * Getter method for the attribute "apellido_res".
     *
     * @return
     */
    public String getApellido_res() {
        return apellido_res;
    }

    /**
     * Setter method for the attribute "apellido_res".
     *
     * @param apellido_res
     */
    public void setApellido_res(String apellido_res) {
        this.apellido_res = apellido_res;
    }

    /**
     * Getter method for the attribute "DUI_res".
     *
     * @return
     */
    public String getDui_res() {
        return Dui_res;
    }

    /**
     * Setter method for the attribute "DUI_res".
     *
     * @param Dui_res
     */
    public void setDui_res(String Dui_res) {
        this.Dui_res = Dui_res;
    }

    /**
     * Getter method for the attribute "Parentesco".
     *
     * @return
     */
    public String getParentesco() {
        return parentesco;
    }

    /**
     * Setter method for the attribute "Parentesco".
     *
     * @param parentesco
     */
    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    /**
     * Getter method for the attribute "genero_res".
     *
     * @return
     */
    public int getGenero_res() {
        return genero_res;
    }

    /**
     * setter method for the attribute "genero_res".
     *
     * @param genero_res
     */
    public void setGenero_res(int genero_res) {
        this.genero_res = genero_res;
    }

    /**
     * Getter method for the attribute "id_pac".
     *
     * @return
     */
    public int getId_pac() {
        return id_pac;
    }

    /**
     * Setter method for the attribute "id_pac".
     *
     * @param id_pac
     */
    public void setId_pac(int id_pac) {
        this.id_pac = id_pac;
    }

    /**
     * Getter method for the attribute "id_res".
     *
     * @return
     */
    public int getId_res() {
        return id_res;
    }

    /**
     * Setter method for the attribute "id_res".
     *
     * @param id_res
     */
    public void setId_res(int id_res) {
        this.id_res = id_res;
    }

    /**
     * CResponsables builder without id
     *
     * @param nombre_res
     * @param apellido_res
     * @param Dui_res
     * @param parentesco
     * @param genero_res
     */
    public CResponsables(String nombre_res, String apellido_res, String Dui_res, String parentesco, int genero_res) {
        this.nombre_res = nombre_res;
        this.apellido_res = apellido_res;
        this.Dui_res = Dui_res;
        this.parentesco = parentesco;
        this.genero_res = genero_res;
    }

    /**
     * empty builder
     */
    public CResponsables() {
    }

    /**
     * is a ResulSet method that load the data of the gender table through the model and the database connection.
     * @return 
     */
    public ResultSet CargarGenerosResultSet() {
        return mdlResponsables.CargarComboGeneros(CConexion.getConnectionController());
    }

    /**
     * is a ResulSet method that load the data from responsible table into a jtable
     * @return 
     */
    public ResultSet CargarTablaResponsable() {
        return mdlResponsables.CargarTablaResponsables(con);
    }

    /**
     * is a ResulSet method that load the query wich select the the last inserted id by model
     * @return 
     */
    public ResultSet obtenerUltimoIDResultSet() {
        return mdlResponsables.obtenerUltimoIDIngresado(CConexion.getConnectionController());
    }

    /**
     * It is a boolean method that returns the query from the model with parameters previously created by the attributes of patients responsible table insertions.
     * @return 
     */
    public boolean RegistrarResponsablesController() {
        return mdlResponsables.RegistrarResponsable(nombre_res, apellido_res, Dui_res, parentesco, genero_res, con);
    }

    /**
     * is a boolean method that calls the query of the model to update a data row from the patients responsible table through the id and the connection.
     * @return 
     */
    public boolean RegistrarDetalleResponsableController() {
        return mdlResponsables.RegitrarDetalleResponsable(id_pac, id_res, con);
    }

    /**
     * is a boolean method that calls the query of the model to remove a data row from the patients responsible detail table through the id and the connection.
     * @return 
     */
    public boolean EliminarDetalleResponsable() {
        return mdlResponsables.elimnarDetalleResponsable(id_res, con);
    }

    /**
     * is a boolean method that calls the query of the model to remove a data row from the patients responsible table through the id and the connection.
     * @return 
     */
    public boolean EliminarResponsable() {
        return mdlResponsables.eliminarResponsable(id_res, con);
    }
}
