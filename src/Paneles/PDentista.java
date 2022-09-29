/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.CEmpleado;
import Controlador.CValidacionesComunes;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.CambiaPanel;
import OtrasClases.Fuentes;
import OtrasClases.TextPrompt;
import Vista.FrmEmpleados;
import Vista.FrmPrimerUso;
import Vista.FrmPrincipal;
import java.awt.Dimension;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author alexm
 */
public class PDentista extends javax.swing.JPanel {

        Fuentes tipoFuente;
        int cargo=2;
        private List myArrayList;
        private int genero;
        private byte[] icono;
        DefaultComboBoxModel<String> modelocombo;
        private List myArrayList2;
        private int especialidad;
        DefaultComboBoxModel<String> modelocombo2;
        public int ultimoID;
    
    /**
     * Creates new form PDentista
     */
    public PDentista() {
        initComponents();
        fuentes();
        textPrompt();
        txtcambioTamanio.setText("Uhlelo");
        setJTexFieldChanged(txtcambioTamanio);
        txtcambioTamanio.setVisible(false);
        CargarComboGenero();
        CargarComboEspecialidad();
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        FrmEmpleados.formulario=true;
    }
    
    public PDentista(int tamanio){
        initComponents();
        fuentesPequenio();
        textPrompt();
        txtcambioTamanio.setText("Uhlelo2");
        setJTexFieldChanged(txtcambioTamanio);
        txtcambioTamanio.setVisible(false);
        CargarComboGenero();
        CargarComboEspecialidad();
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        FrmEmpleados.formulario=true;
    }
    
    private void setJTexFieldChanged(JTextField txt)
    {
        DocumentListener documentListener = new DocumentListener() {

        @Override
        public void changedUpdate(DocumentEvent documentEvent) {
            printIt(documentEvent);
        }

        @Override
        public void insertUpdate(DocumentEvent documentEvent) {
            printIt(documentEvent);
        }

        @Override
        public void removeUpdate(DocumentEvent documentEvent) {
            printIt(documentEvent);
        }
        };
        txt.getDocument().addDocumentListener(documentListener);

    }

    private void printIt(DocumentEvent documentEvent) {
        DocumentEvent.EventType type = documentEvent.getType();

        if (type.equals(DocumentEvent.EventType.CHANGE))
        {
            txtEjemploJTextFieldChanged();
        }
        else if (type.equals(DocumentEvent.EventType.INSERT))
        {
            txtEjemploJTextFieldChanged();
        }
        else if (type.equals(DocumentEvent.EventType.REMOVE))
        {
            txtEjemploJTextFieldChanged();
        }
    }

    private void txtEjemploJTextFieldChanged()
    {
        if (txtcambioTamanio.getText().equals("Uhlelo"))
        {
          TamanioPequenio();

        }else if (txtcambioTamanio.getText().equals("Uhlelo2"))
        {
            TamanioGrande();
        }
    }
    
