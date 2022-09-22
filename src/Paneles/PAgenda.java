/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.CCitas;
import OtrasClases.CambiaPanel;
import OtrasClases.Fuentes;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JLabel;

/**
 *
 * @author alexm
 */
public class PAgenda extends javax.swing.JPanel {

      Fuentes tipoFuente;

    
    /**
     * Creates new form PAgenda
     */
    public PAgenda() {
        initComponents();
        fuentes();
        ObtenerUltimoID();
        ObtenerCita1();
        ObtenerCita2();
        ObtenerCita3();
    }
    
    void fuentes(){
      tipoFuente = new Fuentes();
      jLabel1.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 28));
      btnGuardar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
      btnVerConsulta.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
      lblMesAnio.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 23));
      lblLunes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
      lblMartes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
      lblMiercoles.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
      lblJueves.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
      lblViernes.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
      lblSabado.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
      lblDomingo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));    
      fuentesDias(diaSabado1);
      fuentesDias(diaDomingo1);
      fuentesDias(diaLunes2);
      fuentesDias(diaMartes2);
      fuentesDias(diaMiercoles2);
      fuentesDias(diaJueves2);
      fuentesDias(diaViernes2);
      fuentesDias(diaSabado2);
      fuentesDias(diaDomingo2);     
      fuentesDias(diaDomingo3);
      fuentesDias(diaLunes3);
      fuentesDias(diaMartes3);
      fuentesDias(diaMiercoles3);
      fuentesDias(diaJueves3);
      fuentesDias(diaViernes3);
      fuentesDias(diaSabado3);
      fuentesDias(diaDomingo4);
      fuentesDias(diaLunes4);
      fuentesDias(diaMartes4);
      fuentesDias(diaMiercoles4);
      fuentesDias(diaJueves4);
      fuentesDias(diaViernes4);
      fuentesDias(diaSabado4);
      fuentesDias(diaDomingo5);
      fuentesDias(diaLunes5);
      fuentesDias(diaMartes5);
      fuentesDias(diaMiercoles5);
      fuentesDias(diaJueves5);
      fuentesDias(diaViernes5);
      fuentesDias(diaSabado5);
      fuentesInfo(lblFecha1);
      fuentesInfo(lblHora1);
      fuentesInfo(lblPaciente1);
      fuentesInfo(lblEstado1);
      fuentesInfo(lblFecha2);
      fuentesInfo(lblHora2);
      fuentesInfo(lblPaciente2);
      fuentesInfo(lblEstado2);
      fuentesInfo(lblFecha3);
      fuentesInfo(lblHora3);
      fuentesInfo(lblPaciente3);
      fuentesInfo(lblEstado3);
    }
    
    void fuentesDias(JLabel label){
        label.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
    }
    
    void fuentesInfo(JLabel label){
        label.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));        
    }
    
    CCitas citas = new CCitas();
    int id_cita;
    
    /**
     * Is a void method that loads the last id inserted in table appointments
     */
    void ObtenerUltimoID(){
        try{
            ResultSet rs = citas.ObtenerUltimoIDController();
            if (rs.next()) {
                id_cita = rs.getInt("id_cita");                
            }
        }catch(SQLException e){
            System.out.println("error");                  
        }
    }
    
    /**
     * is a void method that load an appointment
     */
    void ObtenerCita1(){
        try{
            citas.setId_cita(id_cita);
            ResultSet rs = citas.ObtenerCitaIDController();
            if (rs.next()) {
                lblFecha1.setText("Fecha: " + rs.getString("fecha_cita"));
                lblHora1.setText("Hora: " + rs.getString("hora_cita"));
                lblPaciente1.setText("Paciente: " + rs.getString("nombres_pac") + " " + rs.getString("apellidos_pac"));
                lblEstado1.setText("Estado: " + rs.getString("estado_cita"));                
            }
        }catch(SQLException e){
            System.out.println("no se");
        }
    }
    
    /**
     * is a void method that load an appointment
     */
    void ObtenerCita2(){
        try{
            citas.setId_cita(id_cita - 1);
            ResultSet rs = citas.ObtenerCitaIDController();
            if (rs.next()) {
                lblFecha2.setText("Fecha: " + rs.getString("fecha_cita"));
                lblHora2.setText("Hora: " + rs.getString("hora_cita"));
                lblPaciente2.setText("Paciente: " + rs.getString("nombres_pac") + " " + rs.getString("apellidos_pac"));
                lblEstado2.setText("Estado: " + rs.getString("estado_cita"));                
            }
        }catch(SQLException e){
            System.out.println("no se");
        }
    }
    
    /**
     * is a void method that load an appointment
     */
    void ObtenerCita3(){
        try{
            citas.setId_cita(id_cita - 2);
            ResultSet rs = citas.ObtenerCitaIDController();
            if (rs.next()) {
                lblFecha3.setText("Fecha: " + rs.getString("fecha_cita"));
                lblHora3.setText("Hora: " + rs.getString("hora_cita"));
                lblPaciente3.setText("Paciente: " + rs.getString("nombres_pac") + " " + rs.getString("apellidos_pac"));
                lblEstado3.setText("Estado: " + rs.getString("estado_cita"));                
            }
        }catch(SQLException e){
            System.out.println("no se");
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
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        btnVerConsulta = new OtrasClases.BotonPersonalizado();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        lblMesAnio = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lblLunes = new javax.swing.JLabel();
        lblMartes = new javax.swing.JLabel();
        lblMiercoles = new javax.swing.JLabel();
        lblJueves = new javax.swing.JLabel();
        lblViernes = new javax.swing.JLabel();
        lblSabado = new javax.swing.JLabel();
        lblDomingo = new javax.swing.JLabel();
        diaSabado1 = new javax.swing.JLabel();
        diaDomingo1 = new javax.swing.JLabel();
        diaLunes2 = new javax.swing.JLabel();
        diaMartes2 = new javax.swing.JLabel();
        diaMiercoles2 = new javax.swing.JLabel();
        diaJueves2 = new javax.swing.JLabel();
        diaViernes2 = new javax.swing.JLabel();
        diaSabado2 = new javax.swing.JLabel();
        diaDomingo2 = new javax.swing.JLabel();
        diaLunes3 = new javax.swing.JLabel();
        diaMartes3 = new javax.swing.JLabel();
        diaMiercoles3 = new javax.swing.JLabel();
        diaJueves3 = new javax.swing.JLabel();
        diaViernes3 = new javax.swing.JLabel();
        diaSabado3 = new javax.swing.JLabel();
        diaDomingo3 = new javax.swing.JLabel();
        diaLunes4 = new javax.swing.JLabel();
        diaMartes4 = new javax.swing.JLabel();
        diaMiercoles4 = new javax.swing.JLabel();
        diaJueves4 = new javax.swing.JLabel();
        diaViernes4 = new javax.swing.JLabel();
        diaSabado4 = new javax.swing.JLabel();
        diaDomingo4 = new javax.swing.JLabel();
        diaLunes5 = new javax.swing.JLabel();
        diaMartes5 = new javax.swing.JLabel();
        diaMiercoles5 = new javax.swing.JLabel();
        diaJueves5 = new javax.swing.JLabel();
        diaViernes5 = new javax.swing.JLabel();
        diaSabado5 = new javax.swing.JLabel();
        diaDomingo5 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        lblFecha1 = new javax.swing.JLabel();
        lblHora1 = new javax.swing.JLabel();
        lblPaciente1 = new javax.swing.JLabel();
        lblEstado1 = new javax.swing.JLabel();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        lblFecha2 = new javax.swing.JLabel();
        lblHora2 = new javax.swing.JLabel();
        lblPaciente2 = new javax.swing.JLabel();
        lblEstado2 = new javax.swing.JLabel();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        lblFecha3 = new javax.swing.JLabel();
        lblHora3 = new javax.swing.JLabel();
        lblPaciente3 = new javax.swing.JLabel();
        lblEstado3 = new javax.swing.JLabel();

        setMaximumSize(new java.awt.Dimension(1134, 733));
        setMinimumSize(new java.awt.Dimension(1134, 733));
        setPreferredSize(new java.awt.Dimension(1134, 733));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 60));
        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 20));

        jLabel1.setForeground(new java.awt.Color(132, 116, 161));
        jLabel1.setText("Recordatorios");
        jPanel2.add(jLabel1);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(1134, 60));
        jPanel4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 25, 10));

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
        jPanel4.add(btnGuardar);

        btnVerConsulta.setBackground(new java.awt.Color(204, 171, 216));
        btnVerConsulta.setBorder(null);
        btnVerConsulta.setForeground(new java.awt.Color(255, 255, 255));
        btnVerConsulta.setText("Ver consulta");
        btnVerConsulta.setBorderColor(new java.awt.Color(204, 171, 216));
        btnVerConsulta.setColor(new java.awt.Color(204, 171, 216));
        btnVerConsulta.setColorClick(new java.awt.Color(132, 116, 161));
        btnVerConsulta.setColorOver(new java.awt.Color(132, 116, 161));
        btnVerConsulta.setPreferredSize(new java.awt.Dimension(180, 35));
        btnVerConsulta.setRadius(15);
        btnVerConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerConsultaActionPerformed(evt);
            }
        });
        jPanel4.add(btnVerConsulta);

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(750, 613));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setPreferredSize(new java.awt.Dimension(750, 55));
        jPanel8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 80, 20));

        lblMesAnio.setForeground(new java.awt.Color(135, 200, 208));
        lblMesAnio.setText("Octubre 2022");
        jPanel8.add(lblMesAnio);

        jPanel6.add(jPanel8, java.awt.BorderLayout.PAGE_START);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        panelRedondeado1.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(655, 465));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 5.png"))); // NOI18N
        jLabel2.setPreferredSize(new java.awt.Dimension(10, 465));
        panelRedondeado1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(85, 0, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 5.png"))); // NOI18N
        jLabel3.setText("jLabel3");
        jLabel3.setPreferredSize(new java.awt.Dimension(10, 465));
        panelRedondeado1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 0, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 5.png"))); // NOI18N
        jLabel4.setText("jLabel4");
        jLabel4.setPreferredSize(new java.awt.Dimension(10, 465));
        panelRedondeado1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(275, 0, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 5.png"))); // NOI18N
        jLabel5.setText("jLabel5");
        jLabel5.setPreferredSize(new java.awt.Dimension(10, 465));
        panelRedondeado1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 0, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 5.png"))); // NOI18N
        jLabel6.setText("jLabel6");
        jLabel6.setPreferredSize(new java.awt.Dimension(10, 465));
        panelRedondeado1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(465, 0, -1, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 5.png"))); // NOI18N
        jLabel7.setText("jLabel7");
        jLabel7.setPreferredSize(new java.awt.Dimension(10, 465));
        panelRedondeado1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 0, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 9.png"))); // NOI18N
        jLabel9.setPreferredSize(new java.awt.Dimension(660, 20));
        panelRedondeado1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 43, 660, 20));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 9.png"))); // NOI18N
        jLabel10.setPreferredSize(new java.awt.Dimension(660, 20));
        panelRedondeado1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 125, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 9.png"))); // NOI18N
        jLabel11.setPreferredSize(new java.awt.Dimension(660, 20));
        panelRedondeado1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 9.png"))); // NOI18N
        jLabel12.setPreferredSize(new java.awt.Dimension(660, 20));
        panelRedondeado1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 295, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Line 9.png"))); // NOI18N
        jLabel13.setPreferredSize(new java.awt.Dimension(660, 20));
        panelRedondeado1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 375, -1, -1));

        lblLunes.setForeground(new java.awt.Color(44, 175, 170));
        lblLunes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLunes.setText("Lunes");
        panelRedondeado1.add(lblLunes, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 80, -1));

        lblMartes.setForeground(new java.awt.Color(44, 175, 170));
        lblMartes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMartes.setText("Martes");
        panelRedondeado1.add(lblMartes, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 20, 80, -1));

        lblMiercoles.setForeground(new java.awt.Color(44, 175, 170));
        lblMiercoles.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMiercoles.setText("Miércoles");
        panelRedondeado1.add(lblMiercoles, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 20, 80, -1));

        lblJueves.setForeground(new java.awt.Color(44, 175, 170));
        lblJueves.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblJueves.setText("Jueves");
        panelRedondeado1.add(lblJueves, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 80, -1));

        lblViernes.setForeground(new java.awt.Color(44, 175, 170));
        lblViernes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblViernes.setText("Viernes");
        panelRedondeado1.add(lblViernes, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 20, 80, -1));

        lblSabado.setForeground(new java.awt.Color(44, 175, 170));
        lblSabado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSabado.setText("Sábado");
        panelRedondeado1.add(lblSabado, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 20, 80, -1));

        lblDomingo.setForeground(new java.awt.Color(44, 175, 170));
        lblDomingo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDomingo.setText("Domingo");
        panelRedondeado1.add(lblDomingo, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 20, 80, -1));

        diaSabado1.setForeground(new java.awt.Color(44, 175, 170));
        diaSabado1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaSabado1.setText("1");
        diaSabado1.setToolTipText("");
        diaSabado1.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaSabado1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 110, -1, -1));

        diaDomingo1.setForeground(new java.awt.Color(44, 175, 170));
        diaDomingo1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaDomingo1.setText("2");
        diaDomingo1.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaDomingo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(565, 110, -1, -1));

        diaLunes2.setForeground(new java.awt.Color(44, 175, 170));
        diaLunes2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaLunes2.setText("3");
        diaLunes2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaLunes2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 195, -1, -1));

        diaMartes2.setForeground(new java.awt.Color(44, 175, 170));
        diaMartes2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMartes2.setText("4");
        diaMartes2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMartes2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 195, -1, -1));

        diaMiercoles2.setForeground(new java.awt.Color(44, 175, 170));
        diaMiercoles2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMiercoles2.setText("5");
        diaMiercoles2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMiercoles2, new org.netbeans.lib.awtextra.AbsoluteConstraints(185, 195, -1, -1));

        diaJueves2.setForeground(new java.awt.Color(44, 175, 170));
        diaJueves2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaJueves2.setText("6");
        diaJueves2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaJueves2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 195, -1, -1));

        diaViernes2.setForeground(new java.awt.Color(44, 175, 170));
        diaViernes2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaViernes2.setText("7");
        diaViernes2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaViernes2, new org.netbeans.lib.awtextra.AbsoluteConstraints(375, 195, -1, -1));

        diaSabado2.setForeground(new java.awt.Color(44, 175, 170));
        diaSabado2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaSabado2.setText("8");
        diaSabado2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaSabado2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 195, -1, -1));

        diaDomingo2.setForeground(new java.awt.Color(44, 175, 170));
        diaDomingo2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaDomingo2.setText("9");
        diaDomingo2.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaDomingo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(566, 195, -1, -1));

        diaLunes3.setForeground(new java.awt.Color(44, 175, 170));
        diaLunes3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaLunes3.setText("10");
        diaLunes3.setToolTipText("");
        diaLunes3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaLunes3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 280, -1, -1));

        diaMartes3.setForeground(new java.awt.Color(44, 175, 170));
        diaMartes3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMartes3.setText("11");
        diaMartes3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMartes3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 280, -1, -1));

        diaMiercoles3.setForeground(new java.awt.Color(44, 175, 170));
        diaMiercoles3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMiercoles3.setText("12");
        diaMiercoles3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMiercoles3, new org.netbeans.lib.awtextra.AbsoluteConstraints(185, 280, -1, -1));

        diaJueves3.setForeground(new java.awt.Color(44, 175, 170));
        diaJueves3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaJueves3.setText("13");
        diaJueves3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaJueves3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 280, -1, -1));

        diaViernes3.setForeground(new java.awt.Color(44, 175, 170));
        diaViernes3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaViernes3.setText("14");
        diaViernes3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaViernes3, new org.netbeans.lib.awtextra.AbsoluteConstraints(375, 280, -1, -1));

        diaSabado3.setForeground(new java.awt.Color(44, 175, 170));
        diaSabado3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaSabado3.setText("15");
        diaSabado3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaSabado3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 280, -1, -1));

        diaDomingo3.setForeground(new java.awt.Color(44, 175, 170));
        diaDomingo3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaDomingo3.setText("16");
        diaDomingo3.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaDomingo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(565, 280, -1, -1));

        diaLunes4.setForeground(new java.awt.Color(44, 175, 170));
        diaLunes4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaLunes4.setText("17");
        diaLunes4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaLunes4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, -1, -1));

        diaMartes4.setForeground(new java.awt.Color(44, 175, 170));
        diaMartes4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMartes4.setText("18");
        diaMartes4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMartes4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 360, -1, -1));

        diaMiercoles4.setForeground(new java.awt.Color(44, 175, 170));
        diaMiercoles4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMiercoles4.setText("19");
        diaMiercoles4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMiercoles4, new org.netbeans.lib.awtextra.AbsoluteConstraints(185, 360, -1, -1));

        diaJueves4.setForeground(new java.awt.Color(44, 175, 170));
        diaJueves4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaJueves4.setText("20");
        diaJueves4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaJueves4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 360, -1, -1));

        diaViernes4.setForeground(new java.awt.Color(44, 175, 170));
        diaViernes4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaViernes4.setText("21");
        diaViernes4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaViernes4, new org.netbeans.lib.awtextra.AbsoluteConstraints(375, 360, -1, -1));

        diaSabado4.setForeground(new java.awt.Color(44, 175, 170));
        diaSabado4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaSabado4.setText("22");
        diaSabado4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaSabado4, new org.netbeans.lib.awtextra.AbsoluteConstraints(472, 360, -1, -1));

        diaDomingo4.setForeground(new java.awt.Color(44, 175, 170));
        diaDomingo4.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaDomingo4.setText("23");
        diaDomingo4.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaDomingo4, new org.netbeans.lib.awtextra.AbsoluteConstraints(566, 360, -1, -1));

        diaLunes5.setForeground(new java.awt.Color(44, 175, 170));
        diaLunes5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaLunes5.setText("24");
        diaLunes5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaLunes5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, -1, -1));

        diaMartes5.setForeground(new java.awt.Color(44, 175, 170));
        diaMartes5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMartes5.setText("25");
        diaMartes5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMartes5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 440, -1, -1));

        diaMiercoles5.setForeground(new java.awt.Color(44, 175, 170));
        diaMiercoles5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaMiercoles5.setText("26");
        diaMiercoles5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaMiercoles5, new org.netbeans.lib.awtextra.AbsoluteConstraints(185, 440, -1, -1));

        diaJueves5.setForeground(new java.awt.Color(44, 175, 170));
        diaJueves5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaJueves5.setText("27");
        diaJueves5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaJueves5, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 440, -1, -1));

        diaViernes5.setForeground(new java.awt.Color(44, 175, 170));
        diaViernes5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaViernes5.setText("28");
        diaViernes5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaViernes5, new org.netbeans.lib.awtextra.AbsoluteConstraints(375, 440, -1, -1));

        diaSabado5.setForeground(new java.awt.Color(44, 175, 170));
        diaSabado5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaSabado5.setText("29");
        diaSabado5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaSabado5, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 440, -1, -1));

        diaDomingo5.setForeground(new java.awt.Color(44, 175, 170));
        diaDomingo5.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        diaDomingo5.setText("30");
        diaDomingo5.setPreferredSize(new java.awt.Dimension(70, 15));
        panelRedondeado1.add(diaDomingo5, new org.netbeans.lib.awtextra.AbsoluteConstraints(567, 440, -1, -1));

        jPanel9.add(panelRedondeado1);

        jPanel6.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel6, java.awt.BorderLayout.LINE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 15, 30));

        panelRedondeado2.setBackground(new java.awt.Color(0, 140, 136));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(300, 150));
        panelRedondeado2.setRoundBottomLeft(50);
        panelRedondeado2.setRoundBottomRight(50);
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setRoundTopRight(50);
        panelRedondeado2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 30, 18));

        lblFecha1.setForeground(new java.awt.Color(255, 255, 255));
        lblFecha1.setText("Fecha:");
        lblFecha1.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado2.add(lblFecha1);

        lblHora1.setForeground(new java.awt.Color(255, 255, 255));
        lblHora1.setText("Hora:");
        lblHora1.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado2.add(lblHora1);

        lblPaciente1.setForeground(new java.awt.Color(255, 255, 255));
        lblPaciente1.setText("Paciente:");
        lblPaciente1.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado2.add(lblPaciente1);

        lblEstado1.setForeground(new java.awt.Color(255, 255, 255));
        lblEstado1.setText("Estado:");
        lblEstado1.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado2.add(lblEstado1);

        jPanel7.add(panelRedondeado2);

        panelRedondeado3.setBackground(new java.awt.Color(136, 201, 199));
        panelRedondeado3.setPreferredSize(new java.awt.Dimension(300, 150));
        panelRedondeado3.setRoundBottomLeft(50);
        panelRedondeado3.setRoundBottomRight(50);
        panelRedondeado3.setRoundTopLeft(50);
        panelRedondeado3.setRoundTopRight(50);
        panelRedondeado3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 30, 18));

        lblFecha2.setForeground(new java.awt.Color(255, 255, 255));
        lblFecha2.setText("Fecha:");
        lblFecha2.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado3.add(lblFecha2);

        lblHora2.setForeground(new java.awt.Color(255, 255, 255));
        lblHora2.setText("Hora:");
        lblHora2.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado3.add(lblHora2);

        lblPaciente2.setForeground(new java.awt.Color(255, 255, 255));
        lblPaciente2.setText("Paciente:");
        lblPaciente2.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado3.add(lblPaciente2);

        lblEstado2.setForeground(new java.awt.Color(255, 255, 255));
        lblEstado2.setText("Estado:");
        lblEstado2.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado3.add(lblEstado2);

        jPanel7.add(panelRedondeado3);

        panelRedondeado4.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado4.setPreferredSize(new java.awt.Dimension(300, 150));
        panelRedondeado4.setRoundBottomLeft(50);
        panelRedondeado4.setRoundBottomRight(50);
        panelRedondeado4.setRoundTopLeft(50);
        panelRedondeado4.setRoundTopRight(50);
        panelRedondeado4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 30, 18));

        lblFecha3.setForeground(new java.awt.Color(255, 255, 255));
        lblFecha3.setText("Fecha:");
        lblFecha3.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado4.add(lblFecha3);

        lblHora3.setForeground(new java.awt.Color(255, 255, 255));
        lblHora3.setText("Hora:");
        lblHora3.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado4.add(lblHora3);

        lblPaciente3.setForeground(new java.awt.Color(255, 255, 255));
        lblPaciente3.setText("Paciente:");
        lblPaciente3.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado4.add(lblPaciente3);

        lblEstado3.setForeground(new java.awt.Color(255, 255, 255));
        lblEstado3.setText("Estado:");
        lblEstado3.setPreferredSize(new java.awt.Dimension(250, 15));
        panelRedondeado4.add(lblEstado3);

        jPanel7.add(panelRedondeado4);

        jPanel5.add(jPanel7, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        new CambiaPanel(this, new Paneles.PCitas());
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnVerConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerConsultaActionPerformed
        // TODO add your handling code here:
         new CambiaPanel(this, new Paneles.PHistorialConsulta(1));
    }//GEN-LAST:event_btnVerConsultaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnGuardar;
    private OtrasClases.BotonPersonalizado btnVerConsulta;
    private javax.swing.JLabel diaDomingo1;
    private javax.swing.JLabel diaDomingo2;
    private javax.swing.JLabel diaDomingo3;
    private javax.swing.JLabel diaDomingo4;
    private javax.swing.JLabel diaDomingo5;
    private javax.swing.JLabel diaJueves2;
    private javax.swing.JLabel diaJueves3;
    private javax.swing.JLabel diaJueves4;
    private javax.swing.JLabel diaJueves5;
    private javax.swing.JLabel diaLunes2;
    private javax.swing.JLabel diaLunes3;
    private javax.swing.JLabel diaLunes4;
    private javax.swing.JLabel diaLunes5;
    private javax.swing.JLabel diaMartes2;
    private javax.swing.JLabel diaMartes3;
    private javax.swing.JLabel diaMartes4;
    private javax.swing.JLabel diaMartes5;
    private javax.swing.JLabel diaMiercoles2;
    private javax.swing.JLabel diaMiercoles3;
    private javax.swing.JLabel diaMiercoles4;
    private javax.swing.JLabel diaMiercoles5;
    private javax.swing.JLabel diaSabado1;
    private javax.swing.JLabel diaSabado2;
    private javax.swing.JLabel diaSabado3;
    private javax.swing.JLabel diaSabado4;
    private javax.swing.JLabel diaSabado5;
    private javax.swing.JLabel diaViernes2;
    private javax.swing.JLabel diaViernes3;
    private javax.swing.JLabel diaViernes4;
    private javax.swing.JLabel diaViernes5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lblDomingo;
    private javax.swing.JLabel lblEstado1;
    private javax.swing.JLabel lblEstado2;
    private javax.swing.JLabel lblEstado3;
    private javax.swing.JLabel lblFecha1;
    private javax.swing.JLabel lblFecha2;
    private javax.swing.JLabel lblFecha3;
    private javax.swing.JLabel lblHora1;
    private javax.swing.JLabel lblHora2;
    private javax.swing.JLabel lblHora3;
    private javax.swing.JLabel lblJueves;
    private javax.swing.JLabel lblLunes;
    private javax.swing.JLabel lblMartes;
    private javax.swing.JLabel lblMesAnio;
    private javax.swing.JLabel lblMiercoles;
    private javax.swing.JLabel lblPaciente1;
    private javax.swing.JLabel lblPaciente2;
    private javax.swing.JLabel lblPaciente3;
    private javax.swing.JLabel lblSabado;
    private javax.swing.JLabel lblViernes;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado2;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    private OtrasClases.PanelRedondeado panelRedondeado4;
    // End of variables declaration//GEN-END:variables
}
