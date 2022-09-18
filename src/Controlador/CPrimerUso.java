/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.MPrimerUso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author alexm
 */
public class CPrimerUso {
    MPrimerUso mPrimerUso = new MPrimerUso();
     
     public int comprobarEmpresaController(){
        return mPrimerUso.comprobarExistenciaEmpresa(CConexion.getConnectionController());
    }
     
     public int comprobarUsuarioController(){
        return mPrimerUso.ComprobarUsuario(CConexion.getConnectionController());
    }
}