    void fuentes(){
        tipoFuente = new Fuentes();
        txtBuscar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
        listaEmp.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
        lblNombreDentista.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 17));
        lblNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblTelefono.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblCorreo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblCargo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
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
        cmbEspecialidad.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnBuscarFoto.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));        
    }
    
    void fuentesPequenio(){
        tipoFuente = new Fuentes();
        txtBuscar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
        listaEmp.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
        lblNombreDentista.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 15));
        lblNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        lblApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        lblTelefono.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        lblGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        lblCorreo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        lblCargo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        lblID.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnIngresar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        btnActualizar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        btnEliminar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        btnLimpiarCampos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        txtNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        txtApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        txtDUI.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        txtCorreo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        txtTelefono.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        cmbGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        cmbEspecialidad.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        btnBuscarFoto.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));   
    }
    
    void textPrompt(){
        TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscar);
        TextPrompt ph3 = new TextPrompt("Nombres", txtNombres);
        TextPrompt ph4 = new TextPrompt("Apellidos", txtApellidos);
        TextPrompt ph5 = new TextPrompt("Teléfono", txtTelefono);
        TextPrompt ph6 = new TextPrompt("Correo", txtCorreo);
        TextPrompt ph7 = new TextPrompt("DUI", txtDUI);
    }
    
    void TamanioPequenio(){
        lblNombres.setBounds(30, 18, lblNombres.getWidth(), lblNombres.getHeight());
        lblApellidos.setBounds(30, lblApellidos.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblCargo.setBounds(30, lblCargo.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblCorreo.setBounds(30, lblCorreo.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblGenero.setBounds(30, lblGenero.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblTelefono.setBounds(30, lblTelefono.getY(), lblTelefono.getWidth(), lblTelefono.getHeight());
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 104.png")));
        jPanel2.setPreferredSize(new Dimension(966,40));
        txtBuscar.setPreferredSize(new Dimension(668,35));
        panelRedondeado1.setPreferredSize(new Dimension(284,458));
        panelRedondeado2.setPreferredSize(new Dimension(371,458));
        jPanel13.setPreferredSize(new Dimension(371,270));
        panelRedondeado6.setPreferredSize(new Dimension(371,40));
        panelRedondeado3.setPreferredSize(new Dimension(284,150));
        fotoDentista.setPreferredSize(new Dimension(100,100));
        btnBuscarFoto.setPreferredSize(new Dimension(130,30));
        btnIngresar.setPreferredSize(new Dimension(130,30));
        btnActualizar.setPreferredSize(new Dimension(130,30));
        btnEliminar.setPreferredSize(new Dimension(130,30));
        btnLimpiarCampos.setPreferredSize(new Dimension(130,30));
        txtNombres.setPreferredSize(new Dimension(334,32));
        txtApellidos.setPreferredSize(new Dimension(334,32));
        txtTelefono.setPreferredSize(new Dimension(162,32));
        cmbGenero.setPreferredSize(new Dimension(162,32));
        txtCorreo.setPreferredSize(new Dimension(334,32));
        cmbEspecialidad.setPreferredSize(new Dimension(162,32));
        txtDUI.setPreferredSize(new Dimension(162,32));
        panelRedondeado7.setPreferredSize(new Dimension(74,40));
        fuentesPequenio();
    }
    
    void TamanioGrande(){
        lblNombres.setBounds(50, 20, lblNombres.getWidth(), lblNombres.getHeight());
        lblApellidos.setBounds(50, lblApellidos.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblCargo.setBounds(50, lblCargo.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblCorreo.setBounds(50, lblCorreo.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblGenero.setBounds(50, lblGenero.getY(), lblNombres.getWidth(), lblNombres.getHeight());
        lblTelefono.setBounds(50, lblTelefono.getY(), lblTelefono.getWidth(), lblTelefono.getHeight());
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 104.png")));
        jPanel2.setPreferredSize(new Dimension(1134,60));
        txtBuscar.setPreferredSize(new Dimension(900,36));
        panelRedondeado1.setPreferredSize(new Dimension(400,500));
        panelRedondeado2.setPreferredSize(new Dimension(485,500));
        jPanel13.setPreferredSize(new Dimension(485,300));
        panelRedondeado6.setPreferredSize(new Dimension(485,40));
        panelRedondeado3.setPreferredSize(new Dimension(400,200));
        fotoDentista.setPreferredSize(new Dimension(140,140));
        btnBuscarFoto.setPreferredSize(new Dimension(150,35));
        btnIngresar.setPreferredSize(new Dimension(150,35));
        btnActualizar.setPreferredSize(new Dimension(150,35));
        btnEliminar.setPreferredSize(new Dimension(150,35));
        btnLimpiarCampos.setPreferredSize(new Dimension(150,35));
        txtNombres.setPreferredSize(new Dimension(425,38));
        txtApellidos.setPreferredSize(new Dimension(425,38));
        txtTelefono.setPreferredSize(new Dimension(213,38));
        cmbGenero.setPreferredSize(new Dimension(213,35));
        txtCorreo.setPreferredSize(new Dimension(425,38));
        cmbEspecialidad.setPreferredSize(new Dimension(213,35));
        txtDUI.setPreferredSize(new Dimension(213,38));
        panelRedondeado7.setPreferredSize(new Dimension(85,100));
        fuentes();
    }
    
    /**
      * is a void method that resets text fields and combobox to a null value.
      */
     void limpiarCampos(){
         txtNombres.setText("");
         txtApellidos.setText("");
         txtTelefono.setText("");
         txtCorreo.setText("");
         txtDUI.setText("");
         cmbGenero.setSelectedIndex(0);
         cmbEspecialidad.setSelectedIndex(0);
         btnIngresar.setEnabled(true);
         btnBuscarFoto.setEnabled(true);
         btnActualizar.setEnabled(false);
         btnEliminar.setEnabled(false);
     }
     
     /**
      * is a void method that enable every textfiel, combobox and buttoms
      */
     void ActivarControles(){
         txtNombres.setEnabled(true);
         txtApellidos.setEnabled(true);
         txtTelefono.setEnabled(true);
         txtCorreo.setEnabled(true);
         txtDUI.setEnabled(true);
         cmbGenero.setEnabled(true);
         cmbEspecialidad.setEnabled(true);
         btnIngresar.setEnabled(true);
         btnActualizar.setEnabled(false);
         btnEliminar.setEnabled(false);
         btnBuscarFoto.setEnabled(true);
     }
     
     /**
      * Is a void method that loads gender into a combobox to select the required data 
      */
      void CargarComboGenero(){
       CEmpleado empleado = new CEmpleado();
        myArrayList = new ArrayList();
        try {
            ResultSet rs = empleado.cargarGeneroResultSet();
            if (rs.next()) {
                modelocombo = new DefaultComboBoxModel<>();
                modelocombo.addElement("Elija una opción");
                do {
                    myArrayList.add(rs.getInt("id_genero"));
                    modelocombo.addElement(rs.getString("genero"));
                    cmbGenero.setModel(modelocombo);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
      
      /**
       * Is a void method that loads specialities into a combobox to select the required data 
       */
     void CargarComboEspecialidad(){
       CEmpleado empleado = new CEmpleado();
        myArrayList2 = new ArrayList();
        try {
            ResultSet rs = empleado.cargarEspeciaResultSet();
            if (rs.next()) {
                modelocombo2 = new DefaultComboBoxModel<>();
                modelocombo2.addElement("Elija una opción");
                do {
                    myArrayList2.add(rs.getInt("id_especialidad"));
                    modelocombo2.addElement(rs.getString("especialidad"));
                    cmbEspecialidad.setModel(modelocombo2);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    } 
    
    /**
     * Is a void method that loads the last id inserted in table employees
     */
    void obtenerUltimoIDIngresado(){
        CEmpleado empleado = new CEmpleado();
        try{
            ResultSet rs = empleado.obtenerUltimoIDResultSet();
        if (rs.next()) {
            ultimoID=rs.getInt("id_empleado");
        }
         }catch(SQLException e){
        }
    }
     
    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table employees.
     */ 
    void guardarDentista(){
        CEmpleado empleado = new CEmpleado();
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
        if (txtNombres.getText().isEmpty()||txtApellidos.getText().isEmpty()||txtCorreo.getText().isEmpty()||txtDUI.getText().isEmpty()||cmbGenero.getSelectedIndex()==0||cmbEspecialidad.getSelectedIndex()==0||icono==null) {
            NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Existen campos vacíos favor llenar todos los campos.");
                 error.setVisible(true);
                
        }else if(CValidacionesComunes.ValidarEmail(txtCorreo.getText())==false||CValidacionesComunes.ValidarTelefono(txtTelefono.getText())==false||CValidacionesComunes.ValidarNombresApellidos(txtNombres.getText())==false){
                    NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Verificar formato de los campos ingresados.");
                 error.setVisible(true);
                }
        else{
            empleado.setNombres_emp(txtNombres.getText());
            empleado.setApellidos_emp(txtApellidos.getText());
            empleado.setTelefono_emp(txtTelefono.getText());
            empleado.setDUI_emp(txtDUI.getText());
            empleado.setCorreo_emp(txtCorreo.getText());
            empleado.setGenero_emp(genero);
            empleado.setCargo_emp(cargo);
            empleado.setFoto_emp(icono);
            boolean respuesta1=empleado.registrarDentistaController();
            obtenerUltimoIDIngresado();
            empleado.setId_emp(ultimoID);
            empleado.setEspecialidad(especialidad);
            boolean respuesta2=empleado.registrarDetalleDentistaController();
            if (respuesta1==true && respuesta2==true) {
                limpiarCampos();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Empleado registrado con éxito.");
                correcta.setVisible(true);
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al registrar el empleado, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
    
    /**
     * is a void method where the selected data row update determinated fields or the entire row in the table employees.
     */
    void actualizarDentista(){
        CEmpleado empleado = new CEmpleado();
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
        if (txtNombres.getText().isEmpty()||txtApellidos.getText().isEmpty()||txtCorreo.getText().isEmpty()||txtDUI.getText().isEmpty()||cmbGenero.getSelectedIndex()==0||cmbEspecialidad.getSelectedIndex()==0) {
            NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Existen campos vacíos favor llenar todos los campos.");
                 error.setVisible(true);
        }else if(CValidacionesComunes.ValidarEmail(txtCorreo.getText())==false||CValidacionesComunes.ValidarTelefono(txtTelefono.getText())==false||CValidacionesComunes.ValidarNombresApellidos(txtNombres.getText())==false ||CValidacionesComunes.ValidarNombresApellidos(txtApellidos.getText())==false){
                    NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Verificar formato de los campos ingresados.");
                 error.setVisible(true);
                }
        else{
            empleado.setNombres_emp(txtNombres.getText());
            empleado.setApellidos_emp(txtApellidos.getText());
            empleado.setTelefono_emp(txtTelefono.getText());
            empleado.setDUI_emp(txtDUI.getText());
            empleado.setCorreo_emp(txtCorreo.getText());
            empleado.setGenero_emp(genero);
            empleado.setCargo_emp(cargo);
            empleado.setFoto_emp(FrmEmpleados.icono);
            empleado.setId_emp(Integer.parseInt(lblID.getText()));
            boolean respuesta1 = empleado.ActualizarDentistaController();
            empleado.setEspecialidad(especialidad);
            boolean respuesta2= empleado.ActualizarDetalleDentistaController();
            if (respuesta1==true && respuesta2==true) {
               limpiarCampos();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Empleado actualizado con éxito.");
                correcta.setVisible(true);            
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al actualizar el empleado, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
    
    /**
     * is a void method that delete a record row from table employees by selecting the id
     */
    void EliminarDentista(){
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
        CEmpleado empleado = new CEmpleado();
        empleado.setId_emp(Integer.parseInt(lblID.getText()));
        boolean respuesta1= empleado.EliminarDetalleDentistaController();
        if (respuesta1==true) {
           boolean respuesta2= empleado.EliminarDentistaController();
            if (respuesta2==true) {
                limpiarCampos();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Empleado eliminado con éxito.");
                correcta.setVisible(true);  
                ActivarControles();
            }
            
        }else{
            NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al eliminar el empleado, favor consultar datos.");
                 error.setVisible(true);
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

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtcambioTamanio = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtBuscar = new OtrasClases.JtextFieldPersonalizado();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        listaEmp = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        fotoDentista = new OtrasClases.ImagenUsuario();
        btnBuscarFoto = new OtrasClases.BotonPersonalizado();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        jPanel11 = new javax.swing.JPanel();
        lblNombreDentista = new javax.swing.JLabel();
        panelRedondeado5 = new OtrasClases.PanelRedondeado();
        lblNombres = new javax.swing.JLabel();
        lblApellidos = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        lblGenero = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        lblCargo = new javax.swing.JLabel();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        panelRedondeado6 = new OtrasClases.PanelRedondeado();
        panelRedondeado7 = new OtrasClases.PanelRedondeado();
        lblID = new javax.swing.JLabel();
        panelRedondeado8 = new OtrasClases.PanelRedondeado();
        jPanel12 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        panelRedondeado9 = new OtrasClases.PanelRedondeado();
        jPanel13 = new javax.swing.JPanel();
        txtNombres = new OtrasClases.JtextFieldPersonalizado();
        txtApellidos = new OtrasClases.JtextFieldPersonalizado();
        txtTelefono = new OtrasClases.JtextFieldPersonalizado();
        cmbGenero = new OtrasClases.Combobox();
        txtCorreo = new OtrasClases.JtextFieldPersonalizado();
        cmbEspecialidad = new OtrasClases.Combobox();
        txtDUI = new OtrasClases.JtextFieldPersonalizado();
        panelRedondeado10 = new OtrasClases.PanelRedondeado();
        btnIngresar = new OtrasClases.BotonPersonalizado();
        btnActualizar = new OtrasClases.BotonPersonalizado();
        btnEliminar = new OtrasClases.BotonPersonalizado();
        btnLimpiarCampos = new OtrasClases.BotonPersonalizado();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 60));
        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 15, 15));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flechaAtras.png"))); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel1);

        txtcambioTamanio.setText("jTextField1");
        jPanel2.add(txtcambioTamanio);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(1134, 50));
        jPanel4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 53 (1).png"))); // NOI18N
        jPanel4.add(jLabel2);

        txtBuscar.setBackground(new java.awt.Color(200, 240, 239));
        txtBuscar.setForeground(new java.awt.Color(47, 186, 181));
        txtBuscar.setPreferredSize(new java.awt.Dimension(900, 36));
        jPanel4.add(txtBuscar);

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(1134, 40));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel7, java.awt.BorderLayout.LINE_START);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new java.awt.BorderLayout());

        listaEmp.setForeground(new java.awt.Color(47, 186, 181));
        listaEmp.setText("Ver lista de dentistas");
        listaEmp.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        listaEmp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listaEmpMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                listaEmpMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                listaEmpMouseExited(evt);
            }
        });
        jPanel9.add(listaEmp, java.awt.BorderLayout.EAST);

        jPanel6.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel6, java.awt.BorderLayout.PAGE_START);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 50, 5));

        panelRedondeado1.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(400, 500));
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

        fotoDentista.setGradientColor1(new java.awt.Color(47, 186, 181));
        fotoDentista.setGradientColor2(new java.awt.Color(200, 240, 239));
        fotoDentista.setPreferredSize(new java.awt.Dimension(140, 140));
        panelRedondeado3.add(fotoDentista);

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
        panelRedondeado4.setLayout(new java.awt.BorderLayout());

        jPanel11.setBackground(new java.awt.Color(224, 244, 243));
        jPanel11.setPreferredSize(new java.awt.Dimension(113, 40));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        lblNombreDentista.setForeground(new java.awt.Color(0, 0, 0));
        lblNombreDentista.setText("Nombre del dentista");
        jPanel11.add(lblNombreDentista);

        panelRedondeado4.add(jPanel11, java.awt.BorderLayout.PAGE_START);

        panelRedondeado5.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado5.setRoundBottomLeft(50);
        panelRedondeado5.setRoundBottomRight(50);
        panelRedondeado5.setLayout(null);

        lblNombres.setForeground(new java.awt.Color(0, 0, 0));
        lblNombres.setText("Nombres:");
        lblNombres.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado5.add(lblNombres);
        lblNombres.setBounds(50, 20, 300, 15);

        lblApellidos.setForeground(new java.awt.Color(0, 0, 0));
        lblApellidos.setText("Apellidos:");
        lblApellidos.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado5.add(lblApellidos);
        lblApellidos.setBounds(50, 60, 300, 15);

        lblTelefono.setForeground(new java.awt.Color(0, 0, 0));
        lblTelefono.setText("Teléfono:");
        lblTelefono.setMaximumSize(new java.awt.Dimension(300, 15));
        lblTelefono.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado5.add(lblTelefono);
        lblTelefono.setBounds(50, 100, 300, 15);

        lblGenero.setForeground(new java.awt.Color(0, 0, 0));
        lblGenero.setText("Género:");
        lblGenero.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado5.add(lblGenero);
        lblGenero.setBounds(50, 140, 300, 15);

        lblCorreo.setForeground(new java.awt.Color(0, 0, 0));
        lblCorreo.setText("Correo:");
        lblCorreo.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado5.add(lblCorreo);
        lblCorreo.setBounds(50, 180, 300, 15);

        lblCargo.setForeground(new java.awt.Color(0, 0, 0));
        lblCargo.setText("Cargo:");
        lblCargo.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblCargo.setPreferredSize(new java.awt.Dimension(300, 15));
        panelRedondeado5.add(lblCargo);
        lblCargo.setBounds(50, 220, 300, 30);

        panelRedondeado4.add(panelRedondeado5, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(panelRedondeado4, java.awt.BorderLayout.CENTER);

        jPanel10.add(panelRedondeado1);

        panelRedondeado2.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(485, 500));
        panelRedondeado2.setRoundBottomLeft(50);
        panelRedondeado2.setRoundBottomRight(50);
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setRoundTopRight(50);
        panelRedondeado2.setLayout(new java.awt.BorderLayout());

        panelRedondeado6.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado6.setPreferredSize(new java.awt.Dimension(485, 40));
        panelRedondeado6.setRoundTopLeft(50);
        panelRedondeado6.setRoundTopRight(50);
        panelRedondeado6.setLayout(new java.awt.BorderLayout());

        panelRedondeado7.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado7.setPreferredSize(new java.awt.Dimension(85, 100));
        panelRedondeado7.setRoundTopLeft(50);
        panelRedondeado7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 10));

        lblID.setForeground(new java.awt.Color(47, 186, 181));
        lblID.setText("1");
        panelRedondeado7.add(lblID);

        panelRedondeado6.add(panelRedondeado7, java.awt.BorderLayout.WEST);

        panelRedondeado2.add(panelRedondeado6, java.awt.BorderLayout.PAGE_START);

        panelRedondeado8.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado8.setRoundBottomLeft(50);
        panelRedondeado8.setRoundBottomRight(50);
        panelRedondeado8.setLayout(new java.awt.BorderLayout());

        jPanel12.setBackground(new java.awt.Color(224, 244, 243));
        jPanel12.setPreferredSize(new java.awt.Dimension(485, 46));
        jPanel12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Información personal");
        jPanel12.add(jLabel3);

        panelRedondeado8.add(jPanel12, java.awt.BorderLayout.PAGE_START);

        panelRedondeado9.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado9.setRoundBottomLeft(50);
        panelRedondeado9.setRoundBottomRight(50);
        panelRedondeado9.setLayout(new java.awt.BorderLayout());

        jPanel13.setBackground(new java.awt.Color(224, 244, 243));
        jPanel13.setPreferredSize(new java.awt.Dimension(485, 300));
        jPanel13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 20));

        txtNombres.setBackground(new java.awt.Color(200, 240, 239));
        txtNombres.setForeground(new java.awt.Color(47, 186, 181));
        txtNombres.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel13.add(txtNombres);

        txtApellidos.setBackground(new java.awt.Color(200, 240, 239));
        txtApellidos.setForeground(new java.awt.Color(47, 186, 181));
        txtApellidos.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel13.add(txtApellidos);

        txtTelefono.setBackground(new java.awt.Color(200, 240, 239));
        txtTelefono.setForeground(new java.awt.Color(47, 186, 181));
        txtTelefono.setPreferredSize(new java.awt.Dimension(213, 38));
        jPanel13.add(txtTelefono);

        cmbGenero.setBackground(new java.awt.Color(200, 240, 239));
        cmbGenero.setForeground(new java.awt.Color(47, 186, 181));
        cmbGenero.setLabeText("");
        cmbGenero.setPreferredSize(new java.awt.Dimension(200, 35));
        cmbGenero.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbGeneroItemStateChanged(evt);
            }
        });
        jPanel13.add(cmbGenero);

        txtCorreo.setBackground(new java.awt.Color(200, 240, 239));
        txtCorreo.setForeground(new java.awt.Color(47, 186, 181));
        txtCorreo.setPreferredSize(new java.awt.Dimension(425, 38));
        jPanel13.add(txtCorreo);

        cmbEspecialidad.setBackground(new java.awt.Color(200, 240, 239));
        cmbEspecialidad.setForeground(new java.awt.Color(47, 186, 181));
        cmbEspecialidad.setLabeText("");
        cmbEspecialidad.setPreferredSize(new java.awt.Dimension(200, 35));
        cmbEspecialidad.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEspecialidadItemStateChanged(evt);
            }
        });
        jPanel13.add(cmbEspecialidad);

        txtDUI.setBackground(new java.awt.Color(200, 240, 239));
        txtDUI.setForeground(new java.awt.Color(47, 186, 181));
        txtDUI.setPreferredSize(new java.awt.Dimension(213, 38));
        jPanel13.add(txtDUI);

        panelRedondeado9.add(jPanel13, java.awt.BorderLayout.PAGE_START);

        panelRedondeado10.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado10.setRoundBottomLeft(50);
        panelRedondeado10.setRoundBottomRight(50);
        panelRedondeado10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 15, 15));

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
        panelRedondeado10.add(btnIngresar);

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
        panelRedondeado10.add(btnActualizar);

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
        panelRedondeado10.add(btnEliminar);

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
        panelRedondeado10.add(btnLimpiarCampos);

        panelRedondeado9.add(panelRedondeado10, java.awt.BorderLayout.CENTER);

        panelRedondeado8.add(panelRedondeado9, java.awt.BorderLayout.CENTER);

        panelRedondeado2.add(panelRedondeado8, java.awt.BorderLayout.CENTER);

        jPanel10.add(panelRedondeado2);

        jPanel5.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        // TODO add your handling code here:
        System.out.println(txtcambioTamanio.getText());
        if (txtcambioTamanio.getText()=="Uhlelo")
        {
            new CambiaPanel(FrmPrincipal.ContenedorPaneles, new Paneles.PMenuEmpleados());
        }else{
            new CambiaPanel(FrmPrincipal.ContenedorPaneles, new Paneles.PMenuEmpleados(1));
        }
        
    }//GEN-LAST:event_jLabel1MouseClicked

    private void listaEmpMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listaEmpMouseEntered
        // TODO add your handling code here:
        Font font = listaEmp.getFont();
               Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
               attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
               listaEmp.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_listaEmpMouseEntered

    private void listaEmpMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listaEmpMouseExited
        // TODO add your handling code here:
         Font font = listaEmp.getFont();
                Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
                attributes.put(TextAttribute.UNDERLINE, -1);
                listaEmp.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_listaEmpMouseExited

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        // TODO add your handling code here:
        guardarDentista();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        actualizarDentista();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        EliminarDentista();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarCamposActionPerformed
        // TODO add your handling code here:
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarCamposActionPerformed

    private void cmbGeneroItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbGeneroItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbGenero.getSelectedIndex();
            if (pos == 0) {
                genero = 0;
            } else {
                int dim = myArrayList.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        genero = (int) myArrayList.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbGeneroItemStateChanged

    private void cmbEspecialidadItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEspecialidadItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEspecialidad.getSelectedIndex();
            if (pos == 0) {
                especialidad = 0;
            } else {
                int dim = myArrayList2.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        especialidad = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEspecialidadItemStateChanged

    private void btnBuscarFotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarFotoActionPerformed
        // TODO add your handling code here:
        CEmpleado empleado = new CEmpleado();
        JFileChooser fc= new JFileChooser();
        fc.setDialogTitle("Buscar imagen");
        FileNameExtensionFilter fil = new FileNameExtensionFilter("JPG, PNG & GIF", "jpg", "png", "gif");
        fc.setFileFilter(fil);
        if (fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            Image image=(new ImageIcon(fc.getSelectedFile().toString()).getImage());
            fotoDentista.setImage(new javax.swing.ImageIcon(image));
            try {
                File rutapath = new File(ruta);
                icono = new byte[(int) rutapath.length()];
                InputStream input = new FileInputStream(rutapath);
                input.read(icono);
                empleado.setFoto_emp(icono);
            } catch (Exception e) {
                empleado.setFoto_emp(null);
            }
        }
    }//GEN-LAST:event_btnBuscarFotoActionPerformed

    private void listaEmpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listaEmpMouseClicked
        // TODO add your handling code here:
        FrmEmpleados emp = new FrmEmpleados();
        emp.setVisible(true);
    }//GEN-LAST:event_listaEmpMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static OtrasClases.BotonPersonalizado btnActualizar;
    public static OtrasClases.BotonPersonalizado btnBuscarFoto;
    public static OtrasClases.BotonPersonalizado btnEliminar;
    public static OtrasClases.BotonPersonalizado btnIngresar;
    public static OtrasClases.BotonPersonalizado btnLimpiarCampos;
    public static OtrasClases.Combobox cmbEspecialidad;
    public static OtrasClases.Combobox cmbGenero;
    public static OtrasClases.ImagenUsuario fotoDentista;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    public static javax.swing.JLabel lblApellidos;
    public static javax.swing.JLabel lblCargo;
    public static javax.swing.JLabel lblCorreo;
    public static javax.swing.JLabel lblGenero;
    public static javax.swing.JLabel lblID;
    public static javax.swing.JLabel lblNombreDentista;
    public static javax.swing.JLabel lblNombres;
    public static javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel listaEmp;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado10;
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
    public static OtrasClases.JtextFieldPersonalizado txtNombres;
    public static OtrasClases.JtextFieldPersonalizado txtTelefono;
    public static javax.swing.JTextField txtcambioTamanio;
    // End of variables declaration//GEN-END:variables
}
