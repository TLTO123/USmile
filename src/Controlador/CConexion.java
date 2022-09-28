/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.MConexion;
import Modelo.MConexionNG;
import java.sql.Connection;

/**
 *
 * @author alexm
 */
public class CConexion {

    public static Connection getConnectionController() {
        //System.out.println("Controller conexion: "+CConfiguracion.getIP()+" "+ CConfiguracion.getPort()+" "+ CConfiguracion.getDatabase()+" "+ CConfiguracion.getUser()+" "+ CConfiguracion.getPassword());
        return MConexion.getConnection(CConfiguracion.getIP(), CConfiguracion.getPort(), CConfiguracion.getDatabase(), CConfiguracion.getUser(), CConfiguracion.getPassword());
    }
    
    public static Connection getConnection2(){
        return MConexionNG.conectar(CConfiguracion.getUser(),CConfiguracion.getIP(), CConfiguracion.getPort(), CConfiguracion.getDatabase(), CConfiguracion.getPassword());
    }
}
