/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import FiveCodMover.FiveCodMoverJFrame;
import OtrasClases.CambiaPanel;
import OtrasClases.Fuentes;
import Paneles.PDentista;
import Paneles.PHome;
import Paneles.PMenuEmpleados;
import Paneles.PPacientes;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author alexm
 */
public class FrmPrincipal extends javax.swing.JFrame {
    
    public boolean menupanel;
    int a = 0;
    boolean estadoMenu=true;
    public boolean restaurarPantalla=false;
    Fuentes tipoFuente;
    int menuSeleccion=0;
    
    /**
     * Creates new form FrmPrincipal
     */
    public FrmPrincipal() {
        initComponents();
        extender();
        fuentesLabels();
        new CambiaPanel(ContenedorPaneles, new Paneles.PHome());
        PanelSuperiorRosa();
        menupanel=true;
      }
    
    @Override public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("imagenes/logo U-Smile (2).png"));
        return retValue;
    }
    
    void iconLabels(JLabel label,String ruta){
        label.setIcon(new javax.swing.ImageIcon(getClass().getResource(ruta)));
    }
    
    void tamanioGrande(){
         /*Change icons*/
         if (estadoMenu==true)
        {
            jPanel1.setPreferredSize(new Dimension(484,100));
             Menu.setPreferredSize(new Dimension(232,768));    
             ContenedorPaneles.setPreferredSize(new Dimension(1361,733));
             SwingUtilities.updateComponentTreeUI(jPanel1);
        }else{
             jPanel1.setPreferredSize(new Dimension(661,100));
             Menu.setPreferredSize(new Dimension(55,768));
             SwingUtilities.updateComponentTreeUI(jPanel1);
         }
         switch (menuSeleccion)
        {
            case 1:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/empleadosAzul.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 2:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/pacienteAzul.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 3:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/expedienteAzul.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 4:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/agendasAzul.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 5:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/consultaAzul.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 6:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cartAzul.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 7:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/usuarioAzul.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            case 8:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/HomeBlanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/confiAzul.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
            default:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43.png");
                iconLabels(jLabel16, "/Imagenes/cart (1).png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52.png");
                iconLabels(jLabel24, "/Imagenes/exit.png");
                break;
        }
      /*Change the size of the components*/ 
        jPanel1.setPreferredSize(new Dimension(484,100));
      /*Home*/
      Home.setBounds(0,1,232,48);
      jLabel5.setBounds(5, 0,42, 48);
      jLabel5.setHorizontalAlignment(jLabel5.LEADING);
      lblHome.setHorizontalAlignment(lblHome.LEFT);
      lblHome.setBounds(91,0,141, 48);
      /*Empleados*/
      Empleados.setBounds(0,50,232,48);
      jLabel3.setBounds(5, 0, 42, 48);
      jLabel3.setHorizontalAlignment(jLabel3.RIGHT);
      lblEmpleado.setHorizontalAlignment(lblEmpleado.LEFT);
      lblEmpleado.setBounds(90,0,141, 48);
      /*Pacientes*/
      Pacientes.setBounds(0,99,232,48);
      jLabel8.setBounds(5, 0, 45, 48);
      jLabel8.setHorizontalAlignment(jLabel8.RIGHT);
      lblPacientes.setHorizontalAlignment(lblPacientes.LEFT);
      lblPacientes.setBounds(90,0,141, 48);
      /*Expedientes*/
      Expedientes.setBounds(0,148,232,48);
      jLabel10.setBounds(5, 0, 45, 48);
      jLabel10.setHorizontalAlignment(jLabel10.CENTER);
      lblExpedientes.setHorizontalAlignment(lblExpedientes.LEFT);
      lblExpedientes.setBounds(90,0,141, 48);
      /*Agenda*/
      Agenda.setBounds(0,197,232,48);
      jLabel12.setBounds(5, 0, 45, 48);
      jLabel12.setHorizontalAlignment(jLabel12.CENTER);
      lblAgenda.setHorizontalAlignment(lblAgenda.LEFT);
      lblAgenda.setBounds(90,0,141, 48);
      /*Consultas*/
      Consultas.setBounds(0,246,232,48);
      jLabel14.setBounds(5, 0, 45, 48);
      jLabel14.setHorizontalAlignment(jLabel14.CENTER);
      lblConsultas.setHorizontalAlignment(lblConsultas.LEFT);
      lblConsultas.setBounds(90,0,141, 48);
      /*Facturas*/
      Facturas.setBounds(0,295,232,48);
      jLabel16.setBounds(5, 0, 45, 48);
      jLabel16.setHorizontalAlignment(jLabel16.CENTER);
      lblFacturas.setHorizontalAlignment(lblFacturas.LEFT);
      lblFacturas.setBounds(90,0,141, 48);
      /*Usuarios*/
      Usuarios.setBounds(0,344,232,48);
      jLabel18.setBounds(5, 0, 45, 48);
      jLabel18.setHorizontalAlignment(jLabel18.CENTER);
      lblUsuarios.setHorizontalAlignment(lblUsuarios.LEFT);
      lblUsuarios.setBounds(90,0,141, 48);
      /*Configuracion*/
      Configuracion.setBounds(0,393,232,48);
      jLabel20.setBounds(5, 0, 45, 48);
      jLabel20.setHorizontalAlignment(jLabel20.CENTER);
      lblConfiguracion.setHorizontalAlignment(lblConfiguracion.LEFT);
      lblConfiguracion.setBounds(90,0,141, 48);
      /*Cerrar sesion*/
      CerrarSesion.setBounds(0, 491, CerrarSesion.getWidth(), CerrarSesion.getHeight());
      jLabel24.setBounds(5, 0, 45, 48);
      jLabel24.setHorizontalAlignment(jLabel24.CENTER);
      lblCerrarSesion.setHorizontalAlignment(lblCerrarSesion.LEFT);
      lblCerrarSesion.setBounds(90,0,141, 48);
      fuentesLabels();
    }
    
    void tamanioPequenio(){
       /*Change icons*/
        if (estadoMenu==true)
        {
           Menu.setPreferredSize(new Dimension(164, 639));
           jPanel1.setPreferredSize(new Dimension(425,100));    
        }else{
            Menu.setPreferredSize(new Dimension(50, 639));
            jPanel1.setPreferredSize(new Dimension(539,100));  
        }
//      ContenedorGrande.setPreferredSize(new Dimension(802, 639));
        switch (menuSeleccion)
        {
            case 1:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48Azul.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 2:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes//Rectangle 24Azul.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 3:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28Azul.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 4:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50Azul.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 5:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43Azul.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 6:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart azul.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 7:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51Azul.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            case 8:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47Blanco.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52Azul.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
            default:
                iconLabels(jLabel4, "/Imagenes/Rectangle 57_1.png");
                iconLabels(jLabel5, "/Imagenes/Rectangle 47_1.png");
                iconLabels(jLabel8, "/Imagenes/Rectangle 24_1.png");
                iconLabels(jLabel3, "/Imagenes/Rectangle 48_1.png");
                iconLabels(jLabel10, "/Imagenes/Rectangle 28_1.png");
                iconLabels(jLabel12, "/Imagenes/Rectangle 50_1.png");
                iconLabels(jLabel14, "/Imagenes/Rectangle 43_1.png");
                iconLabels(jLabel16, "/Imagenes/cart.png");
                iconLabels(jLabel18, "/Imagenes/Rectangle 51_1.png");
                iconLabels(jLabel20, "/Imagenes/Rectangle 52_1.png");
                iconLabels(jLabel24, "/Imagenes/exit (1).png");
                break;
        }
      /*Change the size of the components*/ 
        jPanel1.setPreferredSize(new Dimension(425,100));
      /*Home*/
      Home.setBounds(0,1,164,41);
      jLabel5.setBounds(0, 2,60, 40);
      jLabel5.setHorizontalAlignment(jLabel5.CENTER);
      lblHome.setHorizontalAlignment(lblHome.CENTER);
      lblHome.setBounds(50,0,90, 40);
      /*Empleados*/
      Empleados.setBounds(0,42,164,41);
      jLabel3.setBounds(0, 0, 60, 40);
      jLabel3.setHorizontalAlignment(jLabel3.CENTER);
      lblEmpleado.setHorizontalAlignment(lblEmpleado.CENTER);
      lblEmpleado.setBounds(64,0,90, 40);
      /*Pacientes*/
      Pacientes.setBounds(0,83,164,41);
      jLabel8.setBounds(0, 0, 60, 40);
      jLabel8.setHorizontalAlignment(jLabel8.CENTER);
      lblPacientes.setHorizontalAlignment(lblPacientes.CENTER);
      lblPacientes.setBounds(62,0,90, 40);
      /*Expedientes*/
      Expedientes.setBounds(0,124,164,41);
      jLabel10.setBounds(0, 0, 60, 40);
      jLabel10.setHorizontalAlignment(jLabel10.CENTER);
      lblExpedientes.setHorizontalAlignment(lblExpedientes.CENTER);
      lblExpedientes.setBounds(62,0,90, 40);
      /*Agenda*/
      Agenda.setBounds(0,165,164,41);
      jLabel12.setBounds(0, 0, 60, 40);
      jLabel12.setHorizontalAlignment(jLabel12.CENTER);
      lblAgenda.setHorizontalAlignment(lblAgenda.CENTER);
      lblAgenda.setBounds(53,0,90, 40);
      /*Consultas*/
      Consultas.setBounds(0,206,164,41);
      jLabel14.setBounds(0, 0, 60, 40);
      jLabel14.setHorizontalAlignment(jLabel14.CENTER);
      lblConsultas.setHorizontalAlignment(lblConsultas.CENTER);
      lblConsultas.setBounds(62,0,90, 40);
      /*Facturas*/
      Facturas.setBounds(0,247,164,41);
      jLabel16.setBounds(0, 0, 60, 40);
      jLabel16.setHorizontalAlignment(jLabel16.CENTER);
      lblFacturas.setHorizontalAlignment(lblFacturas.CENTER);
      lblFacturas.setBounds(58,0,90, 40);
      /*Usuarios*/
      Usuarios.setBounds(0,288,164,41);
      jLabel18.setBounds(0, 0, 60, 40);
      jLabel18.setHorizontalAlignment(jLabel18.CENTER);
      lblUsuarios.setHorizontalAlignment(lblUsuarios.CENTER);
      lblUsuarios.setBounds(58,0,90, 40);
      /*Configuracion*/
      Configuracion.setBounds(0,329,164,41);
      jLabel20.setBounds(0, 0, 60, 40);
      jLabel20.setHorizontalAlignment(jLabel20.CENTER);
      lblConfiguracion.setHorizontalAlignment(lblConfiguracion.CENTER);
      lblConfiguracion.setBounds(62,0,90, 40);
      /*Cerrar sesion*/
      CerrarSesion.setBounds(0, 420, CerrarSesion.getWidth(), CerrarSesion.getHeight());
      jLabel24.setBounds(0, 0, 60, 40);
      jLabel24.setHorizontalAlignment(jLabel24.CENTER);
      lblCerrarSesion.setHorizontalAlignment(lblCerrarSesion.CENTER);
      lblCerrarSesion.setBounds(62,0,90, 40);
      fuentesLabels();
    }
    
    void PanelSuperiorBlanco(){
        Minimizar.setBackground(Color.white);
        Maximizar.setBackground(Color.white);
        Cerrar.setBackground(Color.white);
        jPanel1.setBackground(Color.white);
    }
    
    public void PanelSuperiorRosa(){
        Color color1= new Color(247,235,251);
        Minimizar.setBackground(color1);
        Maximizar.setBackground(color1);
        Cerrar.setBackground(color1);
        jPanel1.setBackground(color1);
    }
    
     void fuentesLabels(){
         tipoFuente = new Fuentes();
         if (restaurarPantalla==false)
         {
            lblHome.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblEmpleado.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblPacientes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblConsultas.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblAgenda.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblExpedientes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblFacturas.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblUsuarios.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblConfiguracion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
            lblCerrarSesion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
         }else{
           lblHome.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
           lblEmpleado.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblPacientes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblConsultas.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblAgenda.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblExpedientes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblFacturas.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblUsuarios.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblConfiguracion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
            lblCerrarSesion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
         } 
     } 
    
     public void extender() {
        GraphicsEnvironment env
                = GraphicsEnvironment.getLocalGraphicsEnvironment();
        this.setMaximizedBounds(env.getMaximumWindowBounds());
        this.setExtendedState(this.getExtendedState() | this.MAXIMIZED_BOTH);
    }
     
     void MenuDesplegableNormal(){
         if (estadoMenu==true) {
             Menu.setSize(232, 768);
              Thread th = new Thread() {
                @Override
                public void run(){
                    try {  
                        for ( int i = 232; i >= 55; i--){
                            Thread.sleep(1);
                            Menu.setSize(i, 768);
                            a++;
                        }
                         
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
            };th.start();
            estadoMenu=false;
            Menu.setPreferredSize(new Dimension(55,748));
            jPanel1.setPreferredSize(new Dimension(661,100));
            ContenedorPaneles.setPreferredSize(new Dimension(1361,733));
            SwingUtilities.updateComponentTreeUI(Menu); 

         }else{
             ContenedorPaneles.setPreferredSize(new Dimension(1184,733));
             Thread th = new Thread(){
                @Override
                public void run(){
                    try {
                        for (int i = 55; i <= 232; i++){
                            Thread.sleep(1);
                            Menu.setSize(i, 768);
                        }
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
            };th.start();
            Menu.setPreferredSize(new Dimension(232,748));
            jPanel1.setPreferredSize(new Dimension(484,100));
            SwingUtilities.updateComponentTreeUI(Menu); 
            estadoMenu=true;
         }         
        
      }
     
     void MenuDesplegablePequenio(){
         if (estadoMenu==true) {
             Menu.setSize(164,639);
              Thread th = new Thread() {
                @Override
                public void run(){
                    try {  
                        for ( int i = 164; i >= 50; i--){
                            Thread.sleep(1);
                            Menu.setSize(i, 639);
                            a++;
                        }
                         
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
            };th.start();
            estadoMenu=false;
            Menu.setPreferredSize(new Dimension(50,639));
            jPanel1.setPreferredSize(new Dimension(539,100));
            ContenedorPaneles.setPreferredSize(new Dimension(1361,733));
            SwingUtilities.updateComponentTreeUI(Menu); 

         }else{
             ContenedorPaneles.setPreferredSize(new Dimension(1184,733));
             Thread th = new Thread(){
                @Override
                public void run(){
                    try {
                        for (int i = 50; i <= 164; i++){
                            Thread.sleep(1);
                            Menu.setSize(i, 768);
                        }
                        
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
            };th.start();
            Menu.setPreferredSize(new Dimension(164,639));
            jPanel1.setPreferredSize(new Dimension(425,100));
            SwingUtilities.updateComponentTreeUI(Menu); 
            estadoMenu=true;
         }         
      }
     
     void HomeAzul(){
         Color color1= new Color(41,186,181);
         Home.setBackground(color1);
         lblHome.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
            jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/HomeBlanco.png")));

         }else{
            jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 47Blanco.png")));
         }

      }
     
     void EmpleadosAzul(){
         Color color1= new Color(41,186,181);
         Empleados.setBackground(color1);
         lblEmpleado.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
           jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 48.png")));

         }else{
          jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 48_1.png")));
         }
     }
     
     void PacientesAzul(){
         Color color1= new Color(41,186,181);
         Pacientes.setBackground(color1);
         lblPacientes.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 24.png")));
         }else{
             jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 24_1.png")));
         }
         
     }
     
     void ExpedientesAzul(){
         Color color1= new Color(41,186,181);
         Expedientes.setBackground(color1);
         lblExpedientes.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 28.png")));
         }else{
             jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 28_1.png")));
         }
         
     }
     
     void AgendaAzul(){
         Color color1= new Color(41,186,181);
         Agenda.setBackground(color1);
         lblAgenda.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 50.png")));
         }else{
             jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 50_1.png")));
         }
         
     }
     
     void ConsultaAzul(){
         Color color1= new Color(41,186,181);
         Consultas.setBackground(color1);
         lblConsultas.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 43.png")));
         }else{
             jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 43_1.png")));
         }
         
     }
     
     void FacturasAzul(){
         Color color1= new Color(41,186,181);
         Facturas.setBackground(color1);
         lblFacturas.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cart (1).png")));
         }else{
             jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cart.png")));
         }
         
     }
     
     void UsuariosAzul(){
         Color color1= new Color(41,186,181);
         Usuarios.setBackground(color1);
         lblUsuarios.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 51.png")));
         }else{
             jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 51_1.png")));
         }
         
     }
     
     void ConfiguracionAzul(){
         Color color1= new Color(41,186,181);
         Configuracion.setBackground(color1);
         lblConfiguracion.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 52.png")));
         }else{
             jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 52_1.png")));
         }
         
     }
     
     void CerrarSesionAzul(){
         Color color1= new Color(41,186,181);
         CerrarSesion.setBackground(color1);
         lblCerrarSesion.setForeground(Color.white);
         if (restaurarPantalla==false)
         {
             jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/exit.png")));
         }else{
             jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/exit (1).png")));
         }
         
     }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenedor = new javax.swing.JPanel();
        Menu = new javax.swing.JPanel();
        Desplegable = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        MenuContenedor = new javax.swing.JPanel();
        OpcionesMenu = new javax.swing.JPanel();
        Home = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        lblHome = new javax.swing.JLabel();
        Empleados = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblEmpleado = new javax.swing.JLabel();
        Pacientes = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        lblPacientes = new javax.swing.JLabel();
        Expedientes = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblExpedientes = new javax.swing.JLabel();
        Agenda = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        lblAgenda = new javax.swing.JLabel();
        Consultas = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        lblConsultas = new javax.swing.JLabel();
        Facturas = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        lblFacturas = new javax.swing.JLabel();
        Usuarios = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        lblUsuarios = new javax.swing.JLabel();
        Configuracion = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        lblConfiguracion = new javax.swing.JLabel();
        CerrarSesion = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        lblCerrarSesion = new javax.swing.JLabel();
        ContenedorGrande = new javax.swing.JPanel();
        BarraMenu = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        Minimizar = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Maximizar = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Cerrar = new javax.swing.JPanel();
        lblCerrar = new javax.swing.JLabel();
        ContenedorPaneles = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("U-Smile");
        setIconImage(getIconImage());
        setUndecorated(true);

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));
        Contenedor.setMaximumSize(new java.awt.Dimension(1366, 768));
        Contenedor.setMinimumSize(new java.awt.Dimension(1366, 768));
        Contenedor.setLayout(new java.awt.BorderLayout());

        Menu.setBackground(new java.awt.Color(47, 186, 181));
        Menu.setMinimumSize(new java.awt.Dimension(55, 768));
        Menu.setPreferredSize(new java.awt.Dimension(232, 768));
        Menu.setLayout(null);

        Desplegable.setBackground(new java.awt.Color(47, 186, 181));
        Desplegable.setPreferredSize(new java.awt.Dimension(232, 50));
        Desplegable.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 57.png"))); // NOI18N
        jLabel4.setPreferredSize(new java.awt.Dimension(41, 50));
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        Desplegable.add(jLabel4);

        Menu.add(Desplegable);
        Desplegable.setBounds(0, 0, 232, 50);

        MenuContenedor.setBackground(new java.awt.Color(47, 186, 181));

        OpcionesMenu.setBackground(new java.awt.Color(47, 186, 181));
        OpcionesMenu.setLayout(null);

        Home.setBackground(new java.awt.Color(255, 255, 255));
        Home.setMinimumSize(new java.awt.Dimension(232, 48));
        Home.setPreferredSize(new java.awt.Dimension(232, 48));
        Home.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HomeMouseClicked(evt);
            }
        });
        Home.setLayout(null);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 47.png"))); // NOI18N
        jLabel5.setMaximumSize(new java.awt.Dimension(81, 48));
        jLabel5.setPreferredSize(new java.awt.Dimension(42, 48));
        Home.add(jLabel5);
        jLabel5.setBounds(5, 0, 42, 48);

        lblHome.setForeground(new java.awt.Color(47, 186, 181));
        lblHome.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblHome.setText("Home");
        lblHome.setMaximumSize(new java.awt.Dimension(141, 48));
        lblHome.setPreferredSize(new java.awt.Dimension(141, 48));
        Home.add(lblHome);
        lblHome.setBounds(91, 0, 141, 48);

        OpcionesMenu.add(Home);
        Home.setBounds(0, 1, 232, 48);

        Empleados.setBackground(new java.awt.Color(47, 186, 181));
        Empleados.setMinimumSize(new java.awt.Dimension(232, 48));
        Empleados.setPreferredSize(new java.awt.Dimension(232, 48));
        Empleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EmpleadosMouseClicked(evt);
            }
        });
        Empleados.setLayout(null);

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 48.png"))); // NOI18N
        jLabel3.setPreferredSize(new java.awt.Dimension(42, 48));
        Empleados.add(jLabel3);
        jLabel3.setBounds(5, 0, 42, 48);

        lblEmpleado.setForeground(new java.awt.Color(255, 255, 255));
        lblEmpleado.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblEmpleado.setText("Empleados");
        lblEmpleado.setMaximumSize(new java.awt.Dimension(141, 48));
        lblEmpleado.setMinimumSize(new java.awt.Dimension(141, 48));
        lblEmpleado.setPreferredSize(new java.awt.Dimension(141, 48));
        Empleados.add(lblEmpleado);
        lblEmpleado.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Empleados);
        Empleados.setBounds(0, 50, 232, 48);

        Pacientes.setBackground(new java.awt.Color(47, 186, 181));
        Pacientes.setMinimumSize(new java.awt.Dimension(232, 48));
        Pacientes.setPreferredSize(new java.awt.Dimension(232, 48));
        Pacientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PacientesMouseClicked(evt);
            }
        });
        Pacientes.setLayout(null);

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 24.png"))); // NOI18N
        jLabel8.setPreferredSize(new java.awt.Dimension(45, 48));
        Pacientes.add(jLabel8);
        jLabel8.setBounds(5, 0, 45, 48);

        lblPacientes.setForeground(new java.awt.Color(255, 255, 255));
        lblPacientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblPacientes.setText("Pacientes");
        lblPacientes.setMaximumSize(new java.awt.Dimension(141, 48));
        lblPacientes.setMinimumSize(new java.awt.Dimension(141, 48));
        lblPacientes.setPreferredSize(new java.awt.Dimension(141, 48));
        Pacientes.add(lblPacientes);
        lblPacientes.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Pacientes);
        Pacientes.setBounds(0, 99, 232, 48);

        Expedientes.setBackground(new java.awt.Color(47, 186, 181));
        Expedientes.setMinimumSize(new java.awt.Dimension(232, 48));
        Expedientes.setPreferredSize(new java.awt.Dimension(232, 48));
        Expedientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExpedientesMouseClicked(evt);
            }
        });
        Expedientes.setLayout(null);

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 28.png"))); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(45, 48));
        Expedientes.add(jLabel10);
        jLabel10.setBounds(5, 0, 45, 48);

        lblExpedientes.setForeground(new java.awt.Color(255, 255, 255));
        lblExpedientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblExpedientes.setText("Expedientes");
        lblExpedientes.setMaximumSize(new java.awt.Dimension(141, 48));
        lblExpedientes.setMinimumSize(new java.awt.Dimension(141, 48));
        lblExpedientes.setPreferredSize(new java.awt.Dimension(141, 48));
        Expedientes.add(lblExpedientes);
        lblExpedientes.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Expedientes);
        Expedientes.setBounds(0, 148, 232, 48);

        Agenda.setBackground(new java.awt.Color(47, 186, 181));
        Agenda.setMinimumSize(new java.awt.Dimension(232, 48));
        Agenda.setPreferredSize(new java.awt.Dimension(232, 48));
        Agenda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AgendaMouseClicked(evt);
            }
        });
        Agenda.setLayout(null);

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 50.png"))); // NOI18N
        jLabel12.setPreferredSize(new java.awt.Dimension(45, 48));
        Agenda.add(jLabel12);
        jLabel12.setBounds(5, 0, 45, 48);

        lblAgenda.setForeground(new java.awt.Color(255, 255, 255));
        lblAgenda.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAgenda.setText("Agenda");
        lblAgenda.setMaximumSize(new java.awt.Dimension(141, 48));
        lblAgenda.setMinimumSize(new java.awt.Dimension(141, 48));
        lblAgenda.setName("lblAgenda"); // NOI18N
        lblAgenda.setPreferredSize(new java.awt.Dimension(141, 48));
        Agenda.add(lblAgenda);
        lblAgenda.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Agenda);
        Agenda.setBounds(0, 197, 232, 48);

        Consultas.setBackground(new java.awt.Color(47, 186, 181));
        Consultas.setMinimumSize(new java.awt.Dimension(232, 48));
        Consultas.setPreferredSize(new java.awt.Dimension(232, 48));
        Consultas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ConsultasMouseClicked(evt);
            }
        });
        Consultas.setLayout(null);

        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 43.png"))); // NOI18N
        jLabel14.setPreferredSize(new java.awt.Dimension(45, 48));
        Consultas.add(jLabel14);
        jLabel14.setBounds(5, 0, 45, 48);

        lblConsultas.setForeground(new java.awt.Color(255, 255, 255));
        lblConsultas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblConsultas.setText("Consultas");
        lblConsultas.setMaximumSize(new java.awt.Dimension(141, 48));
        lblConsultas.setMinimumSize(new java.awt.Dimension(141, 48));
        lblConsultas.setPreferredSize(new java.awt.Dimension(141, 48));
        Consultas.add(lblConsultas);
        lblConsultas.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Consultas);
        Consultas.setBounds(0, 246, 232, 48);

        Facturas.setBackground(new java.awt.Color(47, 186, 181));
        Facturas.setMinimumSize(new java.awt.Dimension(232, 48));
        Facturas.setPreferredSize(new java.awt.Dimension(232, 48));
        Facturas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FacturasMouseClicked(evt);
            }
        });
        Facturas.setLayout(null);

        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cart (1).png"))); // NOI18N
        jLabel16.setPreferredSize(new java.awt.Dimension(45, 48));
        Facturas.add(jLabel16);
        jLabel16.setBounds(5, 0, 45, 48);

        lblFacturas.setForeground(new java.awt.Color(255, 255, 255));
        lblFacturas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblFacturas.setText("Facturas");
        lblFacturas.setMaximumSize(new java.awt.Dimension(141, 48));
        lblFacturas.setMinimumSize(new java.awt.Dimension(141, 48));
        lblFacturas.setPreferredSize(new java.awt.Dimension(141, 48));
        Facturas.add(lblFacturas);
        lblFacturas.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Facturas);
        Facturas.setBounds(0, 295, 232, 48);

        Usuarios.setBackground(new java.awt.Color(47, 186, 181));
        Usuarios.setMinimumSize(new java.awt.Dimension(232, 48));
        Usuarios.setPreferredSize(new java.awt.Dimension(232, 48));
        Usuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UsuariosMouseClicked(evt);
            }
        });
        Usuarios.setLayout(null);

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 51.png"))); // NOI18N
        jLabel18.setPreferredSize(new java.awt.Dimension(45, 48));
        Usuarios.add(jLabel18);
        jLabel18.setBounds(5, 0, 45, 48);

        lblUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuarios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblUsuarios.setText("Usuarios");
        lblUsuarios.setMaximumSize(new java.awt.Dimension(141, 48));
        lblUsuarios.setMinimumSize(new java.awt.Dimension(141, 48));
        lblUsuarios.setPreferredSize(new java.awt.Dimension(141, 48));
        Usuarios.add(lblUsuarios);
        lblUsuarios.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Usuarios);
        Usuarios.setBounds(0, 344, 232, 48);

        Configuracion.setBackground(new java.awt.Color(47, 186, 181));
        Configuracion.setMinimumSize(new java.awt.Dimension(232, 48));
        Configuracion.setPreferredSize(new java.awt.Dimension(232, 48));
        Configuracion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ConfiguracionMouseClicked(evt);
            }
        });
        Configuracion.setLayout(null);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 52.png"))); // NOI18N
        jLabel20.setPreferredSize(new java.awt.Dimension(45, 48));
        Configuracion.add(jLabel20);
        jLabel20.setBounds(5, 0, 45, 48);

        lblConfiguracion.setForeground(new java.awt.Color(255, 255, 255));
        lblConfiguracion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblConfiguracion.setText("Configuración");
        lblConfiguracion.setMaximumSize(new java.awt.Dimension(141, 48));
        lblConfiguracion.setMinimumSize(new java.awt.Dimension(141, 48));
        lblConfiguracion.setPreferredSize(new java.awt.Dimension(141, 48));
        Configuracion.add(lblConfiguracion);
        lblConfiguracion.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(Configuracion);
        Configuracion.setBounds(0, 393, 232, 48);

        CerrarSesion.setBackground(new java.awt.Color(47, 186, 181));
        CerrarSesion.setMinimumSize(new java.awt.Dimension(232, 48));
        CerrarSesion.setPreferredSize(new java.awt.Dimension(232, 48));
        CerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CerrarSesionMouseClicked(evt);
            }
        });
        CerrarSesion.setLayout(null);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/exit.png"))); // NOI18N
        jLabel24.setToolTipText("");
        jLabel24.setPreferredSize(new java.awt.Dimension(45, 48));
        CerrarSesion.add(jLabel24);
        jLabel24.setBounds(5, 0, 45, 48);

        lblCerrarSesion.setForeground(new java.awt.Color(255, 255, 255));
        lblCerrarSesion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblCerrarSesion.setText("Cerrar sesión");
        lblCerrarSesion.setToolTipText("");
        lblCerrarSesion.setMaximumSize(new java.awt.Dimension(141, 48));
        lblCerrarSesion.setMinimumSize(new java.awt.Dimension(141, 48));
        lblCerrarSesion.setPreferredSize(new java.awt.Dimension(141, 48));
        CerrarSesion.add(lblCerrarSesion);
        lblCerrarSesion.setBounds(90, 0, 141, 48);

        OpcionesMenu.add(CerrarSesion);
        CerrarSesion.setBounds(0, 491, 232, 48);

        javax.swing.GroupLayout MenuContenedorLayout = new javax.swing.GroupLayout(MenuContenedor);
        MenuContenedor.setLayout(MenuContenedorLayout);
        MenuContenedorLayout.setHorizontalGroup(
            MenuContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(OpcionesMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        MenuContenedorLayout.setVerticalGroup(
            MenuContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuContenedorLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(OpcionesMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 633, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        Menu.add(MenuContenedor);
        MenuContenedor.setBounds(0, 50, 232, 718);

        Contenedor.add(Menu, java.awt.BorderLayout.WEST);

        ContenedorGrande.setBackground(new java.awt.Color(255, 255, 255));
        ContenedorGrande.setLayout(new java.awt.BorderLayout());

        BarraMenu.setBackground(new java.awt.Color(255, 255, 255));
        BarraMenu.setPreferredSize(new java.awt.Dimension(1134, 35));
        BarraMenu.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                BarraMenuMouseDragged(evt);
            }
        });
        BarraMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                BarraMenuMousePressed(evt);
            }
        });
        BarraMenu.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(484, 100));
        jPanel1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 0, 0));

        Minimizar.setBackground(new java.awt.Color(255, 255, 255));
        Minimizar.setPreferredSize(new java.awt.Dimension(50, 35));
        Minimizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MinimizarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                MinimizarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                MinimizarMouseExited(evt);
            }
        });
        Minimizar.setLayout(new java.awt.BorderLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 55.png"))); // NOI18N
        Minimizar.add(jLabel1, java.awt.BorderLayout.CENTER);

        jPanel1.add(Minimizar);

        Maximizar.setBackground(new java.awt.Color(255, 255, 255));
        Maximizar.setPreferredSize(new java.awt.Dimension(50, 35));
        Maximizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MaximizarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                MaximizarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                MaximizarMouseExited(evt);
            }
        });
        Maximizar.setLayout(new java.awt.BorderLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/restaurar.png"))); // NOI18N
        Maximizar.add(jLabel2, java.awt.BorderLayout.CENTER);

        jPanel1.add(Maximizar);

        Cerrar.setBackground(new java.awt.Color(255, 255, 255));
        Cerrar.setPreferredSize(new java.awt.Dimension(50, 35));
        Cerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CerrarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                CerrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                CerrarMouseExited(evt);
            }
        });
        Cerrar.setLayout(new java.awt.BorderLayout());

        lblCerrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 54.png"))); // NOI18N
        Cerrar.add(lblCerrar, java.awt.BorderLayout.CENTER);

        jPanel1.add(Cerrar);

        BarraMenu.add(jPanel1, java.awt.BorderLayout.EAST);

        ContenedorGrande.add(BarraMenu, java.awt.BorderLayout.PAGE_START);

        ContenedorPaneles.setBackground(new java.awt.Color(255, 255, 255));
        ContenedorPaneles.setPreferredSize(new java.awt.Dimension(1134, 733));
        ContenedorPaneles.setLayout(new java.awt.BorderLayout());
        ContenedorGrande.add(ContenedorPaneles, java.awt.BorderLayout.CENTER);

        Contenedor.add(ContenedorGrande, java.awt.BorderLayout.CENTER);

        getContentPane().add(Contenedor, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MinimizarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MinimizarMouseEntered
        // TODO add your handling code here:
         Minimizar.setBackground(Color.lightGray);

    }//GEN-LAST:event_MinimizarMouseEntered

    private void MaximizarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MaximizarMouseEntered
        // TODO add your handling code here:
        Maximizar.setBackground(Color.lightGray);
        
    }//GEN-LAST:event_MaximizarMouseEntered

    private void CerrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CerrarMouseEntered
        // TODO add your handling code here:
        Cerrar.setBackground(Color.RED);
        lblCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/closeBlanco.png")));
    }//GEN-LAST:event_CerrarMouseEntered

    private void MinimizarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MinimizarMouseExited
        // TODO add your handling code here:
        Color color1= new Color(247,235,251);
            if (menupanel==true) {
            Minimizar.setBackground(color1);
        }else{Minimizar.setBackground(Color.WHITE);}
    }//GEN-LAST:event_MinimizarMouseExited

    private void MaximizarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MaximizarMouseExited
        // TODO add your handling code here:
        Color color1= new Color(247,235,251);
            if (menupanel==true) {
            Maximizar.setBackground(color1);
        }else{Maximizar.setBackground(Color.WHITE);}
    }//GEN-LAST:event_MaximizarMouseExited

    private void CerrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CerrarMouseExited
        // TODO add your handling code here:
        lblCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 54.png")));
       Color color1= new Color(247,235,251);
            if (menupanel==true) {
            Cerrar.setBackground(color1);
        }else{Cerrar.setBackground(Color.WHITE);}
    }//GEN-LAST:event_CerrarMouseExited

    private void CerrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CerrarMouseClicked
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_CerrarMouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
        if (restaurarPantalla==false)
        {
            MenuDesplegableNormal();
        }else{
            MenuDesplegablePequenio();
        }
    }//GEN-LAST:event_jLabel4MouseClicked

    private void MaximizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MaximizarMouseClicked
        // TODO add your handling code here:
        if (restaurarPantalla==false) {
            restaurarPantalla=true;
             jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 56.png")));
             this.setBounds(0,0,966,639);
             setLocationRelativeTo(null);
             this.setShape(new RoundRectangle2D.Double(0, 0, this.getWidth(), this.getHeight(), 27, 27));
            tamanioPequenio();
            switch (menuSeleccion)
            {
                case 1:
                    if (PMenuEmpleados.menu==true)
                    {
                        PMenuEmpleados.txtcambioTamanio.setText("Uhlelo");
                    }else{
                        PDentista.txtcambioTamanio.setText("Uhlelo");
                    }
                    break;
                default:
                    PHome.txtcambioTamanio.setText("Uhlelo");
                    break;
            }
            }else{
            restaurarPantalla=false;
            jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/restaurar.png")));
            extender();
            Shape forma = new Rectangle();
            this.setShape(forma);
            tamanioGrande();
            switch (menuSeleccion)
            {
                case 1:
                    if ( PMenuEmpleados.menu==true)
                    {
                        PMenuEmpleados.txtcambioTamanio.setText("Uhlelo2");
                    }else{
                        PDentista.txtcambioTamanio.setText("Uhlelo2");
                    }
                    break;
                default:
                    PHome.txtcambioTamanio.setText("Uhlelo2");
                    break;
            }
        }
    }//GEN-LAST:event_MaximizarMouseClicked

    private void BarraMenuMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BarraMenuMousePressed
        // TODO add your handling code here:
        if (restaurarPantalla==true)
        {
            FiveCodMoverJFrame.MousePressed(evt);
        }
         
    }//GEN-LAST:event_BarraMenuMousePressed

    private void BarraMenuMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BarraMenuMouseDragged
        // TODO add your handling code here:
        if (restaurarPantalla==true)
        {
                     FiveCodMoverJFrame.MouseDraggedFrame(evt,this);
        }

    }//GEN-LAST:event_BarraMenuMouseDragged

    private void EmpleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EmpleadosMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Empleados.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/empleadosAzul.png")));
        }else{
            jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 48Azul.png")));     
        }
        
        lblEmpleado.setForeground(color1);
        HomeAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        if (restaurarPantalla==false)
        {
            new CambiaPanel(ContenedorPaneles, new Paneles.PMenuEmpleados());
            PMenuEmpleados.txtcambioTamanio.setText("Uhlelo2");
        }else{
            new CambiaPanel(ContenedorPaneles, new Paneles.PMenuEmpleados(1));
            PMenuEmpleados.txtcambioTamanio.setText("Uhlelo");
        }
        PanelSuperiorBlanco();
        menuSeleccion=1;
    }//GEN-LAST:event_EmpleadosMouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
        // TODO add your handling code here:
        menupanel=true;
        Home.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 47.png")));
        }else{
            jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 47_1.png")));
        }
        lblHome.setForeground(color1);
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        if (restaurarPantalla==false)
        {
                    new CambiaPanel(ContenedorPaneles, new Paneles.PHome());

        }else{
                    new CambiaPanel(ContenedorPaneles, new Paneles.PHome(1));

        }
        PanelSuperiorRosa();
        menuSeleccion=0;
    }//GEN-LAST:event_HomeMouseClicked

    private void PacientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PacientesMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Pacientes.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
           jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/pacienteAzul.png")));

        }else{
            jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 24Azul.png")));
        }
        lblPacientes.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        new CambiaPanel(ContenedorPaneles, new Paneles.PPacientes());
        PanelSuperiorBlanco();
        menuSeleccion=2;
    }//GEN-LAST:event_PacientesMouseClicked

    private void ExpedientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExpedientesMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Expedientes.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/expedienteAzul.png")));
        }else{
            jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 28Azul.png")));
        }
        
        lblExpedientes.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        new CambiaPanel(ContenedorPaneles, new Paneles.PExpedientes());
        PanelSuperiorBlanco();
        menuSeleccion=3;
    }//GEN-LAST:event_ExpedientesMouseClicked

    private void AgendaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AgendaMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Agenda.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/agendasAzul.png")));
        }else{
            jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 50Azul.png")));
        }
        
        lblAgenda.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        new CambiaPanel(ContenedorPaneles, new Paneles.PAgenda());
        PanelSuperiorBlanco();
        menuSeleccion=4;
    }//GEN-LAST:event_AgendaMouseClicked

    private void ConsultasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ConsultasMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Consultas.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/consultaAzul.png")));
        }else{
            jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 43Azul.png")));
        }
        
        lblConsultas.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        new CambiaPanel(ContenedorPaneles, new Paneles.PConsultas());
        PanelSuperiorBlanco();
        menuSeleccion=5;
    }//GEN-LAST:event_ConsultasMouseClicked

    private void FacturasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FacturasMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Facturas.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cartAzul.png")));
        }else{
            jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cart azul.png")));
        }
        
        lblFacturas.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
        new CambiaPanel(ContenedorPaneles, new Paneles.PFacturas());
        PanelSuperiorBlanco();     
        menuSeleccion=6;
    }//GEN-LAST:event_FacturasMouseClicked

    private void UsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UsuariosMouseClicked
        // TODO add your handling code here:
         menupanel=false;
        Usuarios.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/usuarioAzul.png")));
        }else{
            jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 51Azul.png")));
        }
        
        lblUsuarios.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        ConfiguracionAzul();
        CerrarSesionAzul();
         new CambiaPanel(ContenedorPaneles, new Paneles.PUsuarios());
        PanelSuperiorBlanco();        
        menuSeleccion=7;
    }//GEN-LAST:event_UsuariosMouseClicked

    private void ConfiguracionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ConfiguracionMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        Configuracion.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        if (restaurarPantalla==false)
        {
            jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/confiAzul.png")));
        }else{
            jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 52Azul.png")));
        }
        
        lblConfiguracion.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        CerrarSesionAzul();
        menuSeleccion=8;
    }//GEN-LAST:event_ConfiguracionMouseClicked

    private void MinimizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MinimizarMouseClicked
        // TODO add your handling code here:
         setExtendedState(FrmPrincipal.CROSSHAIR_CURSOR);
    }//GEN-LAST:event_MinimizarMouseClicked

    private void CerrarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CerrarSesionMouseClicked
        // TODO add your handling code here:
        menupanel=false;
        CerrarSesion.setBackground(Color.white);
        Color color1= new Color(41,186,181);
        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/exit azul.png")));
        lblCerrarSesion.setForeground(color1);
        HomeAzul();
        EmpleadosAzul();
        PacientesAzul();
        ExpedientesAzul();
        AgendaAzul();
        ConsultaAzul();
        FacturasAzul();
        UsuariosAzul();
        ConfiguracionAzul();
        FrmLogin login = new FrmLogin();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_CerrarSesionMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Agenda;
    private javax.swing.JPanel BarraMenu;
    private javax.swing.JPanel Cerrar;
    private javax.swing.JPanel CerrarSesion;
    private javax.swing.JPanel Configuracion;
    private javax.swing.JPanel Consultas;
    private javax.swing.JPanel Contenedor;
    private javax.swing.JPanel ContenedorGrande;
    public static javax.swing.JPanel ContenedorPaneles;
    private javax.swing.JPanel Desplegable;
    private javax.swing.JPanel Empleados;
    private javax.swing.JPanel Expedientes;
    private javax.swing.JPanel Facturas;
    private javax.swing.JPanel Home;
    private javax.swing.JPanel Maximizar;
    private javax.swing.JPanel Menu;
    private javax.swing.JPanel MenuContenedor;
    private javax.swing.JPanel Minimizar;
    private javax.swing.JPanel OpcionesMenu;
    private javax.swing.JPanel Pacientes;
    private javax.swing.JPanel Usuarios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblAgenda;
    private javax.swing.JLabel lblCerrar;
    private javax.swing.JLabel lblCerrarSesion;
    private javax.swing.JLabel lblConfiguracion;
    private javax.swing.JLabel lblConsultas;
    private javax.swing.JLabel lblEmpleado;
    private javax.swing.JLabel lblExpedientes;
    private javax.swing.JLabel lblFacturas;
    private javax.swing.JLabel lblHome;
    private javax.swing.JLabel lblPacientes;
    private javax.swing.JLabel lblUsuarios;
    // End of variables declaration//GEN-END:variables
}
