/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.CConexion;
import Controlador.CExpediente;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.CambiaPanel;
import OtrasClases.Fuentes;
import Vista.FrmLogin;
import Vista.FrmPaciente;
import Vista.FrmPrimerUso;
import Vista.FrmPrincipal;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.font.TextAttribute;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

/**
 *
 * @author alexm
 */
public class PExpedientes extends javax.swing.JPanel {

    Fuentes tipoFuente;
    private int patologia = 1;
    private int genero = 1;
    private List myArrayList1;
    private List myArrayList2;
    DefaultComboBoxModel<String> modelocombo1;
    DefaultComboBoxModel<String> modelocombo2;
    
    /**
     * Creates new form PExpedientes
     */
    public PExpedientes() {
        initComponents();
        fuentes();
        CargarComboGeneros();
        CargarComboPatologias();
    }
    
    void fuentes(){
       tipoFuente = new Fuentes();
       lblVerOdontograma.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 16));
       lblNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       btnGuardar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       btnVerAntecedente.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       btnVerPaciente.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       btnVerResponsable.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblDUI.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblNPaciente.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       txtNombres.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       txtApellidos.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       txtDUI.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       cmbGenero.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       txtParentesco.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       txtNPaciente.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblParentesco.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblPatologia.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       lblReceta.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       cmbPatologia.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       txtReceta.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
       jLabel2.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
    }
    
    /**
     * Is a void method that loads pathologies into a combobox to select the required data 
     */
    final void CargarComboPatologias() {
        CExpediente objExp = new CExpediente();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objExp.CargarPatologiasResultSet();
            if (rs.next()) {
                modelocombo1= new DefaultComboBoxModel<>();
                modelocombo1.addElement("Elija una opción");
                do {
                    myArrayList1.add(rs.getInt("id_tipo_p"));
                    modelocombo1.addElement(rs.getString("tipo_patologias"));
                    cmbPatologia.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * Is a void method that loads gender into a combobox to select the required data 
     */
    final void CargarComboGeneros() {
        CExpediente objExp = new CExpediente();
        myArrayList2 = new ArrayList();
        try {
            ResultSet rs = objExp.CargarGenerosResultSet();
            if (rs.next()) {
                modelocombo2= new DefaultComboBoxModel<>();
                modelocombo2.addElement("Elija una opción");
                do {
                    myArrayList2.add(rs.getInt("id_genero"));
                    modelocombo2.addElement(rs.getString("genero"));
                    cmbGenero.setModel(modelocombo2);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table files.
     */
    void guardarExpediente() {
        CExpediente expediente = new CExpediente();
        FrmPrimerUso principal = new FrmPrimerUso("Uhlelo");
        if (cmbPatologia.getSelectedIndex() == 0 || txtReceta.getText().isEmpty()) {
            NotificacionError error = new NotificacionError(principal, true);
            error.texto.setText("Existen campos vacíos favor llenar todos los campos.");
            error.setVisible(true);
        }
        else{
            SimpleDateFormat dtf = new SimpleDateFormat("yyyy/MM/dd");
            Calendar calendar = Calendar.getInstance();
            Date dateObj = calendar.getTime();
            String formattedDate = dtf.format(dateObj);
            expediente.setFecha(formattedDate);
            expediente.setIDpaciente(Integer.parseInt(txtNPaciente.getText()));
            expediente.setAntecedentes(txtReceta.getText());
            expediente.setId_tipo_p(patologia);
            boolean respuesta = expediente.RegistrarExpedienteController();
            if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Expediente registrado con éxito.");
                correcta.setVisible(true);
                cmbPatologia.setSelectedIndex(0);
                txtReceta.setText("");
                cmbPatologia.setEnabled(false);
                txtReceta.setEnabled(false);
                btnGuardar.setEnabled(false);
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("Error al registrar el expediente, favor consultar datos.");
                error.setVisible(true);
            }
            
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
        jPanel3 = new javax.swing.JPanel();
        lblVerOdontograma = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        btnVerPaciente = new OtrasClases.BotonPersonalizado();
        btnVerResponsable = new OtrasClases.BotonPersonalizado();
        btnVerAntecedente = new OtrasClases.BotonPersonalizado();
        jPanel8 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        imagenUsuario1 = new OtrasClases.ImagenUsuario();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        txtNombres = new OtrasClases.JtextFieldPersonalizado();
        txtApellidos = new OtrasClases.JtextFieldPersonalizado();
        txtParentesco = new OtrasClases.JtextFieldPersonalizado();
        txtDUI = new OtrasClases.JtextFieldPersonalizado();
        txtNPaciente = new OtrasClases.JtextFieldPersonalizado();
        lblNombres = new javax.swing.JLabel();
        lblApellidos = new javax.swing.JLabel();
        lblParentesco = new javax.swing.JLabel();
        cmbGenero = new OtrasClases.Combobox();
        lblGenero = new javax.swing.JLabel();
        lblDUI = new javax.swing.JLabel();
        lblNPaciente = new javax.swing.JLabel();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        cmbPatologia = new OtrasClases.ComboboxRosado();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtReceta = new javax.swing.JTextArea();
        lblPatologia = new javax.swing.JLabel();
        lblReceta = new javax.swing.JLabel();

        setMinimumSize(new java.awt.Dimension(1134, 733));
        setPreferredSize(new java.awt.Dimension(1134, 733));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 60));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(160, 60));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 20));

        lblVerOdontograma.setForeground(new java.awt.Color(132, 116, 161));
        lblVerOdontograma.setText("Ver odontograma");
        lblVerOdontograma.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblVerOdontograma.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblVerOdontogramaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblVerOdontogramaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblVerOdontogramaMouseExited(evt);
            }
        });
        jPanel3.add(lblVerOdontograma);

        jPanel2.add(jPanel3, java.awt.BorderLayout.LINE_START);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(150, 60));
        jPanel4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 20, 10));

        jLabel2.setForeground(new java.awt.Color(204, 171, 216));
        jLabel2.setText("Reportes");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel2);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flechaMoradaReves.png"))); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel4.add(jLabel1);

        jPanel2.add(jPanel4, java.awt.BorderLayout.LINE_END);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 824, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(1134, 60));
        jPanel7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 70, 15));

        btnGuardar.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColorClick(new java.awt.Color(132, 116, 161));
        btnGuardar.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardar.setPreferredSize(new java.awt.Dimension(180, 35));
        btnGuardar.setRadius(15);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel7.add(btnGuardar);

        btnVerPaciente.setBackground(new java.awt.Color(204, 171, 216));
        btnVerPaciente.setBorder(null);
        btnVerPaciente.setForeground(new java.awt.Color(255, 255, 255));
        btnVerPaciente.setText("Ver paciente");
        btnVerPaciente.setBorderColor(new java.awt.Color(204, 171, 216));
        btnVerPaciente.setColor(new java.awt.Color(204, 171, 216));
        btnVerPaciente.setColorClick(new java.awt.Color(132, 116, 161));
        btnVerPaciente.setColorOver(new java.awt.Color(132, 116, 161));
        btnVerPaciente.setPreferredSize(new java.awt.Dimension(180, 35));
        btnVerPaciente.setRadius(15);
        btnVerPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerPacienteActionPerformed(evt);
            }
        });
        jPanel7.add(btnVerPaciente);

        btnVerResponsable.setBackground(new java.awt.Color(204, 171, 216));
        btnVerResponsable.setBorder(null);
        btnVerResponsable.setForeground(new java.awt.Color(255, 255, 255));
        btnVerResponsable.setText("Ver responsable");
        btnVerResponsable.setBorderColor(new java.awt.Color(204, 171, 216));
        btnVerResponsable.setColor(new java.awt.Color(204, 171, 216));
        btnVerResponsable.setColorClick(new java.awt.Color(132, 116, 161));
        btnVerResponsable.setColorOver(new java.awt.Color(132, 116, 161));
        btnVerResponsable.setPreferredSize(new java.awt.Dimension(180, 35));
        btnVerResponsable.setRadius(15);
        btnVerResponsable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerResponsableActionPerformed(evt);
            }
        });
        jPanel7.add(btnVerResponsable);

        btnVerAntecedente.setBackground(new java.awt.Color(204, 171, 216));
        btnVerAntecedente.setBorder(null);
        btnVerAntecedente.setForeground(new java.awt.Color(255, 255, 255));
        btnVerAntecedente.setText("Ver antecedente");
        btnVerAntecedente.setBorderColor(new java.awt.Color(204, 171, 216));
        btnVerAntecedente.setColor(new java.awt.Color(204, 171, 216));
        btnVerAntecedente.setColorClick(new java.awt.Color(132, 116, 161));
        btnVerAntecedente.setColorOver(new java.awt.Color(132, 116, 161));
        btnVerAntecedente.setPreferredSize(new java.awt.Dimension(180, 35));
        btnVerAntecedente.setRadius(15);
        jPanel7.add(btnVerAntecedente);

        jPanel6.add(jPanel7, java.awt.BorderLayout.PAGE_START);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 35));

        panelRedondeado1.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(850, 225));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new java.awt.BorderLayout());

        panelRedondeado3.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado3.setPreferredSize(new java.awt.Dimension(200, 225));
        panelRedondeado3.setRoundBottomRight(50);
        panelRedondeado3.setRoundTopRight(50);
        panelRedondeado3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 40));

        imagenUsuario1.setGradientColor1(new java.awt.Color(47, 186, 181));
        imagenUsuario1.setGradientColor2(new java.awt.Color(200, 240, 239));
        imagenUsuario1.setPreferredSize(new java.awt.Dimension(140, 140));
        panelRedondeado3.add(imagenUsuario1);

        panelRedondeado1.add(panelRedondeado3, java.awt.BorderLayout.LINE_END);

        panelRedondeado4.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado4.setRoundBottomLeft(50);
        panelRedondeado4.setRoundTopLeft(50);
        panelRedondeado4.setLayout(null);

        txtNombres.setBackground(new java.awt.Color(200, 240, 239));
        txtNombres.setForeground(new java.awt.Color(47, 186, 181));
        txtNombres.setEnabled(false);
        txtNombres.setPreferredSize(new java.awt.Dimension(180, 38));
        panelRedondeado4.add(txtNombres);
        txtNombres.setBounds(30, 50, 180, 38);

        txtApellidos.setBackground(new java.awt.Color(200, 240, 239));
        txtApellidos.setForeground(new java.awt.Color(47, 186, 181));
        txtApellidos.setEnabled(false);
        txtApellidos.setPreferredSize(new java.awt.Dimension(180, 38));
        panelRedondeado4.add(txtApellidos);
        txtApellidos.setBounds(235, 50, 180, 38);

        txtParentesco.setBackground(new java.awt.Color(200, 240, 239));
        txtParentesco.setForeground(new java.awt.Color(47, 186, 181));
        txtParentesco.setEnabled(false);
        txtParentesco.setPreferredSize(new java.awt.Dimension(180, 38));
        panelRedondeado4.add(txtParentesco);
        txtParentesco.setBounds(440, 50, 180, 38);

        txtDUI.setBackground(new java.awt.Color(200, 240, 239));
        txtDUI.setForeground(new java.awt.Color(47, 186, 181));
        txtDUI.setEnabled(false);
        txtDUI.setPreferredSize(new java.awt.Dimension(180, 38));
        panelRedondeado4.add(txtDUI);
        txtDUI.setBounds(235, 138, 180, 38);

        txtNPaciente.setBackground(new java.awt.Color(200, 240, 239));
        txtNPaciente.setForeground(new java.awt.Color(47, 186, 181));
        txtNPaciente.setEnabled(false);
        txtNPaciente.setPreferredSize(new java.awt.Dimension(180, 38));
        panelRedondeado4.add(txtNPaciente);
        txtNPaciente.setBounds(440, 138, 180, 38);

        lblNombres.setForeground(new java.awt.Color(1, 111, 107));
        lblNombres.setText("Nombres");
        panelRedondeado4.add(lblNombres);
        lblNombres.setBounds(30, 20, 180, 15);

        lblApellidos.setForeground(new java.awt.Color(1, 111, 107));
        lblApellidos.setText("Apellidos");
        panelRedondeado4.add(lblApellidos);
        lblApellidos.setBounds(240, 20, 180, 15);

        lblParentesco.setForeground(new java.awt.Color(1, 111, 107));
        lblParentesco.setText("Parentesco");
        panelRedondeado4.add(lblParentesco);
        lblParentesco.setBounds(440, 20, 180, 15);

        cmbGenero.setBackground(new java.awt.Color(200, 240, 239));
        cmbGenero.setForeground(new java.awt.Color(47, 185, 180));
        cmbGenero.setEnabled(false);
        cmbGenero.setLabeText("");
        cmbGenero.setPreferredSize(new java.awt.Dimension(200, 34));
        cmbGenero.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbGeneroItemStateChanged(evt);
            }
        });
        panelRedondeado4.add(cmbGenero);
        cmbGenero.setBounds(30, 140, 180, 35);

        lblGenero.setForeground(new java.awt.Color(1, 111, 107));
        lblGenero.setText("Género");
        panelRedondeado4.add(lblGenero);
        lblGenero.setBounds(30, 110, 180, 15);

        lblDUI.setForeground(new java.awt.Color(1, 111, 107));
        lblDUI.setText("DUI");
        panelRedondeado4.add(lblDUI);
        lblDUI.setBounds(240, 110, 180, 15);

        lblNPaciente.setForeground(new java.awt.Color(1, 111, 107));
        lblNPaciente.setText("N° de paciente");
        panelRedondeado4.add(lblNPaciente);
        lblNPaciente.setBounds(442, 110, 180, 15);

        panelRedondeado1.add(panelRedondeado4, java.awt.BorderLayout.CENTER);

        jPanel8.add(panelRedondeado1);

        panelRedondeado2.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(850, 225));
        panelRedondeado2.setRoundBottomLeft(50);
        panelRedondeado2.setRoundBottomRight(50);
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setRoundTopRight(50);
        panelRedondeado2.setLayout(null);

        cmbPatologia.setBackground(new java.awt.Color(227, 209, 232));
        cmbPatologia.setForeground(new java.awt.Color(132, 116, 161));
        cmbPatologia.setLabeText("");
        cmbPatologia.setPreferredSize(new java.awt.Dimension(200, 34));
        cmbPatologia.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbPatologiaItemStateChanged(evt);
            }
        });
        panelRedondeado2.add(cmbPatologia);
        cmbPatologia.setBounds(30, 50, 200, 34);

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        txtReceta.setBackground(new java.awt.Color(227, 209, 232));
        txtReceta.setColumns(20);
        txtReceta.setForeground(new java.awt.Color(132, 116, 161));
        txtReceta.setRows(5);
        jScrollPane2.setViewportView(txtReceta);

        panelRedondeado2.add(jScrollPane2);
        jScrollPane2.setBounds(30, 140, 770, 60);

        lblPatologia.setForeground(new java.awt.Color(132, 116, 161));
        lblPatologia.setText("Tipo de patología");
        panelRedondeado2.add(lblPatologia);
        lblPatologia.setBounds(30, 20, 180, 15);

        lblReceta.setForeground(new java.awt.Color(132, 116, 161));
        lblReceta.setText("Recetas/Medicamentos");
        panelRedondeado2.add(lblReceta);
        lblReceta.setBounds(30, 110, 180, 15);

        jPanel8.add(panelRedondeado2);

        jPanel6.add(jPanel8, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel6, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void lblVerOdontogramaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerOdontogramaMouseEntered
        // TODO add your handling code here:
        Font font = lblVerOdontograma.getFont();
               Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
               attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
               lblVerOdontograma.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_lblVerOdontogramaMouseEntered

    private void lblVerOdontogramaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerOdontogramaMouseExited
        // TODO add your handling code here:
        Font font = lblVerOdontograma.getFont();
                Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
                attributes.put(TextAttribute.UNDERLINE, -1);
                lblVerOdontograma.setFont(font.deriveFont(attributes));
    }//GEN-LAST:event_lblVerOdontogramaMouseExited

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        guardarExpediente();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void lblVerOdontogramaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblVerOdontogramaMouseClicked
        // TODO add your handling code here:
        new CambiaPanel(FrmPrincipal.ContenedorPaneles, new Paneles.POdontograma());
    }//GEN-LAST:event_lblVerOdontogramaMouseClicked

    private void btnVerPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerPacienteActionPerformed
        // TODO add your handling code here:
         FrmPaciente pacientes = new FrmPaciente();
        pacientes.setVisible(true);
    }//GEN-LAST:event_btnVerPacienteActionPerformed

    private void btnVerResponsableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerResponsableActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_btnVerResponsableActionPerformed

    private void cmbGeneroItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbGeneroItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbGenero.getSelectedIndex();
            if (pos == 0) {
                genero = 0;
            } else {
                int dim = myArrayList2.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        genero = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbGeneroItemStateChanged

    private void cmbPatologiaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbPatologiaItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbPatologia.getSelectedIndex();
            if (pos == 0) {
                patologia = 0;
            } else {
                int dim = myArrayList1.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        patologia = (int) myArrayList1.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbPatologiaItemStateChanged

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        // TODO add your handling code here:
         try {
            JasperReport reporte = null;
            String path = "src/Reportes/RExpedientes.jasper";

            Map parametro = new HashMap();

            reporte = (JasperReport) JRLoader.loadObjectFromFile(path);

            JasperPrint jprint = JasperFillManager.fillReport(reporte, parametro, CConexion.getConnectionController());
            net.sf.jasperreports.view.JasperViewer view = new net.sf.jasperreports.view.JasperViewer(jprint, false);
            view.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

            view.setVisible(true);
        } catch (JRException e) {
            Object ex = null;
            Logger.getLogger(PEmpleados.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jLabel2MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static OtrasClases.BotonPersonalizado btnGuardar;
    public static OtrasClases.BotonPersonalizado btnVerAntecedente;
    public static OtrasClases.BotonPersonalizado btnVerPaciente;
    public static OtrasClases.BotonPersonalizado btnVerResponsable;
    public static OtrasClases.Combobox cmbGenero;
    public static OtrasClases.ComboboxRosado cmbPatologia;
    public static OtrasClases.ImagenUsuario imagenUsuario1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblDUI;
    private javax.swing.JLabel lblGenero;
    private javax.swing.JLabel lblNPaciente;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblParentesco;
    private javax.swing.JLabel lblPatologia;
    private javax.swing.JLabel lblReceta;
    private javax.swing.JLabel lblVerOdontograma;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado2;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    private OtrasClases.PanelRedondeado panelRedondeado4;
    public static OtrasClases.JtextFieldPersonalizado txtApellidos;
    public static OtrasClases.JtextFieldPersonalizado txtDUI;
    public static OtrasClases.JtextFieldPersonalizado txtNPaciente;
    public static OtrasClases.JtextFieldPersonalizado txtNombres;
    public static OtrasClases.JtextFieldPersonalizado txtParentesco;
    public static javax.swing.JTextArea txtReceta;
    // End of variables declaration//GEN-END:variables
}
