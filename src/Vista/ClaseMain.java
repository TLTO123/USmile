/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Vista;

import Controlador.CConexion;
import Controlador.CConfiguracion;
import Controlador.CPrimerUso;
import java.io.File;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author alexm
 */
public class ClaseMain {
    
    public static boolean conexionBase;
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        LeerArchivo();
    }
    
     static void PantallaCarga() {
        try {
            PantallaCargaInicial objCarga = new PantallaCargaInicial();
            objCarga.setVisible(true);
            for (int i = 0; i <= 100; i++) {

                Thread.sleep(40);
                objCarga.jProgressBar1.setValue(i);
                objCarga.txtPorcentaje.setText(Integer.toString(i) + "%");
                if (i == 10) {
                    objCarga.txtCargando.setText("Cargando U-Smile...");
                }
                if (i == 20) {
                    objCarga.txtCargando.setText("Cargando interfaces...");
                }
                if (i == 50) {
                    objCarga.txtCargando.setText("Cargando dientes...");
                }
                if (i == 70) {
                    objCarga.txtCargando.setText("Ya casi está listo...");
                }
                if (i == 80) {
                    objCarga.txtCargando.setText("Iniciando sistema...");
                }
                if (i == 100) {
                    if (conexionBase==true)
                    {
                        switch (existenciaDatos())
                        {
                            case 1:
                                FrmPrimerUso obj1 = new FrmPrimerUso(1);
                                 obj1.setVisible(true);
                                  objCarga.dispose();
                                break;
                            case 2:
                                FrmPrimerUso obj2 = new FrmPrimerUso(2);
                                obj2.setVisible(true);
                                 objCarga.dispose();
                                break;
                            case 3:
                                FrmLogin login = new FrmLogin();
                                login.setVisible(true);
                                objCarga.dispose();
                                break;
                            default:
                                throw new AssertionError();
                        }
                    }else{
                        FrmPrimerUso primerUso = new FrmPrimerUso();
                        primerUso.setVisible(true);
                        objCarga.dispose();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
     
     public static int existenciaDatos(){
         /*0= no existe conexion, 1= no se encontraron datos, 2=existe empresa pero no un usuario, 3=existe empresa y usuario*/
         CPrimerUso primerUso = new CPrimerUso();
         int i;
         i=primerUso.comprobarEmpresaController()+primerUso.comprobarUsuarioController();
         return i;
     }
     
     public static void LeerArchivo(){
         try
         {
            Scanner input = new Scanner(new File(CConfiguracion.Dir(), "ruta.txt"));
                String line = input.nextLine();
                String ruta;
                ruta=line;
                System.out.println(ruta);
                Scanner input2 = new Scanner(new File(ruta, "config.txt"));
                 int i = 0;
                 while (input2.hasNextLine()) {
                     String line2 = input2.nextLine();
                switch (i) {
                    case 0:
                        CConfiguracion.setIP(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 1:
                        CConfiguracion.setPort(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 2:
                        CConfiguracion.setDatabase(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 3:
                        CConfiguracion.setUser(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 4:
                        CConfiguracion.setPassword(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    default:
                        System.out.println("error");
                        break;
                }}
            if (i == 5 && CConexion.getConnectionController() != null) {
                conexionBase=true;
                existenciaDatos();
                PantallaCarga();
                System.out.println(existenciaDatos());
            }else{
                conexionBase=false;
                PantallaCarga();
            }
         } catch (Exception ex)
         {
              ex.printStackTrace();
              conexionBase=false;
              PantallaCarga();
         }
     }
    
    
}
