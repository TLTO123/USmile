/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MRecuperacionClave;
import java.sql.ResultSet;

/**
 *
 * @author alexm
 */
public class CRecuperacionClave {
    
    MRecuperacionClave recuperacionModelo = new MRecuperacionClave();
    public String usuario_admin;
    public String usuario_r;
    public String usuario_c;
    public String clave_admin;
    public String clave_r;
    public String correo;
    
    
    public int id_usuario;
    public int id_pregunta;
    public String respuesta;

    public String getUsuario_admin() {
        return usuario_admin;
    }

    public void setUsuario_admin(String usuario) {
        this.usuario_admin = usuario;
    }

    public String getUsuario_r() {
        return usuario_r;
    }

    public void setUsuario_r(String usuario_r) {
        this.usuario_r = usuario_r;
    }

    public String getUsuario_c() {
        return usuario_c;
    }

    public void setUsuario_c(String usuario_c) {
        this.usuario_c = usuario_c;
    }
    
    public String getClave_admin() {
        return clave_admin;
    }

    public void setClave_admin(String clave) {
        this.clave_admin = clave;
    }

    public String getClave_r() {
        return clave_r;
    }

    public void setClave_r(String clave_r) {
        this.clave_r = clave_r;
    }

    public String getcorreo() {
        return correo;
    }

    public void setcorreo(String correo) {
        this.correo = correo;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getId_pregunta() {
        return id_pregunta;
    }

    public void setId_pregunta(int id_pregunta) {
        this.id_pregunta = id_pregunta;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }
    
    
    
    public ResultSet obtenerUsuarioResultSet(){
        return recuperacionModelo.obtenerUsuarioAdmin(usuario_admin, clave_admin, CConexion.getConnectionController());
    }
    
     public ResultSet obtenerCargoUsuarioResultSet(){
        return recuperacionModelo.comprobarCargoUsuario(usuario_r, CConexion.getConnectionController());
    }
     
     public ResultSet obtenerUsuarioCorreoResultSet(){
         return recuperacionModelo.obtenerUsuarioCorreo(usuario_c,CConexion.getConnectionController());
     }
     
      public ResultSet obtenerPreguntaResultSet(){
        return recuperacionModelo.obtenerPreguntaSeguridad(usuario_r, CConexion.getConnectionController());
    }
    
    public boolean actualizarUsuario(){
        return recuperacionModelo.ActualizarUsuario(usuario_r,clave_r, CConexion.getConnectionController());
    }
    
    public ResultSet cargarPreguntaController(){
        return recuperacionModelo.cargarPregunta(CConexion.getConnectionController());
    }
    
    public boolean RegistrarPregunta(){
        return recuperacionModelo.RegistrarPregunta(id_pregunta, id_usuario, respuesta, CConexion.getConnectionController());
    }
    
}
