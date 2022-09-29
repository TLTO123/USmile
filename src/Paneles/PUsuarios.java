/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.CConexion;
import Controlador.CEmpresa;
import Controlador.CUsuario;
import Controlador.CValidacionesComunes;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.Fuentes;
import Vista.FrmEmpresa;
import Vista.FrmPrimerUso;
import Vista.FrmUsuario;
import java.awt.Image;
import java.awt.event.ItemEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import javax.swing.filechooser.FileNameExtensionFilter;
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
public class PUsuarios extends javax.swing.JPanel {
    
    Fuentes tipoFuente;
    private byte[] icono;
    private byte[] icono2;
    private List myArrayList1;
    private List myArrayList2;
    private List myArrayList3;
    private List myArrayList4;
    private int Empresa;
    private int EstadoUsuario;
    private int Empleado;
    private int TipoEmpresa;
    DefaultComboBoxModel<String> modelocombo1;
    DefaultComboBoxModel<String> modelocombo2;
    DefaultComboBoxModel<String> modelocombo3;
    DefaultComboBoxModel<String> modelocombo4;
    private int intentos=0;
     CValidacionesComunes validacion = new CValidacionesComunes();
    
    /**
     * Creates new form PUsuarios
     */
    public PUsuarios() {
        initComponents();
        fuentes();
        CargarComboEstadoUsuario();
        CargarComboEmpresa();
        CargarComboEmpleado();
        CargarComboTipoEmpresa();
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        btnActualizarC.setEnabled(false);
        btnEliminarC.setEnabled(false);
        txtClave.setEchoChar('•');
    }
    
