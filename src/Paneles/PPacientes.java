/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.CConexion;
import Controlador.CPaciente;
import Controlador.CResponsables;
import Controlador.CValidacionesComunes;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.Fuentes;
import OtrasClases.TextPrompt;
import Vista.FrmPaciente;
import Vista.FrmPrincipal;
import Vista.FrmResponsablesPaciente;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ItemEvent;
import java.awt.font.TextAttribute;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import javax.swing.filechooser.FileNameExtensionFilter;
import jnafilechooser.api.JnaFileChooser;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author alexm
 */
public class PPacientes extends javax.swing.JPanel {

       Fuentes tipoFuente;
       FrmPrincipal principal = new FrmPrincipal();
        private byte[] icono;
        public static int ultimoID;
        int idRes;
        private int genero = 1;
        private int estado_civil = 1;
        private List myArrayList1;
        private List myArrayList2;
        DefaultComboBoxModel<String> modelocombo1;
        DefaultComboBoxModel<String> modelocombo2;
        public static boolean registrarOeliminar;
    
    
    /**
     * Creates new form PPacientes
     */
    public PPacientes() {
        initComponents();
        fuentes();
        textPrompt();
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        lblNombres.setText("Nombre:");
        lblApellidos.setText("Apellido:");
        lblCorreo.setText("Correo:");
        lblDireccion.setText("Direccion:");
        lblTelefono.setText("Teléfono:");
        lblID.setText("0");
        lblGenero.setText("Género:");
        lblNacimiento.setText("Fecha de nacimiento:");
        lblDUI.setText("DUI:");
        lblEstadoCivil.setText("Estado civil:");
        FrmPaciente.Formulario = true;
        CargarComboEstadoCivil();
        CargarComboGenero();
    }
    
