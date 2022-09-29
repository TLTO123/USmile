/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.CConsultas;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.Fuentes;
import OtrasClases.TextPrompt;
import Vista.FrmPrimerUso;
import java.awt.event.ItemEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author alexm
 */
public class PConsultas extends javax.swing.JPanel {

       Fuentes tipoFuente;
       DefaultTableModel modelo;
       FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
    
    /**
     * Creates new form PConsultas
     */
    public PConsultas() {
        initComponents();
        fuentes();
        TextPrompt ph3 = new TextPrompt("Motivo de la consulta", txtMotivo);
         String[] TituloConsulta = {"ID", "motivo de la consulta", "expediente del paciente", "cita del pacietne"};
        modelo = new DefaultTableModel(null, TituloConsulta);
        tbConsultas.setModel(modelo);
        CargarComboCitas();
        CargarComboExpedientes();
        CargarTabla();
        btnAgregar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }
    
    void fuentes(){
        tipoFuente = new Fuentes();
        btnEliminar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnAgregar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnEditar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnLimpiar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        lblD.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));    
        jLabel1.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 17));        
        cmbExpediente.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbCita.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtMotivo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
    }
    
    private int id_cita = 0;
    private int id_expediente = 0;
    private List myArrayList1;
    private List myArrayList2;
    DefaultComboBoxModel<String> modelocombo1;
    DefaultComboBoxModel<String> modelocombo2;
    
    /**
     * is a ResulSet method that load the query wich select the entire data from the table appointments by the model with a parameter of connection.
     */
     void CargarTabla(){
        CConsultas consulta = new CConsultas();
                while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = consulta.CargarTabla();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_consulta"), rs.getString("motivo_consulta"), rs.getInt("id_expediente"), rs.getInt("id_cita")};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }
    
     /**
      * Is a void method that loads appointment into a combobox to select the required data 
      */
    final void CargarComboCitas() {
        CConsultas objcon = new CConsultas();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objcon.CargasCitasResultSet();
            if (rs.next()) {
                modelocombo1 = new DefaultComboBoxModel<>();
                modelocombo1.addElement("Elija una cita");
                do {
                    myArrayList1.add(rs.getInt("id_cita"));
                    modelocombo1.addElement(rs.getString("fecha_cita"));
                    cmbCita.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * Is a void method that loads files into a combobox to select the required data 
     */
    final void CargarComboExpedientes() {
        CConsultas objcon = new CConsultas();
        myArrayList2 = new ArrayList();
        try {
            ResultSet rs = objcon.CargarExpedienteResultSet();
            if (rs.next()) {
                modelocombo2 = new DefaultComboBoxModel<>();
                modelocombo2.addElement("Elija el expediente del paciente");
                do {
                    myArrayList2.add(rs.getInt("id_expediente"));
                    modelocombo2.addElement(rs.getString("id_paciente"));
                    cmbExpediente.setModel(modelocombo2);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table queries.
     */
    void guardarConsultas(){
        FrmPrimerUso pacientes = new FrmPrimerUso("Uhlelo");
        if (txtMotivo.getText().isEmpty() || cmbCita.getSelectedIndex()==0 || cmbExpediente.getSelectedIndex()==0) {
            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
            error.setVisible(true);
        }else{
            CConsultas add = new CConsultas();
            add.setMotivo(txtMotivo.getText());
            add.setId_cita(id_cita);
            add.setId_expediente(id_expediente);
            boolean respuesta = add.IngresarConsultasController();
            if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Consulta registrada con éxito.");
                correcta.setVisible(true);
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al registrar la consulta, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
    
    /**
     * is a void method where the selected data row update determinated fields or the entire row in the table queries.
     */
    void actualizarConsulta(){
        if (txtMotivo.getText().isEmpty() || cmbCita.getSelectedIndex()==0 || cmbExpediente.getSelectedIndex()==0) {
            FrmPrimerUso consultas = new FrmPrimerUso("Uhlelo");
            NotificacionError error = new NotificacionError(consultas, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
            error.setVisible(true);
        }else{
            CConsultas actu = new CConsultas();
            actu.setMotivo(txtMotivo.getText());
            actu.setId_expediente(id_expediente);
            actu.setId_cita(id_cita);
            actu.setID_Consulta(Integer.parseInt(lblD.getText()));
            boolean respuesta = actu.ActualizarConsultasController();
            if (respuesta == true) {
                 NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Consulta actualizada con éxito.");
                correcta.setVisible(true);
                 CargarTabla();
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al registrar la consulta, favor consultar datos.");
                 error.setVisible(true);
            }
        }
            
    }
    
    /**
     * is a void method that delete a record row from table queries by selecting the id
     */
    void eliminarConsultas(){
        CConsultas consulta = new CConsultas();
        consulta.setID_Consulta(Integer.parseInt(lblD.getText()));
        boolean respuesta = consulta.EliminarConsultaController();
        if (respuesta == true) {
            NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Consulta eliminada con éxito.");
                correcta.setVisible(true);
        }else{
            NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al eliminar la consulta, favor consultar datos.");
                 error.setVisible(true);
        }
    }
    
    /**
     * is a void method that resets text fields and combobox to a null value.
     */
    void LimpiarCampos(){
        txtMotivo.setText("");
        cmbExpediente.setSelectedIndex(0);
        cmbCita.setSelectedIndex(0);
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
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        lblD = new javax.swing.JLabel();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        jPanel20 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        panelRedondeado5 = new OtrasClases.PanelRedondeado();
        txtMotivo = new OtrasClases.JtextFieldPersonalizado();
        cmbExpediente = new OtrasClases.Combobox();
        cmbCita = new OtrasClases.Combobox();
        jPanel5 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jPanel18 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        btnEditar = new OtrasClases.BotonPersonalizado();
        btnAgregar = new OtrasClases.BotonPersonalizado();
        btnEliminar = new OtrasClases.BotonPersonalizado();
        btnLimpiar = new OtrasClases.BotonPersonalizado();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbConsultas = new rojerusan.RSTableMetro();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 400));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(750, 400));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(30, 400));
        jPanel11.setLayout(new java.awt.BorderLayout());
        jPanel4.add(jPanel11, java.awt.BorderLayout.LINE_START);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setPreferredSize(new java.awt.Dimension(30, 400));
        jPanel12.setLayout(new java.awt.BorderLayout());
        jPanel4.add(jPanel12, java.awt.BorderLayout.LINE_END);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setPreferredSize(new java.awt.Dimension(690, 20));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 690, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        jPanel13.add(jPanel14, java.awt.BorderLayout.PAGE_START);

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setPreferredSize(new java.awt.Dimension(690, 20));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 690, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        jPanel13.add(jPanel15, java.awt.BorderLayout.PAGE_END);

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setLayout(new java.awt.BorderLayout());

        panelRedondeado1.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(675, 325));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new java.awt.BorderLayout());

        panelRedondeado2.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(690, 50));
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setRoundTopRight(50);
        panelRedondeado2.setLayout(new java.awt.BorderLayout());

        panelRedondeado4.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado4.setPreferredSize(new java.awt.Dimension(85, 50));
        panelRedondeado4.setRoundTopLeft(50);
        panelRedondeado4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 20));

        lblD.setForeground(new java.awt.Color(47, 186, 181));
        lblD.setText("1");
        panelRedondeado4.add(lblD);

        panelRedondeado2.add(panelRedondeado4, java.awt.BorderLayout.LINE_START);

        panelRedondeado1.add(panelRedondeado2, java.awt.BorderLayout.PAGE_START);

        panelRedondeado3.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado3.setRoundBottomLeft(50);
        panelRedondeado3.setRoundBottomRight(50);
        panelRedondeado3.setLayout(new java.awt.BorderLayout());

        jPanel20.setBackground(new java.awt.Color(224, 244, 243));
        jPanel20.setPreferredSize(new java.awt.Dimension(690, 60));
        jPanel20.setLayout(new java.awt.BorderLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Información de la consulta");
        jPanel20.add(jLabel1, java.awt.BorderLayout.CENTER);

        panelRedondeado3.add(jPanel20, java.awt.BorderLayout.PAGE_START);

        panelRedondeado5.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado5.setRoundBottomLeft(50);
        panelRedondeado5.setRoundBottomRight(50);
        panelRedondeado5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 30));

        txtMotivo.setBackground(new java.awt.Color(200, 240, 239));
        txtMotivo.setForeground(new java.awt.Color(47, 186, 181));
        txtMotivo.setPreferredSize(new java.awt.Dimension(500, 38));
        panelRedondeado5.add(txtMotivo);

        cmbExpediente.setBackground(new java.awt.Color(200, 240, 239));
        cmbExpediente.setForeground(new java.awt.Color(47, 186, 181));
        cmbExpediente.setLabeText("");
        cmbExpediente.setPreferredSize(new java.awt.Dimension(500, 35));
        cmbExpediente.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbExpedienteItemStateChanged(evt);
            }
        });
        panelRedondeado5.add(cmbExpediente);

        cmbCita.setBackground(new java.awt.Color(200, 240, 239));
        cmbCita.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        cmbCita.setForeground(new java.awt.Color(47, 186, 181));
        cmbCita.setLabeText("");
        cmbCita.setPreferredSize(new java.awt.Dimension(500, 35));
        cmbCita.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbCitaItemStateChanged(evt);
            }
        });
        panelRedondeado5.add(cmbCita);

        panelRedondeado3.add(panelRedondeado5, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(panelRedondeado3, java.awt.BorderLayout.CENTER);

        jPanel16.add(panelRedondeado1, java.awt.BorderLayout.CENTER);

        jPanel13.add(jPanel16, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel13, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel4, java.awt.BorderLayout.LINE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setPreferredSize(new java.awt.Dimension(30, 400));

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel17, java.awt.BorderLayout.LINE_START);

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setPreferredSize(new java.awt.Dimension(30, 400));

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        jPanel5.add(jPanel18, java.awt.BorderLayout.LINE_END);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 70, 45));

        btnEditar.setBackground(new java.awt.Color(136, 201, 199));
        btnEditar.setBorder(null);
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar consulta");
        btnEditar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnEditar.setColor(new java.awt.Color(136, 201, 199));
        btnEditar.setColorClick(new java.awt.Color(47, 186, 181));
        btnEditar.setColorOver(new java.awt.Color(47, 186, 181));
        btnEditar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnEditar.setRadius(15);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        jPanel19.add(btnEditar);

        btnAgregar.setBackground(new java.awt.Color(136, 201, 199));
        btnAgregar.setBorder(null);
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Nueva consulta");
        btnAgregar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnAgregar.setColor(new java.awt.Color(136, 201, 199));
        btnAgregar.setColorClick(new java.awt.Color(47, 186, 181));
        btnAgregar.setColorOver(new java.awt.Color(47, 186, 181));
        btnAgregar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnAgregar.setRadius(15);
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel19.add(btnAgregar);

        btnEliminar.setBackground(new java.awt.Color(136, 201, 199));
        btnEliminar.setBorder(null);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnEliminar.setColor(new java.awt.Color(136, 201, 199));
        btnEliminar.setColorClick(new java.awt.Color(47, 186, 181));
        btnEliminar.setColorOver(new java.awt.Color(47, 186, 181));
        btnEliminar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnEliminar.setRadius(15);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel19.add(btnEliminar);

        btnLimpiar.setBackground(new java.awt.Color(136, 201, 199));
        btnLimpiar.setBorder(null);
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar campos");
        btnLimpiar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnLimpiar.setColor(new java.awt.Color(136, 201, 199));
        btnLimpiar.setColorClick(new java.awt.Color(47, 186, 181));
        btnLimpiar.setColorOver(new java.awt.Color(47, 186, 181));
        btnLimpiar.setPreferredSize(new java.awt.Dimension(200, 35));
        btnLimpiar.setRadius(15);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        jPanel19.add(btnLimpiar);

        jPanel5.add(jPanel19, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(120, 333));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 333, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel6, java.awt.BorderLayout.LINE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(120, 333));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 120, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 333, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel7, java.awt.BorderLayout.LINE_END);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setPreferredSize(new java.awt.Dimension(894, 30));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 894, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel9, java.awt.BorderLayout.PAGE_END);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new java.awt.BorderLayout());

        tbConsultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbConsultas.setColorBackgoundHead(new java.awt.Color(204, 171, 216));
        tbConsultas.setColorBordeFilas(new java.awt.Color(151, 73, 178));
        tbConsultas.setColorBordeHead(new java.awt.Color(151, 73, 178));
        tbConsultas.setColorFilasBackgound1(new java.awt.Color(230, 214, 234));
        tbConsultas.setColorFilasBackgound2(new java.awt.Color(230, 214, 234));
        tbConsultas.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbConsultas.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbConsultas.setColorSelBackgound(new java.awt.Color(230, 214, 234));
        tbConsultas.setColorSelForeground(new java.awt.Color(0, 0, 0));
        tbConsultas.setPreferredSize(new java.awt.Dimension(500, 20));
        tbConsultas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbConsultasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbConsultas);

        jPanel10.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel8.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel8, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbExpedienteItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbExpedienteItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbExpediente.getSelectedIndex();
            if (pos == 0) {
                id_expediente = 0;
            } else {
                int dim = myArrayList2.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        id_expediente = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbExpedienteItemStateChanged

    private void cmbCitaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbCitaItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbCita.getSelectedIndex();
            if (pos == 0) {
                id_cita = 0;
            } else {
                int dim = myArrayList1.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        id_cita = (int) myArrayList1.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbCitaItemStateChanged

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        // TODO add your handling code here:
        guardarConsultas();
        LimpiarCampos();
        CargarTabla();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tbConsultasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbConsultasMouseClicked
        // TODO add your handling code here:
        JTable rcp = (JTable) evt.getSource();
        lblD.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString());
        txtMotivo.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
        cmbExpediente.setSelectedIndex((int) rcp.getModel().getValueAt(rcp.getSelectedRow(), 2));
        cmbCita.setSelectedIndex((int) rcp.getModel().getValueAt(rcp.getSelectedRow(), 3));
        btnAgregar.setEnabled(false);
        btnEditar.setEnabled(true);
        btnEliminar.setEnabled(true);
    }//GEN-LAST:event_tbConsultasMouseClicked

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        LimpiarCampos();
        btnAgregar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        actualizarConsulta();
        LimpiarCampos();
        btnAgregar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        eliminarConsultas();
        LimpiarCampos();
        btnAgregar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
        CargarTabla();
    }//GEN-LAST:event_btnEliminarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnAgregar;
    private OtrasClases.BotonPersonalizado btnEditar;
    private OtrasClases.BotonPersonalizado btnEliminar;
    private OtrasClases.BotonPersonalizado btnLimpiar;
    private OtrasClases.Combobox cmbCita;
    private OtrasClases.Combobox cmbExpediente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblD;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado2;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    private OtrasClases.PanelRedondeado panelRedondeado4;
    private OtrasClases.PanelRedondeado panelRedondeado5;
    private rojerusan.RSTableMetro tbConsultas;
    private OtrasClases.JtextFieldPersonalizado txtMotivo;
    // End of variables declaration//GEN-END:variables
}