    void fuentes(){
        tipoFuente=new Fuentes();
        jLabel1.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 17));
        jLabel2.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 17));
        lblID.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblIDC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtUsuario.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtClave.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbClinica.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbEstado.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbEmpleado.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbTipoEmpresa.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnBuscarImagen.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnGuardar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnCargarTabla.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnActualizar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnEliminar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnLimpiarCampos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnBuscarImagenC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnGuardarC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnCargarTablaC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnActualizarC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnEliminarC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnLimpiarCamposC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtNombreC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtNIT.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtRepresentante.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtNRC.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtDireccion.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel4.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel5.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel6.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel7.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel8.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel9.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel10.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel11.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel12.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel13.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel14.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
    }
    
    /**
     * is a void method that resets text fields and combobox to a null value.
     */
     void LimpiarCampos(){
        btnGuardar.setEnabled(true);
        btnActualizar.setEnabled(false);
        btnEliminar.setEnabled(false);
        txtUsuario.setText("");
        txtClave.setText("");
        cmbEmpleado.setSelectedIndex(0);
        cmbClinica.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        imagenUsuario1.setImage(null);
        txtUsuario.setEnabled(true);
        txtClave.setEnabled(true);
        cmbEmpleado.setEnabled(true);
        cmbClinica.setEnabled(true);
        cmbEstado.setEnabled(true);
        btnBuscarImagen.setEnabled(true);
        lblID.setText("0");
    }
    
     /**
      * is a void method that resets text fields and combobox to a null value.
      */
    void LimpiarCamposCL(){
        btnGuardarC.setEnabled(true);
        btnActualizarC.setEnabled(false);
        btnEliminarC.setEnabled(false);
        txtNombreC.setText("");
        txtNIT.setText("");
        txtRepresentante.setText("");
        txtNRC.setText("");
        txtDireccion.setText("");
        imagenUsuario2.setImage(null);
        cmbTipoEmpresa.setSelectedIndex(0);     
        txtNombreC.setEnabled(true);
        txtNIT.setEnabled(true);
        txtRepresentante.setEnabled(true);
        txtNRC.setEnabled(true);
        txtDireccion.setEnabled(true);
        btnBuscarImagenC.setEnabled(true);
        cmbTipoEmpresa.setEnabled(true);
        lblIDC.setText("0");
    }
    
    /**
     * Is a void method that loads company into a combobox to select the required data 
     */
    final void CargarComboEmpresa() {
        CUsuario objUsuario = new CUsuario();
        myArrayList2 = new ArrayList();
        try {
            ResultSet rs = objUsuario.CargarEmpresaResultSet();
            if (rs.next()) {
                modelocombo2 = new DefaultComboBoxModel<>();
                modelocombo2.addElement("Elija una opción");
                do {
                    myArrayList2.add(rs.getInt("id_empresa"));
                    modelocombo2.addElement(rs.getString("nombre_empresa"));
                    cmbClinica.setModel(modelocombo2);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }

    /**
     * Is a void method that loads employees into a combobox to select the required data 
     */
    final void CargarComboEmpleado() {
        CUsuario objUsuario = new CUsuario();
        myArrayList3 = new ArrayList();
        try {
            ResultSet rs = objUsuario.CargarEmpleadoResultSet();
            if (rs.next()) {
                modelocombo3 = new DefaultComboBoxModel<>();
                modelocombo3.addElement("Elija una opción");
                do {
                    myArrayList3.add(rs.getInt("id_empleado"));
                    modelocombo3.addElement(rs.getString("DUI_emp"));
                    cmbEmpleado.setModel(modelocombo3);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }

    /**
     * Is a void method that loads user states into a combobox to select the required data 
     */
    final void CargarComboEstadoUsuario() {
        CUsuario objUsuario = new CUsuario();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objUsuario.CargarEstadoUsuarioResultSet();
            if (rs.next()) {
                modelocombo1 = new DefaultComboBoxModel<>();
                modelocombo1.addElement("Elija una opción");
                do {
                    myArrayList1.add(rs.getInt("id_estado_u"));
                    modelocombo1.addElement(rs.getString("estado_u"));
                    cmbEstado.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * Is a void method that loads type of company into a combobox to select the required data 
     */
    final void CargarComboTipoEmpresa() {
        CEmpresa objempresa = new CEmpresa();
        myArrayList4 = new ArrayList();
        try {
            ResultSet rs = objempresa.CargarTipoEmpresaResultSet();
            if (rs.next()) {
                modelocombo4 = new DefaultComboBoxModel<>();
                modelocombo4.addElement("Elija una opción");
                do {
                    myArrayList4.add(rs.getInt("id_tipo_empresa"));
                    modelocombo4.addElement(rs.getString("tipo_empresa"));
                    cmbTipoEmpresa.setModel(modelocombo4);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    //CRUD USUARIO
    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table users.
     */
     void guardarUsuario(){
         FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
         if (txtUsuario.getText().trim().isEmpty()||txtClave.getText().trim().isEmpty()) {
             
             NotificacionError error = new NotificacionError(principal, true);
             error.CodigoError.setText("UH-E0025: ");
             error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
             error.setVisible(true);
        }else{
            CUsuario usuariocontroller = new CUsuario();
            usuariocontroller.setUsuario(txtUsuario.getText());
            usuariocontroller.setClave(validacion.ecnode( String.valueOf(txtClave.getPassword())));
            usuariocontroller.setIntentos(intentos);
            usuariocontroller.setEstadoUsuario(EstadoUsuario);
            usuariocontroller.setEmpresa(Empresa);
            usuariocontroller.setEmpleado(Empleado);
            usuariocontroller.setImagenUsuario(icono);
            boolean respuesta = usuariocontroller.registrarUsuarioControlller();
            if (respuesta==true) {
                LimpiarCampos();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Usuario registrado exitosamente.");
                correcta.setVisible(true);
            }else{
                NotificacionError error = new NotificacionError(principal, true);
            error.CodigoError.setText("UH-0035");
            error.texto.setText("No se pudo registar el usuario, favor verificar datos.");
            error.setVisible(true);
            }
        }
    }
     
     /**
      * is a void method where the selected data row update determinated fields or the entire row in the table users.
      */
     void actualizarUsuario(){
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
        CUsuario usuariocontroller = new CUsuario();
            usuariocontroller.setId_usuario(Integer.parseInt(lblID.getText()));
            usuariocontroller.setUsuario(txtUsuario.getText());
            usuariocontroller.setClave(validacion.ecnode(String.valueOf(txtClave.getPassword())));
            usuariocontroller.setIntentos(intentos);
            usuariocontroller.setEstadoUsuario(EstadoUsuario);
            usuariocontroller.setEmpresa(Empresa);
            usuariocontroller.setEmpleado(Empleado);
            usuariocontroller.setImagenUsuario(FrmUsuario.icono);
            boolean respuesta = usuariocontroller.ActualizarUsuarioController();
        if (respuesta==true) {
            LimpiarCampos();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Usuario actualizado exitosamente.");
                correcta.setVisible(true);
                btnActualizar.setEnabled(false);
                btnEliminar.setEnabled(false);
                btnGuardar.setEnabled(true);
                lblID.setText("0");
        }else{
            NotificacionError error = new NotificacionError(principal, true);
            error.CodigoError.setText("UH-0035");
            error.texto.setText("No se pudo actualizar el usuario, favor verificar datos.");
            error.setVisible(true);
        }
    }
     
     /**
      * is a void method that delete a record row from table users by selecting the id
      */
     void eliminarUsuario(){
         FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
         CUsuario usuario = new CUsuario();
         usuario.setId_usuario(Integer.parseInt(lblID.getText()));
         boolean respuesta= usuario.EliminarUsuarioController();
         if (respuesta==true) {
             LimpiarCampos();
             NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Usuario eliminado exitosamente.");
                correcta.setVisible(true);
                btnActualizar.setEnabled(false);
                btnEliminar.setEnabled(false);
                btnGuardar.setEnabled(true);
                lblID.setText("0");
         }else{
              NotificacionError error = new NotificacionError(principal, true);
            error.CodigoError.setText("UH-0036");
            error.texto.setText("No se pudo eliminar el usuario, favor verificar datos.");
            error.setVisible(true);
         }
     }

     //CRUD EMPRESA
     /**
      * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table company.
      */
    void guardarEmpresa(){
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
         if (txtNombreC.getText().trim().isEmpty()|| txtNIT.getText().trim().isEmpty() || txtRepresentante.getText().trim().isEmpty() || txtNRC.getText().trim().isEmpty() || txtDireccion.getText().trim().isEmpty()) {     
             NotificacionError error = new NotificacionError(principal, true);
             error.CodigoError.setText("UH-E0025: ");
             error.texto.setText("No se permiten campos vacíos, por favor llenar todos los campos. ");
             error.setVisible(true);
        }else{
            CEmpresa empresacontroller = new CEmpresa();
            empresacontroller.setNombreEmpresa(txtNombreC.getText());
            empresacontroller.setNIT(txtNIT.getText());
            empresacontroller.setRepresentante(txtRepresentante.getText());
            empresacontroller.setNRC(txtNRC.getText());
            empresacontroller.setDireccion(txtDireccion.getText());
            empresacontroller.setLogo(icono2);
            empresacontroller.setTipoEmpresa(TipoEmpresa);
            boolean respuesta = empresacontroller.registrarEmpresaControlller();
            if (respuesta==true) {
                LimpiarCamposCL();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Clinica registrada exitosamente.");
                correcta.setVisible(true);
            } else{
                NotificacionError error = new NotificacionError(principal, true);
                error.CodigoError.setText("UH-0035");
                error.texto.setText("No se pudo registar la empresa, por favor verificar datos.");
                error.setVisible(true);
            }
        }
    }

    /**
     * is a void method where the selected data row update determinated fields or the entire row in the table company.
     */
    void actualizarEmpresa(){
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
        CEmpresa empresacontroller = new CEmpresa();
        empresacontroller.setId_empresa(Integer.parseInt(lblIDC.getText()));
        empresacontroller.setNombreEmpresa(txtNombreC.getText());
        empresacontroller.setNIT(txtNIT.getText());
        empresacontroller.setRepresentante(txtRepresentante.getText());
        empresacontroller.setNRC(txtNRC.getText());
        empresacontroller.setDireccion(txtDireccion.getText());
        empresacontroller.setLogo(FrmEmpresa.icono);
        empresacontroller.setTipoEmpresa(TipoEmpresa);
            boolean respuesta = empresacontroller.ActualizarEmpresaController();
        if (respuesta==true) {
            LimpiarCamposCL();
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Clínica actualizada exitosamente.");
                correcta.setVisible(true);
                btnActualizar.setEnabled(false);
                btnEliminar.setEnabled(false);
                btnGuardar.setEnabled(true);
                lblID.setText("0");
        }else{
            NotificacionError error = new NotificacionError(principal, true);
            error.CodigoError.setText("UH-0035");
            error.texto.setText("No se pudo actualizar la empresa, por favor verificar datos.");
            error.setVisible(true);
        }
    }
    
    /**
     *  is a void method that delete a record row from table users by selecting the id
     */
    void eliminarEmpresa(){
         FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
         CEmpresa empresa = new CEmpresa();
         empresa.setId_empresa(Integer.parseInt(lblIDC.getText()));
         boolean respuesta= empresa.EliminarEmpresaController();
         if (respuesta==true) {
             LimpiarCamposCL();
             NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Empresa eliminada exitosamente.");
                correcta.setVisible(true);
                btnActualizar.setEnabled(false);
                btnEliminar.setEnabled(false);
                btnGuardar.setEnabled(true);
                lblID.setText("0");
         }else{
              NotificacionError error = new NotificacionError(principal, true);
            error.CodigoError.setText("UH-0036");
            error.texto.setText("No se pudo eliminar la empresa, por favor verificar datos.");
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
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        lblID = new javax.swing.JLabel();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        panelRedondeado5 = new OtrasClases.PanelRedondeado();
        imagenUsuario1 = new OtrasClases.ImagenUsuario();
        btnBuscarImagen = new OtrasClases.BotonPersonalizado();
        jPanel8 = new javax.swing.JPanel();
        txtUsuario = new OtrasClases.JtextFieldPersonalizado();
        cmbEstado = new OtrasClases.ComboboxRosado();
        cmbClinica = new OtrasClases.ComboboxRosado();
        cmbEmpleado = new OtrasClases.ComboboxRosado();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtClave = new OtrasClases.BordeRedondeado();
        jPanel7 = new javax.swing.JPanel();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        btnCargarTabla = new OtrasClases.BotonPersonalizado();
        btnActualizar = new OtrasClases.BotonPersonalizado();
        btnEliminar = new OtrasClases.BotonPersonalizado();
        btnLimpiarCampos = new OtrasClases.BotonPersonalizado();
        jLabel14 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        panelRedondeado6 = new OtrasClases.PanelRedondeado();
        panelRedondeado7 = new OtrasClases.PanelRedondeado();
        panelRedondeado8 = new OtrasClases.PanelRedondeado();
        lblIDC = new javax.swing.JLabel();
        panelRedondeado9 = new OtrasClases.PanelRedondeado();
        panelRedondeado10 = new OtrasClases.PanelRedondeado();
        imagenUsuario2 = new OtrasClases.ImagenUsuario();
        btnBuscarImagenC = new OtrasClases.BotonPersonalizado();
        jPanel13 = new javax.swing.JPanel();
        txtNombreC = new OtrasClases.JtextFieldPersonalizado();
        txtNIT = new OtrasClases.JtextFieldPersonalizado();
        txtRepresentante = new OtrasClases.JtextFieldPersonalizado();
        txtNRC = new OtrasClases.JtextFieldPersonalizado();
        txtDireccion = new OtrasClases.JtextFieldPersonalizado();
        cmbTipoEmpresa = new OtrasClases.ComboboxRosado();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        btnGuardarC = new OtrasClases.BotonPersonalizado();
        btnCargarTablaC = new OtrasClases.BotonPersonalizado();
        btnActualizarC = new OtrasClases.BotonPersonalizado();
        btnEliminarC = new OtrasClases.BotonPersonalizado();
        btnLimpiarCamposC = new OtrasClases.BotonPersonalizado();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 367));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(1134, 25));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Información del usuario");
        jPanel4.add(jLabel1, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(1134, 250));
        jPanel6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 16));

        panelRedondeado1.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(1090, 230));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new java.awt.BorderLayout());

        panelRedondeado2.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(70, 230));
        panelRedondeado2.setRoundBottomLeft(50);
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setLayout(new java.awt.BorderLayout());

        panelRedondeado3.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado3.setMinimumSize(new java.awt.Dimension(100, 70));
        panelRedondeado3.setPreferredSize(new java.awt.Dimension(100, 70));
        panelRedondeado3.setRoundTopLeft(50);
        panelRedondeado3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 30));

        lblID.setForeground(new java.awt.Color(132, 116, 161));
        lblID.setText("1");
        panelRedondeado3.add(lblID);

        panelRedondeado2.add(panelRedondeado3, java.awt.BorderLayout.PAGE_START);

        panelRedondeado1.add(panelRedondeado2, java.awt.BorderLayout.LINE_START);

        panelRedondeado4.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado4.setRoundBottomRight(50);
        panelRedondeado4.setRoundTopRight(50);
        panelRedondeado4.setLayout(new java.awt.BorderLayout());

        panelRedondeado5.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado5.setPreferredSize(new java.awt.Dimension(250, 230));
        panelRedondeado5.setRoundBottomRight(50);
        panelRedondeado5.setRoundTopRight(50);
        panelRedondeado5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 20));

        imagenUsuario1.setGradientColor1(new java.awt.Color(132, 116, 161));
        imagenUsuario1.setGradientColor2(new java.awt.Color(204, 171, 216));
        imagenUsuario1.setPreferredSize(new java.awt.Dimension(140, 140));
        panelRedondeado5.add(imagenUsuario1);

        btnBuscarImagen.setBorder(null);
        btnBuscarImagen.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarImagen.setText("Buscar imagen");
        btnBuscarImagen.setBorderColor(new java.awt.Color(204, 171, 216));
        btnBuscarImagen.setColor(new java.awt.Color(204, 171, 216));
        btnBuscarImagen.setColorClick(new java.awt.Color(132, 116, 161));
        btnBuscarImagen.setColorOver(new java.awt.Color(132, 116, 161));
        btnBuscarImagen.setPreferredSize(new java.awt.Dimension(150, 35));
        btnBuscarImagen.setRadius(15);
        btnBuscarImagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarImagenActionPerformed(evt);
            }
        });
        panelRedondeado5.add(btnBuscarImagen);

        panelRedondeado4.add(panelRedondeado5, java.awt.BorderLayout.LINE_END);

        jPanel8.setBackground(new java.awt.Color(243, 235, 243));
        jPanel8.setPreferredSize(new java.awt.Dimension(800, 230));
        jPanel8.setLayout(null);

        txtUsuario.setBackground(new java.awt.Color(227, 209, 232));
        txtUsuario.setForeground(new java.awt.Color(132, 116, 161));
        txtUsuario.setPreferredSize(new java.awt.Dimension(230, 38));
        jPanel8.add(txtUsuario);
        txtUsuario.setBounds(20, 60, 230, 38);

        cmbEstado.setBackground(new java.awt.Color(227, 209, 232));
        cmbEstado.setForeground(new java.awt.Color(132, 116, 161));
        cmbEstado.setLabeText("");
        cmbEstado.setPreferredSize(new java.awt.Dimension(230, 35));
        cmbEstado.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEstadoItemStateChanged(evt);
            }
        });
        jPanel8.add(cmbEstado);
        cmbEstado.setBounds(270, 61, 230, 35);

        cmbClinica.setBackground(new java.awt.Color(227, 209, 232));
        cmbClinica.setForeground(new java.awt.Color(132, 116, 161));
        cmbClinica.setLabeText("");
        cmbClinica.setPreferredSize(new java.awt.Dimension(230, 35));
        cmbClinica.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbClinicaItemStateChanged(evt);
            }
        });
        jPanel8.add(cmbClinica);
        cmbClinica.setBounds(520, 61, 230, 35);

        cmbEmpleado.setBackground(new java.awt.Color(227, 209, 232));
        cmbEmpleado.setForeground(new java.awt.Color(132, 116, 161));
        cmbEmpleado.setLabeText("");
        cmbEmpleado.setPreferredSize(new java.awt.Dimension(230, 35));
        cmbEmpleado.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEmpleadoItemStateChanged(evt);
            }
        });
        jPanel8.add(cmbEmpleado);
        cmbEmpleado.setBounds(395, 159, 230, 35);

        jLabel3.setForeground(new java.awt.Color(132, 116, 161));
        jLabel3.setText("Usuario");
        jPanel8.add(jLabel3);
        jLabel3.setBounds(20, 30, 230, 15);

        jLabel4.setForeground(new java.awt.Color(132, 116, 161));
        jLabel4.setText("Estado");
        jPanel8.add(jLabel4);
        jLabel4.setBounds(270, 30, 220, 15);

        jLabel5.setForeground(new java.awt.Color(132, 116, 161));
        jLabel5.setText("Clínica");
        jPanel8.add(jLabel5);
        jLabel5.setBounds(520, 30, 230, 15);

        jLabel6.setForeground(new java.awt.Color(132, 116, 161));
        jLabel6.setText("Contraseña");
        jPanel8.add(jLabel6);
        jLabel6.setBounds(150, 130, 220, 15);

        jLabel7.setForeground(new java.awt.Color(132, 116, 161));
        jLabel7.setText("Empleado");
        jPanel8.add(jLabel7);
        jLabel7.setBounds(396, 130, 250, 15);

        txtClave.setBackground(new java.awt.Color(227, 209, 232));
        txtClave.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        txtClave.setForeground(new java.awt.Color(132, 116, 161));
        txtClave.setPreferredSize(new java.awt.Dimension(230, 35));
        txtClave.setRoundBottomLeft(15);
        txtClave.setRoundBottomRight(15);
        txtClave.setRoundTopLeft(15);
        txtClave.setRoundTopRight(15);
        jPanel8.add(txtClave);
        txtClave.setBounds(90, 160, 230, 35);

        panelRedondeado4.add(jPanel8, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(panelRedondeado4, java.awt.BorderLayout.CENTER);

        jPanel6.add(panelRedondeado1);

        jPanel5.add(jPanel6, java.awt.BorderLayout.PAGE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 20));

        btnGuardar.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColorClick(new java.awt.Color(132, 116, 161));
        btnGuardar.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnGuardar.setRadius(15);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel7.add(btnGuardar);

        btnCargarTabla.setBackground(new java.awt.Color(204, 171, 216));
        btnCargarTabla.setBorder(null);
        btnCargarTabla.setForeground(new java.awt.Color(255, 255, 255));
        btnCargarTabla.setText("Cargar tabla");
        btnCargarTabla.setBorderColor(new java.awt.Color(204, 171, 216));
        btnCargarTabla.setColor(new java.awt.Color(204, 171, 216));
        btnCargarTabla.setColorClick(new java.awt.Color(132, 116, 161));
        btnCargarTabla.setColorOver(new java.awt.Color(132, 116, 161));
        btnCargarTabla.setPreferredSize(new java.awt.Dimension(200, 35));
        btnCargarTabla.setRadius(15);
        btnCargarTabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarTablaActionPerformed(evt);
            }
        });
        jPanel7.add(btnCargarTabla);

        btnActualizar.setBackground(new java.awt.Color(204, 171, 216));
        btnActualizar.setBorder(null);
        btnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizar.setText("Actualizar");
        btnActualizar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnActualizar.setColor(new java.awt.Color(204, 171, 216));
        btnActualizar.setColorClick(new java.awt.Color(132, 116, 161));
        btnActualizar.setColorOver(new java.awt.Color(132, 116, 161));
        btnActualizar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnActualizar.setRadius(15);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        jPanel7.add(btnActualizar);

        btnEliminar.setBackground(new java.awt.Color(204, 171, 216));
        btnEliminar.setBorder(null);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColorClick(new java.awt.Color(132, 116, 161));
        btnEliminar.setColorOver(new java.awt.Color(132, 116, 161));
        btnEliminar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnEliminar.setRadius(15);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel7.add(btnEliminar);

        btnLimpiarCampos.setBackground(new java.awt.Color(204, 171, 216));
        btnLimpiarCampos.setBorder(null);
        btnLimpiarCampos.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarCampos.setText("Limpiar campos");
        btnLimpiarCampos.setBorderColor(new java.awt.Color(204, 171, 216));
        btnLimpiarCampos.setColor(new java.awt.Color(204, 171, 216));
        btnLimpiarCampos.setColorClick(new java.awt.Color(132, 116, 161));
        btnLimpiarCampos.setColorOver(new java.awt.Color(132, 116, 161));
        btnLimpiarCampos.setPreferredSize(new java.awt.Dimension(200, 35));
        btnLimpiarCampos.setRadius(15);
        btnLimpiarCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarCamposActionPerformed(evt);
            }
        });
        jPanel7.add(btnLimpiarCampos);

        jLabel14.setForeground(new java.awt.Color(132, 116, 161));
        jLabel14.setText("Generar reporte");
        jLabel14.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel14MouseClicked(evt);
            }
        });
        jPanel7.add(jLabel14);

        jPanel5.add(jPanel7, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setPreferredSize(new java.awt.Dimension(1134, 25));
        jPanel9.setLayout(new java.awt.BorderLayout());

        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Información de la clínica");
        jPanel9.add(jLabel2, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel9, java.awt.BorderLayout.PAGE_START);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(1134, 225));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        panelRedondeado6.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado6.setPreferredSize(new java.awt.Dimension(1090, 205));
        panelRedondeado6.setRoundBottomLeft(50);
        panelRedondeado6.setRoundBottomRight(50);
        panelRedondeado6.setRoundTopLeft(50);
        panelRedondeado6.setRoundTopRight(50);
        panelRedondeado6.setLayout(new java.awt.BorderLayout());

        panelRedondeado7.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado7.setPreferredSize(new java.awt.Dimension(70, 230));
        panelRedondeado7.setRoundBottomLeft(50);
        panelRedondeado7.setRoundTopLeft(50);
        panelRedondeado7.setLayout(new java.awt.BorderLayout());

        panelRedondeado8.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado8.setPreferredSize(new java.awt.Dimension(100, 70));
        panelRedondeado8.setRoundTopLeft(50);
        panelRedondeado8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 30));

        lblIDC.setForeground(new java.awt.Color(132, 116, 161));
        lblIDC.setText("1");
        panelRedondeado8.add(lblIDC);

        panelRedondeado7.add(panelRedondeado8, java.awt.BorderLayout.PAGE_START);

        panelRedondeado6.add(panelRedondeado7, java.awt.BorderLayout.LINE_START);

        panelRedondeado9.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado9.setRoundBottomRight(50);
        panelRedondeado9.setRoundTopRight(50);
        panelRedondeado9.setLayout(new java.awt.BorderLayout());

        panelRedondeado10.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado10.setPreferredSize(new java.awt.Dimension(250, 230));
        panelRedondeado10.setRoundBottomRight(50);
        panelRedondeado10.setRoundTopRight(50);
        panelRedondeado10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 10));

        imagenUsuario2.setGradientColor1(new java.awt.Color(132, 116, 161));
        imagenUsuario2.setGradientColor2(new java.awt.Color(204, 171, 216));
        imagenUsuario2.setPreferredSize(new java.awt.Dimension(140, 140));
        panelRedondeado10.add(imagenUsuario2);

        btnBuscarImagenC.setBackground(new java.awt.Color(204, 171, 216));
        btnBuscarImagenC.setBorder(null);
        btnBuscarImagenC.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarImagenC.setText("Buscar imagen");
        btnBuscarImagenC.setBorderColor(new java.awt.Color(204, 171, 216));
        btnBuscarImagenC.setColor(new java.awt.Color(204, 171, 216));
        btnBuscarImagenC.setColorClick(new java.awt.Color(132, 116, 161));
        btnBuscarImagenC.setColorOver(new java.awt.Color(132, 116, 161));
        btnBuscarImagenC.setPreferredSize(new java.awt.Dimension(150, 35));
        btnBuscarImagenC.setRadius(15);
        btnBuscarImagenC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarImagenCActionPerformed(evt);
            }
        });
        panelRedondeado10.add(btnBuscarImagenC);

        panelRedondeado9.add(panelRedondeado10, java.awt.BorderLayout.LINE_END);

        jPanel13.setBackground(new java.awt.Color(243, 235, 243));
        jPanel13.setPreferredSize(new java.awt.Dimension(800, 230));
        jPanel13.setLayout(null);

        txtNombreC.setBackground(new java.awt.Color(227, 209, 232));
        txtNombreC.setForeground(new java.awt.Color(132, 116, 161));
        txtNombreC.setPreferredSize(new java.awt.Dimension(230, 38));
        jPanel13.add(txtNombreC);
        txtNombreC.setBounds(20, 50, 230, 38);

        txtNIT.setBackground(new java.awt.Color(227, 209, 232));
        txtNIT.setForeground(new java.awt.Color(132, 116, 161));
        txtNIT.setPreferredSize(new java.awt.Dimension(230, 38));
        jPanel13.add(txtNIT);
        txtNIT.setBounds(270, 50, 230, 38);

        txtRepresentante.setBackground(new java.awt.Color(227, 209, 232));
        txtRepresentante.setForeground(new java.awt.Color(132, 116, 161));
        txtRepresentante.setPreferredSize(new java.awt.Dimension(230, 38));
        jPanel13.add(txtRepresentante);
        txtRepresentante.setBounds(520, 50, 230, 38);

        txtNRC.setBackground(new java.awt.Color(227, 209, 232));
        txtNRC.setForeground(new java.awt.Color(132, 116, 161));
        txtNRC.setPreferredSize(new java.awt.Dimension(230, 38));
        jPanel13.add(txtNRC);
        txtNRC.setBounds(20, 138, 230, 38);

        txtDireccion.setBackground(new java.awt.Color(227, 209, 232));
        txtDireccion.setForeground(new java.awt.Color(132, 116, 161));
        txtDireccion.setPreferredSize(new java.awt.Dimension(230, 38));
        jPanel13.add(txtDireccion);
        txtDireccion.setBounds(270, 138, 230, 38);

        cmbTipoEmpresa.setBackground(new java.awt.Color(227, 209, 232));
        cmbTipoEmpresa.setForeground(new java.awt.Color(132, 116, 161));
        cmbTipoEmpresa.setLabeText("");
        cmbTipoEmpresa.setPreferredSize(new java.awt.Dimension(230, 35));
        cmbTipoEmpresa.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbTipoEmpresaItemStateChanged(evt);
            }
        });
        jPanel13.add(cmbTipoEmpresa);
        cmbTipoEmpresa.setBounds(520, 139, 230, 35);

        jLabel8.setForeground(new java.awt.Color(132, 116, 161));
        jLabel8.setText("Nombre de la clínica");
        jPanel13.add(jLabel8);
        jLabel8.setBounds(20, 20, 210, 15);

        jLabel9.setForeground(new java.awt.Color(132, 116, 161));
        jLabel9.setText("NIT");
        jPanel13.add(jLabel9);
        jLabel9.setBounds(270, 20, 210, 15);

        jLabel10.setForeground(new java.awt.Color(132, 116, 161));
        jLabel10.setText("Representante legal");
        jPanel13.add(jLabel10);
        jLabel10.setBounds(520, 20, 220, 15);

        jLabel11.setForeground(new java.awt.Color(132, 116, 161));
        jLabel11.setText("NRC");
        jPanel13.add(jLabel11);
        jLabel11.setBounds(20, 110, 210, 15);

        jLabel12.setForeground(new java.awt.Color(132, 116, 161));
        jLabel12.setText("Dirección");
        jPanel13.add(jLabel12);
        jLabel12.setBounds(270, 110, 200, 15);

        jLabel13.setForeground(new java.awt.Color(132, 116, 161));
        jLabel13.setText("Tipo de empresa");
        jPanel13.add(jLabel13);
        jLabel13.setBounds(520, 110, 220, 15);

        panelRedondeado9.add(jPanel13, java.awt.BorderLayout.CENTER);

        panelRedondeado6.add(panelRedondeado9, java.awt.BorderLayout.CENTER);

        jPanel11.add(panelRedondeado6);

        jPanel10.add(jPanel11, java.awt.BorderLayout.PAGE_START);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 20));

        btnGuardarC.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardarC.setBorder(null);
        btnGuardarC.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarC.setText("Guardar");
        btnGuardarC.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardarC.setColor(new java.awt.Color(204, 171, 216));
        btnGuardarC.setColorClick(new java.awt.Color(132, 116, 161));
        btnGuardarC.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardarC.setPreferredSize(new java.awt.Dimension(200, 35));
        btnGuardarC.setRadius(15);
        btnGuardarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarCActionPerformed(evt);
            }
        });
        jPanel12.add(btnGuardarC);

        btnCargarTablaC.setBackground(new java.awt.Color(204, 171, 216));
        btnCargarTablaC.setBorder(null);
        btnCargarTablaC.setForeground(new java.awt.Color(255, 255, 255));
        btnCargarTablaC.setText("Cargar tabla");
        btnCargarTablaC.setBorderColor(new java.awt.Color(204, 171, 216));
        btnCargarTablaC.setColor(new java.awt.Color(204, 171, 216));
        btnCargarTablaC.setColorClick(new java.awt.Color(132, 116, 161));
        btnCargarTablaC.setColorOver(new java.awt.Color(132, 116, 161));
        btnCargarTablaC.setPreferredSize(new java.awt.Dimension(200, 35));
        btnCargarTablaC.setRadius(15);
        btnCargarTablaC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarTablaCActionPerformed(evt);
            }
        });
        jPanel12.add(btnCargarTablaC);

        btnActualizarC.setBackground(new java.awt.Color(204, 171, 216));
        btnActualizarC.setBorder(null);
        btnActualizarC.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizarC.setText("Actualizar");
        btnActualizarC.setBorderColor(new java.awt.Color(204, 171, 216));
        btnActualizarC.setColor(new java.awt.Color(204, 171, 216));
        btnActualizarC.setColorClick(new java.awt.Color(132, 116, 161));
        btnActualizarC.setColorOver(new java.awt.Color(132, 116, 161));
        btnActualizarC.setPreferredSize(new java.awt.Dimension(200, 35));
        btnActualizarC.setRadius(15);
        btnActualizarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarCActionPerformed(evt);
            }
        });
        jPanel12.add(btnActualizarC);

        btnEliminarC.setBackground(new java.awt.Color(204, 171, 216));
        btnEliminarC.setBorder(null);
        btnEliminarC.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminarC.setText("Eliminar");
        btnEliminarC.setBorderColor(new java.awt.Color(204, 171, 216));
        btnEliminarC.setColor(new java.awt.Color(204, 171, 216));
        btnEliminarC.setColorClick(new java.awt.Color(132, 116, 161));
        btnEliminarC.setColorOver(new java.awt.Color(132, 116, 161));
        btnEliminarC.setPreferredSize(new java.awt.Dimension(200, 35));
        btnEliminarC.setRadius(15);
        btnEliminarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarCActionPerformed(evt);
            }
        });
        jPanel12.add(btnEliminarC);

        btnLimpiarCamposC.setBackground(new java.awt.Color(204, 171, 216));
        btnLimpiarCamposC.setBorder(null);
        btnLimpiarCamposC.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarCamposC.setText("Limpiar campos");
        btnLimpiarCamposC.setBorderColor(new java.awt.Color(204, 171, 216));
        btnLimpiarCamposC.setColor(new java.awt.Color(204, 171, 216));
        btnLimpiarCamposC.setColorClick(new java.awt.Color(132, 116, 161));
        btnLimpiarCamposC.setColorOver(new java.awt.Color(132, 116, 161));
        btnLimpiarCamposC.setPreferredSize(new java.awt.Dimension(200, 35));
        btnLimpiarCamposC.setRadius(15);
        btnLimpiarCamposC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarCamposCActionPerformed(evt);
            }
        });
        jPanel12.add(btnLimpiarCamposC);

        jPanel10.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCargarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarTablaActionPerformed
        // TODO add your handling code here:
        FrmUsuario usuario = new FrmUsuario();
        usuario.setVisible(true);
    }//GEN-LAST:event_btnCargarTablaActionPerformed

    private void btnBuscarImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarImagenActionPerformed
        // TODO add your handling code here:
        CUsuario usuariocontroller = new CUsuario();
        JFileChooser fc= new JFileChooser();
        fc.setDialogTitle("Buscar imagen");
        FileNameExtensionFilter fil = new FileNameExtensionFilter("JPG, PNG & GIF", "jpg", "png", "gif");
        fc.setFileFilter(fil);
        if (fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            Image image=(new ImageIcon(fc.getSelectedFile().toString()).getImage());
            imagenUsuario1.setImage(new javax.swing.ImageIcon(image)); 
            try {
                File rutapath = new File(ruta);
                icono = new byte[(int) rutapath.length()];
                InputStream input = new FileInputStream(rutapath);
                input.read(icono);
                usuariocontroller.setImagenUsuario(icono);
            } catch (Exception e) {
                usuariocontroller.setImagenUsuario(null);
            }
        }
    }//GEN-LAST:event_btnBuscarImagenActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        guardarUsuario();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        actualizarUsuario();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void cmbEstadoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEstadoItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEstado.getSelectedIndex();
            if (pos == 0) {
                EstadoUsuario = 0;
            } else {
                int dim = myArrayList1.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        EstadoUsuario = (int) myArrayList1.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEstadoItemStateChanged

    private void cmbEmpleadoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEmpleadoItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEmpleado.getSelectedIndex();
            if (pos == 0) {
                Empleado = 0;
            } else {
                int dim = myArrayList3.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        Empleado = (int) myArrayList3.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEmpleadoItemStateChanged

    private void cmbClinicaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbClinicaItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbClinica.getSelectedIndex();
            if (pos == 0) {
                Empresa = 0;
            } else {
                int dim = myArrayList2.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        Empresa = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbClinicaItemStateChanged

    private void btnLimpiarCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarCamposActionPerformed
        // TODO add your handling code here:
        LimpiarCampos();
    }//GEN-LAST:event_btnLimpiarCamposActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        eliminarUsuario();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void cmbTipoEmpresaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbTipoEmpresaItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbTipoEmpresa.getSelectedIndex();
            if (pos == 0) {
                TipoEmpresa = 0;
            } else {
                int dim = myArrayList4.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        TipoEmpresa = (int) myArrayList4.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbTipoEmpresaItemStateChanged

    private void btnBuscarImagenCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarImagenCActionPerformed
        // TODO add your handling code here:
        CEmpresa empresacontroller = new CEmpresa();
        JFileChooser fc= new JFileChooser();
        fc.setDialogTitle("Buscar imagen");
        FileNameExtensionFilter fil = new FileNameExtensionFilter("JPG, PNG & GIF", "jpg", "png", "gif");
        fc.setFileFilter(fil);
        if (fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            Image image=(new ImageIcon(fc.getSelectedFile().toString()).getImage());
            imagenUsuario2.setImage(new javax.swing.ImageIcon(image)); 
            try {
                File rutapath = new File(ruta);
                icono2 = new byte[(int) rutapath.length()];
                InputStream input = new FileInputStream(rutapath);
                input.read(icono2);
                empresacontroller.setLogo(icono2);
            } catch (Exception e) {
                empresacontroller.setLogo(null);
            }
        }
    }//GEN-LAST:event_btnBuscarImagenCActionPerformed

    private void btnActualizarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarCActionPerformed
        // TODO add your handling code here:
        actualizarEmpresa();
    }//GEN-LAST:event_btnActualizarCActionPerformed

    private void btnCargarTablaCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarTablaCActionPerformed
        // TODO add your handling code here:
        FrmEmpresa empresa = new FrmEmpresa();
        empresa.setVisible(true);
    }//GEN-LAST:event_btnCargarTablaCActionPerformed

    private void btnEliminarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarCActionPerformed
        // TODO add your handling code here:
        eliminarEmpresa();
    }//GEN-LAST:event_btnEliminarCActionPerformed

    private void btnLimpiarCamposCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarCamposCActionPerformed
        // TODO add your handling code here:
         LimpiarCamposCL();
    }//GEN-LAST:event_btnLimpiarCamposCActionPerformed

    private void btnGuardarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCActionPerformed
        // TODO add your handling code here:
        guardarEmpresa();
    }//GEN-LAST:event_btnGuardarCActionPerformed

    private void jLabel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseClicked
        // TODO add your handling code here:
        try {
            // TODO add your handling code here:
            JasperReport reporte = null;
            String path = "src/Reportes/RUsuarios.jasper";

            Map parametro = new HashMap();

            reporte = (JasperReport) JRLoader.loadObjectFromFile(path);

            JasperPrint jprint = JasperFillManager.fillReport(reporte, parametro, CConexion.getConnectionController());
            JasperViewer view = new JasperViewer(jprint, false);
            view.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

            view.setVisible(true);

        } catch (JRException ex) {
            Logger.getLogger(PPacientes.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jLabel14MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static OtrasClases.BotonPersonalizado btnActualizar;
    public static OtrasClases.BotonPersonalizado btnActualizarC;
    public static OtrasClases.BotonPersonalizado btnBuscarImagen;
    public static OtrasClases.BotonPersonalizado btnBuscarImagenC;
    public static OtrasClases.BotonPersonalizado btnCargarTabla;
    public static OtrasClases.BotonPersonalizado btnCargarTablaC;
    public static OtrasClases.BotonPersonalizado btnEliminar;
    public static OtrasClases.BotonPersonalizado btnEliminarC;
    public static OtrasClases.BotonPersonalizado btnGuardar;
    public static OtrasClases.BotonPersonalizado btnGuardarC;
    public static OtrasClases.BotonPersonalizado btnLimpiarCampos;
    public static OtrasClases.BotonPersonalizado btnLimpiarCamposC;
    public static OtrasClases.ComboboxRosado cmbClinica;
    public static OtrasClases.ComboboxRosado cmbEmpleado;
    public static OtrasClases.ComboboxRosado cmbEstado;
    public static OtrasClases.ComboboxRosado cmbTipoEmpresa;
    public static OtrasClases.ImagenUsuario imagenUsuario1;
    public static OtrasClases.ImagenUsuario imagenUsuario2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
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
    public static javax.swing.JLabel lblID;
    public static javax.swing.JLabel lblIDC;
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
    public static OtrasClases.BordeRedondeado txtClave;
    public static OtrasClases.JtextFieldPersonalizado txtDireccion;
    public static OtrasClases.JtextFieldPersonalizado txtNIT;
    public static OtrasClases.JtextFieldPersonalizado txtNRC;
    public static OtrasClases.JtextFieldPersonalizado txtNombreC;
    public static OtrasClases.JtextFieldPersonalizado txtRepresentante;
    public static OtrasClases.JtextFieldPersonalizado txtUsuario;
    // End of variables declaration//GEN-END:variables
}