    void fuentes(){
        tipoFuente = new Fuentes();
        txtBuscar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
        lblVerListaPacientes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
        lblVerResponsables.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
        btnBuscarFoto.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));   
        lblNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblTelefono.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblCorreo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblDUI.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblDireccion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblEstadoCivil.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblNacimiento.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblID.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 17));
        btnIngresar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnActualizar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnEliminar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnLimpiarCampos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtDUI.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtCorreo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtTelefono.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbEstadoCivil.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtDireccion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        dcNacimiento.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel2.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
    }
    
    void textPrompt(){
      TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscar);
      TextPrompt ph3 = new TextPrompt("Nombres", txtNombres);
      TextPrompt ph4 = new TextPrompt("Apellidos", txtApellidos);
      TextPrompt ph5 = new TextPrompt("Teléfono", txtTelefono);
      TextPrompt ph6 = new TextPrompt("Correo", txtCorreo);
      TextPrompt ph7 = new TextPrompt("DUI", txtDUI);
      TextPrompt ph8 = new TextPrompt("Dirección", txtDireccion);
      
    }
    
    /**
     * Is a void method that loads gender into a combobox to select the required data 
     */
    final void CargarComboGenero() {
        CPaciente objPac = new CPaciente();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objPac.CargarGenerosResultSet();
            if (rs.next()) {
                modelocombo1 = new DefaultComboBoxModel<>();
                modelocombo1.addElement("Elija un genero");
                do {
                    myArrayList1.add(rs.getInt("id_genero"));
                    modelocombo1.addElement(rs.getString("genero"));
                    cmbGenero.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }

    /**
     * Is a void method that loads civil status into a combobox to select the required data 
     */
    final void CargarComboEstadoCivil() {
        CPaciente objPac = new CPaciente();
        myArrayList2 = new ArrayList();
        try {
            ResultSet rs = objPac.CargarEstadoCivilResultSet();
            if (rs.next()) {
                modelocombo2 = new DefaultComboBoxModel<>();
                modelocombo2.addElement("Elija el estado civil");
                do {
                    myArrayList2.add(rs.getInt("id_estado_civil"));
                    modelocombo2.addElement(rs.getString("estado_civil"));
                    cmbEstadoCivil.setModel(modelocombo2);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * Is a void method that loads the last id inserted in table patients
     */
    void obtenerUltimoIDIngresado(){
        try {
            CPaciente paciente = new CPaciente();
            ResultSet rs = paciente.obtenerUltimoIDController();
            if (rs.next()) {
                ultimoID = rs.getInt("id_paciente");
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * Is a void method that loads the selected responsible from table patients responsible
     */
    void obtenerResponsableEliminar(){
        try{
            CPaciente pac = new CPaciente();
            pac.setID_pac(Integer.parseInt(lblID.getText()));
            ResultSet rs = pac.obtenerResponsableEliminar();
            if (rs.next()) {
                idRes=rs.getInt("id_responsable");
            }
        }catch(SQLException e){
            System.out.println("error");
        }
    }

    private Calendar c;
    private Calendar c2;

    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table patients.
     */
    void guardarPaciente() {
        int años = MayoriaEdad();
        FrmPrincipal pacientes = new FrmPrincipal();
        if (txtNombres.getText().isEmpty() || txtApellidos.getText().isEmpty() || txtTelefono.getText().isEmpty() || txtCorreo.getText().isEmpty() || txtDireccion.getText().isEmpty() || cmbGenero.getSelectedIndex()==0 || cmbEstadoCivil.getSelectedIndex()==0) {

            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
            error.setVisible(true);
        }else if(CValidacionesComunes.ValidarDUI(txtDUI.getText())==false||CValidacionesComunes.ValidarEmail(txtCorreo.getText())==false|| CValidacionesComunes.ValidarTelefono(txtTelefono.getText())==false|| CValidacionesComunes.ValidarNombresApellidos(txtNombres.getText())==false|| CValidacionesComunes.ValidarNombresApellidos(txtApellidos.getText())==false){
            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0030: ");
            error.texto.setText("Verificar formato de los campos ingresados ");
            error.setVisible(true);
        } 
        else{
            CPaciente pacientecontroller = new CPaciente();
            pacientecontroller.setNombre(txtNombres.getText());
            pacientecontroller.setApellido(txtApellidos.getText());
            pacientecontroller.setTelefono(txtTelefono.getText());
            pacientecontroller.setCorreo(txtCorreo.getText());
            Date date = dcNacimiento.getDatoFecha();
            c = new GregorianCalendar();
            c.setTime(date);
            String Fecha = String.valueOf(c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DAY_OF_MONTH));
            pacientecontroller.setNacimiento(Fecha);
            pacientecontroller.setDireccion(txtDireccion.getText());
            pacientecontroller.setFoto(icono);
            if (años>18) {
                pacientecontroller.setDui(txtDUI.getText());
            }else{
                pacientecontroller.setDui("");
            }
            pacientecontroller.setId_genero(genero);
            pacientecontroller.setId_estado_civil(estado_civil);
            boolean respuesta = pacientecontroller.RegistrarPacienteController();
            if (años < 18 && respuesta == true) {
                registrarOeliminar=false;
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("El paciente ingresado tiene menoría de edad, llenar los datos del parentesco.");
                correcta.setVisible(true);
                obtenerUltimoIDIngresado();
                FrmResponsablesPaciente next = new FrmResponsablesPaciente();
                next.setVisible(true);
            } 
            else if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Paciente registrado con éxito.");
                correcta.setVisible(true);
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al registrar el paciente, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
/**
 * is a void method where the selected data row update determinated fields or the entire row in the table patients.
 */
    public void ActualizarPacientes() {
                FrmPrincipal pacientes = new FrmPrincipal();
                int años = MayoriaEdad();
        if ((txtNombres.getText().isEmpty() || txtApellidos.getText().isEmpty() || txtTelefono.getText().isEmpty() || txtCorreo.getText().isEmpty() || txtDUI.getText().isEmpty() || txtDireccion.getText().isEmpty())) {
            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
            error.setVisible(true);
        }else if(CValidacionesComunes.ValidarDUI(txtDUI.getText())==false||CValidacionesComunes.ValidarEmail(txtCorreo.getText())==false|| CValidacionesComunes.ValidarTelefono(txtTelefono.getText())==false|| CValidacionesComunes.ValidarNombresApellidos(txtNombres.getText())==false|| CValidacionesComunes.ValidarNombresApellidos(txtApellidos.getText())==false){
            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0030: ");
            error.texto.setText("Verificar formato de los campos ingresados ");
            error.setVisible(true);
        } 
        else {
            CPaciente pacientecontroller = new CPaciente();

            pacientecontroller.setNombre(txtNombres.getText());
            pacientecontroller.setApellido(txtApellidos.getText());
            pacientecontroller.setTelefono(txtTelefono.getText());
            pacientecontroller.setCorreo(txtCorreo.getText());
            Date date = dcNacimiento.getDatoFecha();
            c = new GregorianCalendar();
            c.setTime(date);
            String Fecha = String.valueOf(c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DAY_OF_MONTH));
            pacientecontroller.setNacimiento(Fecha);
            pacientecontroller.setDireccion(txtDireccion.getText());
            pacientecontroller.setFoto(icono);
            if (años>18) {
                pacientecontroller.setDui(txtDUI.getText());
            }else{
                pacientecontroller.setDui("");
            }
            pacientecontroller.setId_genero(genero);
            pacientecontroller.setId_estado_civil(estado_civil);
            pacientecontroller.setID_pac(Integer.parseInt(lblID.getText()));
            boolean respuesta = pacientecontroller.ActualizarPacienteController();
            if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Paciente actualizado con éxito.");
                correcta.setVisible(true);
            } else {
                 NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al actualizar el paciente, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
    
    
    /**
     * is a void method that delete a record row from table patients by selecting the id
     */
    void EliminarPaciente(){
        int años = MayoriaEdad();
        CPaciente pac = new CPaciente();
        CResponsables res = new CResponsables();
        pac.setID_pac(Integer.parseInt(lblID.getText()));
        if (años < 18) {
            obtenerResponsableEliminar();
            res.setId_res(idRes);
            boolean eliminarDetalle = pac.eliminarDetalleResponsable();
            if (eliminarDetalle == true) {
                boolean eliminarPac = pac.EliminarPacienteController();
                boolean eliminarRes = res.EliminarResponsable();
                if (eliminarPac == true && eliminarRes == true) {
                    NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                    correcta.texto.setText("Paciente eliminado con éxito.");
                    correcta.setVisible(true);
                } else {
                    NotificacionError error = new NotificacionError(principal, true);
                    error.texto.setText("Error al eliminar el paciente, favor consultar datos.");
                    error.setVisible(true);
                }
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("Error al eliminar el paciente, favor consultar datos.");
                error.setVisible(true);
            }

        } else {
            boolean respuesta = pac.EliminarPacienteController();
            if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Paciente eliminado con éxito.");
                correcta.setVisible(true);
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("Error al eliminar el paciente, favor consultar datos.");
                error.setVisible(true);
            }
        }
       
    }

    /**
     * s a void method that verify if the age is older than 18 years old
     * @return 
     */
    public int MayoriaEdad(){
        Date date = dcNacimiento.getDatoFecha();
        c = new GregorianCalendar();
        c.setTime(date);
        Calendar hoy = Calendar.getInstance();
        int difAnio = hoy.get(Calendar.YEAR) - c.get(Calendar.YEAR);
        int difMes = hoy.get(Calendar.MONTH) - c.get(Calendar.MONTH);
        int difDia = hoy.get(Calendar.DAY_OF_MONTH) - c.get(Calendar.DAY_OF_MONTH);
        if (difMes < 0 || (difMes == 0 && difDia == 0)) {
            difAnio = difAnio - 1;
        }else{
            return difAnio;
        }
        return 0;
    }
    
    
    /**
     * is a void method that disable every textfiel, combobox and buttoms
     */
   public static void bloquear(){
        txtNombres.setEnabled(false);
        txtApellidos.setEnabled(false);
        txtTelefono.setEnabled(false);
        txtDUI.setEnabled(false);
        txtDireccion.setEnabled(false);
        txtCorreo.setEnabled(false);
        cmbGenero.setEnabled(false);
        cmbEstadoCivil.setEnabled(false);
        dcNacimiento.setEnabled(false);
        btnBuscarFoto.setEnabled(false);
    }
   
   /**
    * is a void method that enable every textfiel, combobox and buttoms
    */
   public static void activar(){
        txtNombres.setEnabled(true);
        txtApellidos.setEnabled(true);
        txtTelefono.setEnabled(true);
        txtDUI.setEnabled(true);
        txtDireccion.setEnabled(true);
        txtCorreo.setEnabled(true);
        cmbGenero.setEnabled(true);
        cmbEstadoCivil.setEnabled(true);
        dcNacimiento.setEnabled(true);
        btnBuscarFoto.setEnabled(true);
    }
    
   /**
    * is a void method that resets text fields and combobox to a null value.
    */
    final void LimpiarCampos() {
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtDUI.setText("");
        txtDireccion.setText("");
        txtCorreo.setText("");
        cmbGenero.setSelectedIndex(0);
        cmbEstadoCivil.setSelectedIndex(0);
        dcNacimiento.setDatoFecha(null);
        fotoPac.setImage(null);
        lblNombres.setText("Nombre:");
        lblApellidos.setText("Apellido:");
        lblCorreo.setText("Correo:");
        lblDireccion.setText("Direccion:");
        lblTelefono.setText("Teléfono:");
        lblID.setText("0");
        lblGenero.setText("Género:");
        lblNacimiento.setText("Fecha de nacimiento:");
        lblDUI.setText("DUI:");
        lblEstadoCivil.setText("Estado civil:");
        btnIngresar.setEnabled(true);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        activar();
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new OtrasClases.JtextFieldPersonalizado();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        lblVerResponsables = new javax.swing.JLabel();
        lblVerListaPacientes = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        fotoPac = new OtrasClases.ImagenUsuario();
        btnBuscarFoto = new OtrasClases.BotonPersonalizado();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        lblNombres = new javax.swing.JLabel();
        lblApellidos = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        lblGenero = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        lblDUI = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        lblEstadoCivil = new javax.swing.JLabel();
        lblNacimiento = new javax.swing.JLabel();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        panelRedondeado5 = new OtrasClases.PanelRedondeado();
        panelRedondeado6 = new OtrasClases.PanelRedondeado();
        lblID = new javax.swing.JLabel();
        panelRedondeado7 = new OtrasClases.PanelRedondeado();
        jPanel9 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        panelRedondeado8 = new OtrasClases.PanelRedondeado();
        jPanel10 = new javax.swing.JPanel();
        txtNombres = new OtrasClases.JtextFieldPersonalizado();
        txtApellidos = new OtrasClases.JtextFieldPersonalizado();
        txtTelefono = new OtrasClases.JtextFieldPersonalizado();
        cmbGenero = new OtrasClases.Combobox();
        txtCorreo = new OtrasClases.JtextFieldPersonalizado();
        dcNacimiento = new rojeru_san.componentes.RSDateChooser();
        txtDUI = new OtrasClases.JtextFieldPersonalizado();
        txtDireccion = new OtrasClases.JtextFieldPersonalizado();
        cmbEstadoCivil = new OtrasClases.Combobox();
        panelRedondeado9 = new OtrasClases.PanelRedondeado();
        btnIngresar = new OtrasClases.BotonPersonalizado();
        btnActualizar = new OtrasClases.BotonPersonalizado();
        btnEliminar = new OtrasClases.BotonPersonalizado();
        btnLimpiarCampos = new OtrasClases.BotonPersonalizado();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel4.setPreferredSize(new java.awt.Dimension(1134, 75));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 48));
        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 5));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 53 (1).png"))); // NOI18N
        jPanel2.add(jLabel1);

        txtBuscar.setBackground(new java.awt.Color(200, 240, 239));
        txtBuscar.setForeground(new java.awt.Color(47, 186, 181));
        txtBuscar.setPreferredSize(new java.awt.Dimension(900, 35));
        jPanel2.add(txtBuscar);

        jPanel4.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel5.setPreferredSize(new java.awt.Dimension(1134, 30));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 27, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel6, java.awt.BorderLayout.LINE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 27, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel7, java.awt.BorderLayout.LINE_END);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(null);

        lblVerResponsables.setForeground(new java.awt.Color(47, 186, 181));
        lblVerResponsables.setText("Ver responsables");
        lblVerResponsables.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblVerResponsables.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblVerResponsables.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblVerResponsablesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblVerResponsablesMouseExited(evt);
            }
        });
        jPanel8.add(lblVerResponsables);
        lblVerResponsables.setBounds(0, 0, 87, 27);

        lblVerListaPacientes.setForeground(new java.awt.Color(47, 186, 181));
        lblVerListaPacientes.setText("Ver lista de pacientes");
        lblVerListaPacientes.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblVerListaPacientes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblVerListaPacientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblVerListaPacientesMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblVerListaPacientesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblVerListaPacientesMouseExited(evt);
            }
        });
        jPanel8.add(lblVerListaPacientes);
        lblVerListaPacientes.setBounds(770, 0, 170, 27);

        jLabel2.setForeground(new java.awt.Color(47, 186, 181));
        jLabel2.setText("Generar reportes");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel8.add(jLabel2);
        jLabel2.setBounds(460, 0, 140, 15);

        jPanel5.add(jPanel8, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 50, 0));

        panelRedondeado1.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(400, 590));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new java.awt.BorderLayout());

        panelRedondeado3.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado3.setPreferredSize(new java.awt.Dimension(400, 200));
        panelRedondeado3.setRoundTopLeft(50);
        panelRedondeado3.setRoundTopRight(50);
        panelRedondeado3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 70, 10));

        fotoPac.setGradientColor1(new java.awt.Color(47, 186, 181));
        fotoPac.setGradientColor2(new java.awt.Color(200, 240, 239));
        fotoPac.setPreferredSize(new java.awt.Dimension(140, 140));
        panelRedondeado3.add(fotoPac);

        btnBuscarFoto.setBackground(new java.awt.Color(136, 201, 199));
        btnBuscarFoto.setBorder(null);
        btnBuscarFoto.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarFoto.setText("Buscar foto");
        btnBuscarFoto.setBorderColor(new java.awt.Color(136, 201, 199));
        btnBuscarFoto.setColor(new java.awt.Color(136, 201, 199));
        btnBuscarFoto.setColorClick(new java.awt.Color(47, 186, 181));
        btnBuscarFoto.setColorOver(new java.awt.Color(47, 186, 181));
        btnBuscarFoto.setPreferredSize(new java.awt.Dimension(150, 35));
        btnBuscarFoto.setRadius(15);
        btnBuscarFoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarFotoActionPerformed(evt);
            }
        });
        panelRedondeado3.add(btnBuscarFoto);

        panelRedondeado1.add(panelRedondeado3, java.awt.BorderLayout.PAGE_START);

        panelRedondeado4.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado4.setRoundBottomLeft(50);
        panelRedondeado4.setRoundBottomRight(50);
        panelRedondeado4.setLayout(null);

        lblNombres.setForeground(new java.awt.Color(0, 0, 0));
        lblNombres.setText("Nombres:");
        lblNombres.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblNombres);
        lblNombres.setBounds(50, 20, 300, 15);

        lblApellidos.setForeground(new java.awt.Color(0, 0, 0));
        lblApellidos.setText("Apellidos:");
        lblApellidos.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblApellidos);
        lblApellidos.setBounds(50, 60, 300, 15);

        lblTelefono.setForeground(new java.awt.Color(0, 0, 0));
        lblTelefono.setText("Teléfono:");
        lblTelefono.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblTelefono);
        lblTelefono.setBounds(50, 100, 300, 15);

        lblGenero.setForeground(new java.awt.Color(0, 0, 0));
        lblGenero.setText("Género:");
        lblGenero.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblGenero);
        lblGenero.setBounds(50, 140, 300, 15);

        lblCorreo.setForeground(new java.awt.Color(0, 0, 0));
        lblCorreo.setText("Correo:");
        lblCorreo.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblCorreo);
        lblCorreo.setBounds(50, 180, 300, 15);

        lblDUI.setForeground(new java.awt.Color(0, 0, 0));
        lblDUI.setText("DUI:");
        lblDUI.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblDUI);
        lblDUI.setBounds(50, 220, 300, 15);

        lblDireccion.setForeground(new java.awt.Color(0, 0, 0));
        lblDireccion.setText("DIrección:");
        lblDireccion.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblDireccion);
        lblDireccion.setBounds(50, 260, 300, 15);

        lblEstadoCivil.setForeground(new java.awt.Color(0, 0, 0));
        lblEstadoCivil.setText("Estado civil:");
        lblEstadoCivil.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblEstadoCivil);
        lblEstadoCivil.setBounds(50, 300, 300, 15);

        lblNacimiento.setForeground(new java.awt.Color(0, 0, 0));
        lblNacimiento.setText("Nacimiento:");
        lblNacimiento.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado4.add(lblNacimiento);
        lblNacimiento.setBounds(50, 340, 300, 15);

        panelRedondeado1.add(panelRedondeado4, java.awt.BorderLayout.CENTER);

        jPanel3.add(panelRedondeado1);

        panelRedondeado2.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(485, 590));
        panelRedondeado2.setRoundBottomLeft(50);
        panelRedondeado2.setRoundBottomRight(50);
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setRoundTopRight(50);
        panelRedondeado2.setLayout(new java.awt.BorderLayout());

        panelRedondeado5.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado5.setPreferredSize(new java.awt.Dimension(485, 40));
        panelRedondeado5.setRoundTopLeft(50);
        panelRedondeado5.setRoundTopRight(50);
        panelRedondeado5.setLayout(new java.awt.BorderLayout());

        panelRedondeado6.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado6.setPreferredSize(new java.awt.Dimension(85, 40));
        panelRedondeado6.setRoundTopLeft(50);
        panelRedondeado6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 10));

        lblID.setForeground(new java.awt.Color(47, 186, 181));
        lblID.setText("1");
        panelRedondeado6.add(lblID);

        panelRedondeado5.add(panelRedondeado6, java.awt.BorderLayout.LINE_START);

        panelRedondeado2.add(panelRedondeado5, java.awt.BorderLayout.PAGE_START);

        panelRedondeado7.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado7.setRoundBottomLeft(50);
        panelRedondeado7.setRoundBottomRight(50);
        panelRedondeado7.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(224, 244, 243));
        jPanel9.setPreferredSize(new java.awt.Dimension(485, 25));

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Información personal");
        jPanel9.add(jLabel3);

        panelRedondeado7.add(jPanel9, java.awt.BorderLayout.PAGE_START);

        panelRedondeado8.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado8.setRoundBottomLeft(50);
        panelRedondeado8.setRoundBottomRight(50);
        panelRedondeado8.setLayout(new java.awt.BorderLayout());

        jPanel10.setBackground(new java.awt.Color(224, 244, 243));
        jPanel10.setPreferredSize(new java.awt.Dimension(485, 405));
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 18));

        txtNombres.setBackground(new java.awt.Color(200, 240, 239));
        txtNombres.setForeground(new java.awt.Color(47, 186, 181));
        txtNombres.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel10.add(txtNombres);

        txtApellidos.setBackground(new java.awt.Color(200, 240, 239));
        txtApellidos.setForeground(new java.awt.Color(47, 186, 181));
        txtApellidos.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel10.add(txtApellidos);

        txtTelefono.setBackground(new java.awt.Color(200, 240, 239));
        txtTelefono.setForeground(new java.awt.Color(47, 186, 181));
        txtTelefono.setPreferredSize(new java.awt.Dimension(213, 38));
        jPanel10.add(txtTelefono);

        cmbGenero.setBackground(new java.awt.Color(200, 240, 239));
        cmbGenero.setForeground(new java.awt.Color(47, 186, 181));
        cmbGenero.setLabeText("");
        cmbGenero.setPreferredSize(new java.awt.Dimension(200, 35));
        cmbGenero.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbGeneroItemStateChanged(evt);
            }
        });
        jPanel10.add(cmbGenero);

        txtCorreo.setBackground(new java.awt.Color(200, 240, 239));
        txtCorreo.setForeground(new java.awt.Color(47, 186, 181));
        txtCorreo.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel10.add(txtCorreo);

        dcNacimiento.setForeground(new java.awt.Color(47, 186, 181));
        dcNacimiento.setColorBackground(new java.awt.Color(136, 201, 199));
        dcNacimiento.setColorForeground(new java.awt.Color(47, 186, 181));
        dcNacimiento.setPlaceholder("Fecha de nacimiento");
        dcNacimiento.setPreferredSize(new java.awt.Dimension(213, 38));
        jPanel10.add(dcNacimiento);

        txtDUI.setBackground(new java.awt.Color(200, 240, 239));
        txtDUI.setForeground(new java.awt.Color(47, 186, 181));
        txtDUI.setPreferredSize(new java.awt.Dimension(200, 38));
        jPanel10.add(txtDUI);

        txtDireccion.setBackground(new java.awt.Color(200, 240, 239));
        txtDireccion.setForeground(new java.awt.Color(47, 186, 181));
        txtDireccion.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel10.add(txtDireccion);

        cmbEstadoCivil.setBackground(new java.awt.Color(200, 240, 239));
        cmbEstadoCivil.setForeground(new java.awt.Color(47, 186, 181));
        cmbEstadoCivil.setLabeText("");
        cmbEstadoCivil.setName(""); // NOI18N
        cmbEstadoCivil.setPreferredSize(new java.awt.Dimension(425, 35));
        cmbEstadoCivil.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEstadoCivilItemStateChanged(evt);
            }
        });
        jPanel10.add(cmbEstadoCivil);

        panelRedondeado8.add(jPanel10, java.awt.BorderLayout.PAGE_START);

        panelRedondeado9.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado9.setMaximumSize(new java.awt.Dimension(675, 65));
        panelRedondeado9.setPreferredSize(new java.awt.Dimension(675, 65));
        panelRedondeado9.setRoundBottomLeft(50);
        panelRedondeado9.setRoundBottomRight(50);
        panelRedondeado9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 15, 10));

        btnIngresar.setBackground(new java.awt.Color(136, 201, 199));
        btnIngresar.setBorder(null);
        btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        btnIngresar.setText("Ingresar");
        btnIngresar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnIngresar.setColor(new java.awt.Color(136, 201, 199));
        btnIngresar.setColorClick(new java.awt.Color(47, 186, 181));
        btnIngresar.setColorOver(new java.awt.Color(47, 186, 181));
        btnIngresar.setPreferredSize(new java.awt.Dimension(150, 35));
        btnIngresar.setRadius(15);
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        panelRedondeado9.add(btnIngresar);

        btnActualizar.setBackground(new java.awt.Color(136, 201, 199));
        btnActualizar.setBorder(null);
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("Actualizar");
        btnActualizar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnActualizar.setColor(new java.awt.Color(136, 201, 199));
        btnActualizar.setColorClick(new java.awt.Color(47, 186, 181));
        btnActualizar.setColorOver(new java.awt.Color(47, 186, 181));
        btnActualizar.setPreferredSize(new java.awt.Dimension(150, 35));
        btnActualizar.setRadius(15);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        panelRedondeado9.add(btnActualizar);

        btnEliminar.setBackground(new java.awt.Color(136, 201, 199));
        btnEliminar.setBorder(null);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnEliminar.setColor(new java.awt.Color(136, 201, 199));
        btnEliminar.setColorClick(new java.awt.Color(47, 186, 181));
        btnEliminar.setColorOver(new java.awt.Color(47, 186, 181));
        btnEliminar.setPreferredSize(new java.awt.Dimension(150, 35));
        btnEliminar.setRadius(15);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        panelRedondeado9.add(btnEliminar);

        btnLimpiarCampos.setBackground(new java.awt.Color(136, 201, 199));
        btnLimpiarCampos.setBorder(null);
        btnLimpiarCampos.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarCampos.setText("Limpiar campos");
        btnLimpiarCampos.setBorderColor(new java.awt.Color(136, 201, 199));
        btnLimpiarCampos.setColor(new java.awt.Color(136, 201, 199));
        btnLimpiarCampos.setColorClick(new java.awt.Color(47, 186, 181));
        btnLimpiarCampos.setColorOver(new java.awt.Color(47, 186, 181));
        btnLimpiarCampos.setPreferredSize(new java.awt.Dimension(150, 35));
        btnLimpiarCampos.setRadius(15);
        btnLimpiarCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarCamposActionPerformed(evt);
            }
        });
        panelRedondeado9.add(btnLimpiarCampos);

        panelRedondeado8.add(panelRedondeado9, java.awt.BorderLayout.CENTER);

        panelRedondeado7.add(panelRedondeado8, java.awt.BorderLayout.CENTER);

        panelRedondeado2.add(panelRedondeado7, java.awt.BorderLayout.CENTER);

        jPanel3.add(panelRedondeado2);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void lblVerResponsablesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerResponsablesMouseEntered
        // TODO add your handling code here:
         Font font = lblVerResponsables.getFont();
               Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
               attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
               lblVerResponsables.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_lblVerResponsablesMouseEntered

    private void lblVerResponsablesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerResponsablesMouseExited
        // TODO add your handling code here:
        Font font = lblVerResponsables.getFont();
                Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
                attributes.put(TextAttribute.UNDERLINE, -1);
                lblVerResponsables.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_lblVerResponsablesMouseExited

    private void lblVerListaPacientesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerListaPacientesMouseEntered
        // TODO add your handling code here:
         Font font = lblVerListaPacientes.getFont();
               Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
               attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
               lblVerListaPacientes.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_lblVerListaPacientesMouseEntered

    private void lblVerListaPacientesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerListaPacientesMouseExited
        // TODO add your handling code here:
        Font font = lblVerListaPacientes.getFont();
                Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
                attributes.put(TextAttribute.UNDERLINE, -1);
                lblVerListaPacientes.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_lblVerListaPacientesMouseExited

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        // TODO add your handling code here:
        guardarPaciente();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        ActualizarPacientes();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        EliminarPaciente();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarCamposActionPerformed
        // TODO add your handling code here:
        LimpiarCampos();
    }//GEN-LAST:event_btnLimpiarCamposActionPerformed

    private void lblVerListaPacientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerListaPacientesMouseClicked
        // TODO add your handling code here:
        FrmPaciente pac = new FrmPaciente();
        pac.setVisible(true);
    }//GEN-LAST:event_lblVerListaPacientesMouseClicked

    private void btnBuscarFotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarFotoActionPerformed
        // TODO add your handling code here:
        CPaciente paciente = new CPaciente();
        FrmPrincipal principal = new FrmPrincipal();
        JnaFileChooser fc = new JnaFileChooser();
        fc.setTitle("Buscar imagen");
        FileNameExtensionFilter fil = new FileNameExtensionFilter("JPG, PNG & GIF", "jpg", "png", "gif");
        fc.setMode(JnaFileChooser.Mode.Files);
        fc.setDefaultFileName("JPG, PNG & GIF");
        if (fc.showOpenDialog(principal)) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            Image image = (new ImageIcon(fc.getSelectedFile().toString()).getImage());
            fotoPac.setImage(new javax.swing.ImageIcon(image));
            try {
                File rutapath = new File(ruta);
                icono = new byte[(int) rutapath.length()];
                InputStream input = new FileInputStream(rutapath);
                input.read(icono);
                paciente.setFoto(icono);
            } catch (Exception e) {
                paciente.setFoto(null);
            }

        }
    }//GEN-LAST:event_btnBuscarFotoActionPerformed

    private void cmbGeneroItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbGeneroItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbGenero.getSelectedIndex();
            if (pos == 0) {
                genero = 0;
            } else {
                int dim = myArrayList1.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        genero = (int) myArrayList1.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbGeneroItemStateChanged

    private void cmbEstadoCivilItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEstadoCivilItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEstadoCivil.getSelectedIndex();
            if (pos == 0) {
                estado_civil = 0;
            } else {
                int dim = myArrayList2.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        estado_civil = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEstadoCivilItemStateChanged

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        // TODO add your handling code here:
//        if (txtNombres.getText().trim().isEmpty()) {
//            try {
//            // TODO add your handling code here:
//            JasperReport reporte = null;
//            String path = "src/Reportes/RPacientes.jasper";
//
//            Map parametro = new HashMap();
//
//            reporte = (JasperReport) JRLoader.loadObjectFromFile(path);
//
//            JasperPrint jprint = JasperFillManager.fillReport(reporte, parametro, CConexion.getConnectionController());
//            JasperViewer view = new JasperViewer(jprint, false);
//            view.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
//
//            view.setVisible(true);
//
//        } catch (JRException ex) {
//            Logger.getLogger(PPacientes.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        }else{
//            try {
//            // TODO add your handling code here:
//            JasperReport reporte = null;
//            String path = "src/Reportes/RPacientes.jasper";
//
//            Map parametro = new HashMap();
//            parametro.put("Nombre", txtNombres.getText());
//
//            reporte = (JasperReport) JRLoader.loadObjectFromFile(path);
//
//            JasperPrint jprint = JasperFillManager.fillReport(reporte, parametro, CConexion.getConnectionController());
//            JasperViewer view = new JasperViewer(jprint, false);
//            view.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
//
//            view.setVisible(true);
//
//        } catch (JRException ex) {
//            Logger.getLogger(PPacientes.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        }
    }//GEN-LAST:event_jLabel2MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static OtrasClases.BotonPersonalizado btnActualizar;
    public static OtrasClases.BotonPersonalizado btnBuscarFoto;
    public static OtrasClases.BotonPersonalizado btnEliminar;
    public static OtrasClases.BotonPersonalizado btnIngresar;
    public static OtrasClases.BotonPersonalizado btnLimpiarCampos;
    public static OtrasClases.Combobox cmbEstadoCivil;
    public static OtrasClases.Combobox cmbGenero;
    public static rojeru_san.componentes.RSDateChooser dcNacimiento;
    public static OtrasClases.ImagenUsuario fotoPac;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    public static javax.swing.JLabel lblApellidos;
    public static javax.swing.JLabel lblCorreo;
    public static javax.swing.JLabel lblDUI;
    public static javax.swing.JLabel lblDireccion;
    public static javax.swing.JLabel lblEstadoCivil;
    public static javax.swing.JLabel lblGenero;
    public static javax.swing.JLabel lblID;
    public static javax.swing.JLabel lblNacimiento;
    public static javax.swing.JLabel lblNombres;
    public static javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblVerListaPacientes;
    private javax.swing.JLabel lblVerResponsables;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado2;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    private OtrasClases.PanelRedondeado panelRedondeado4;
    private OtrasClases.PanelRedondeado panelRedondeado5;
    private OtrasClases.PanelRedondeado panelRedondeado6;
    private OtrasClases.PanelRedondeado panelRedondeado7;
    private OtrasClases.PanelRedondeado panelRedondeado8;
    private OtrasClases.PanelRedondeado panelRedondeado9;
    public static OtrasClases.JtextFieldPersonalizado txtApellidos;
    private OtrasClases.JtextFieldPersonalizado txtBuscar;
    public static OtrasClases.JtextFieldPersonalizado txtCorreo;
    public static OtrasClases.JtextFieldPersonalizado txtDUI;
    public static OtrasClases.JtextFieldPersonalizado txtDireccion;
    public static OtrasClases.JtextFieldPersonalizado txtNombres;
    public static OtrasClases.JtextFieldPersonalizado txtTelefono;
    // End of variables declaration//GEN-END:variables
}
