/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.COdontograma;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.CambiaPanel;
import OtrasClases.Fuentes;
import OtrasClases.TextPrompt2;
import OtrasClases.TextPrompt;
import Vista.FrmConsultas;
import Vista.FrmPrimerUso;
import Vista.FrmPrincipal;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author alexm
 */
public class POdontograma extends javax.swing.JPanel {
    
    Fuentes tipoFuente;
    COdontograma c = new COdontograma();
    DefaultTableModel modelo;
    int id_pieza;
    FrmPrimerUso primeruso = new FrmPrimerUso();
    
    /**
     * Creates new form POdontograma
     */
    public POdontograma() {
        initComponents();
        fuentes();
        TextPrompt();
        String[] TituloTabla = {"N° de consultas", "Diagnóstico", "Número de pieza", "Posición","ID"};
        modelo = new DefaultTableModel(null, TituloTabla);
        tbOdontograma.setModel(modelo);
        tbOdontograma.getTableHeader().setReorderingAllowed(false);
        CargarFoto("/Imagenes/Rectangle 107 (1).png", jLabel3);
        cargarTabla();
        tbOdontograma.removeColumn(tbOdontograma.getColumnModel().getColumn(4));
        
    }
    
    void LimpiarCampos(){
        txtIDConsulta.setText("");
        txtDiagnostico.setText("");
        txtNPieza.setText("");
        txtPosicion.setText("");
    }
    
    void fuentes(){
        tipoFuente = new Fuentes();
        lblDetalle.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 20));
        lblCaries.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 17));
        jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 16));
        txtbuscar.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
        txtIDConsulta.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
        txtDiagnostico.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
        txtNPieza.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
        txtPosicion.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
        btnGuardar.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
        btnVerConsulta.setFont(tipoFuente.fuente(tipoFuente.Inter,0,15));
    }
    
    void TextPrompt(){
        TextPrompt ph2 = new TextPrompt("Buscar...", txtbuscar);
        TextPrompt2 ph3 = new TextPrompt2("N° de consulta", txtIDConsulta);
        TextPrompt2 ph4 = new TextPrompt2("Diagnóstico", txtDiagnostico);
        TextPrompt2 ph5 = new TextPrompt2("N° de pieza", txtNPieza);
        TextPrompt2 ph6 = new TextPrompt2("Posición", txtPosicion);
    }
    
    void cargarTabla(){
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = c.cargarTablaController();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("N° de consulta"), rs.getString("Diagnóstico"), rs.getString("Número de pieza"), rs.getString("Posición"),rs.getInt("id_detalle_consulta")};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }
    
    void CargarFoto(String ruta, JLabel label){
        ImageIcon imgi = new ImageIcon(getClass().getResource(ruta));
                 Image imgEscalada = imgi.getImage().getScaledInstance(90,
                 50, Image.SCALE_SMOOTH);
                 Icon iconoEscalado = new ImageIcon(imgEscalada);
                 label.setIcon(iconoEscalado);
    }
    
    void obtenerNumeroPieza(int texto){
        try{
             ResultSet rs = c.obtenerNumeroPiezaController(texto);
             if (rs.next())
            {
                id_pieza=rs.getInt("id_pieza");
            }else{
                 System.out.println("error");
             }
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    void IngresarOdontograma(){
        obtenerNumeroPieza(Integer.parseInt(txtNPieza.getText()));
        c.setIdConsulta(Integer.parseInt(txtIDConsulta.getText()));
        c.setdiagnostico(txtDiagnostico.getText());
        c.setIdPieza(id_pieza);
        c.setPosicion(Integer.parseInt(txtPosicion.getText()));
        boolean respuesta = c.registrarOdontogramaController();
        if (respuesta==true)
        {
            NotificacionCorrecta correcta = new NotificacionCorrecta(primeruso, true);
            NotificacionCorrecta.texto.setText("Odontograma ingresado exitosamente");
            correcta.setVisible(true);
            cargarTabla();
            LimpiarCampos();
        }else{
            NotificacionError error = new NotificacionError(primeruso, true);
            NotificacionError.CodigoError.setText("UH-0029");
            NotificacionError.texto.setText("Ha ocurrido un error. Verificar datos.");
            error.setVisible(true);
        }
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        lblDetalle = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        panel = new OtrasClases.PanelRedondeado();
        txtIDConsulta = new OtrasClases.JtextFieldPersonalizado();
        txtDiagnostico = new OtrasClases.JtextFieldPersonalizado();
        txtNPieza = new OtrasClases.JtextFieldPersonalizado();
        txtPosicion = new OtrasClases.JtextFieldPersonalizado();
        btnVerConsulta = new OtrasClases.BotonPersonalizado();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        jPanel9 = new javax.swing.JPanel();
        lblCaries = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtbuscar = new OtrasClases.JtextFieldPersonalizado();
        jPanel12 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbOdontograma = new rojerusan.RSTableMetro();
        btnEliminar = new OtrasClases.BotonPersonalizado();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 60));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 99 (2).png"))); // NOI18N
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 15, -1, -1));

        jLabel3.setForeground(new java.awt.Color(145, 130, 171));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 107 (1).png"))); // NOI18N
        jLabel3.setText("Posición");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 10, -1, 50));

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel4.setPreferredSize(new java.awt.Dimension(1134, 55));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(700, 55));
        jPanel6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 20));

        lblDetalle.setForeground(new java.awt.Color(145, 130, 171));
        lblDetalle.setText("Detalle de odontograma");
        jPanel6.add(lblDetalle);

        jPanel4.add(jPanel6, java.awt.BorderLayout.LINE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 434, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 55, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel7, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setPreferredSize(new java.awt.Dimension(710, 618));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setPreferredSize(new java.awt.Dimension(710, 360));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 100 (1).png"))); // NOI18N
        jPanel13.add(jLabel2);

        jPanel8.add(jPanel13, java.awt.BorderLayout.PAGE_START);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));

        panel.setBackground(new java.awt.Color(243, 235, 243));
        panel.setPreferredSize(new java.awt.Dimension(650, 190));
        panel.setRoundBottomLeft(50);
        panel.setRoundBottomRight(50);
        panel.setRoundTopLeft(50);
        panel.setRoundTopRight(50);
        panel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 25, 25));

        txtIDConsulta.setEditable(false);
        txtIDConsulta.setBackground(new java.awt.Color(227, 209, 232));
        txtIDConsulta.setForeground(new java.awt.Color(132, 116, 161));
        txtIDConsulta.setPreferredSize(new java.awt.Dimension(250, 35));
        panel.add(txtIDConsulta);

        txtDiagnostico.setBackground(new java.awt.Color(227, 209, 232));
        txtDiagnostico.setForeground(new java.awt.Color(132, 116, 161));
        txtDiagnostico.setPreferredSize(new java.awt.Dimension(250, 35));
        panel.add(txtDiagnostico);

        txtNPieza.setBackground(new java.awt.Color(227, 209, 232));
        txtNPieza.setForeground(new java.awt.Color(132, 116, 161));
        txtNPieza.setPreferredSize(new java.awt.Dimension(250, 35));
        panel.add(txtNPieza);

        txtPosicion.setBackground(new java.awt.Color(227, 209, 232));
        txtPosicion.setForeground(new java.awt.Color(132, 116, 161));
        txtPosicion.setPreferredSize(new java.awt.Dimension(250, 35));
        panel.add(txtPosicion);

        btnVerConsulta.setBorder(null);
        btnVerConsulta.setForeground(new java.awt.Color(255, 255, 255));
        btnVerConsulta.setText("Ver consultas");
        btnVerConsulta.setBorderColor(new java.awt.Color(204, 171, 216));
        btnVerConsulta.setColor(new java.awt.Color(204, 171, 216));
        btnVerConsulta.setColorClick(new java.awt.Color(132, 116, 161));
        btnVerConsulta.setColorOver(new java.awt.Color(132, 116, 161));
        btnVerConsulta.setPreferredSize(new java.awt.Dimension(170, 35));
        btnVerConsulta.setRadius(15);
        btnVerConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerConsultaActionPerformed(evt);
            }
        });
        panel.add(btnVerConsulta);

        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColorClick(new java.awt.Color(132, 116, 161));
        btnGuardar.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardar.setPreferredSize(new java.awt.Dimension(170, 35));
        btnGuardar.setRadius(15);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panel.add(btnGuardar);

        jPanel14.add(panel);

        jPanel8.add(jPanel14, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel8, java.awt.BorderLayout.LINE_START);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new java.awt.BorderLayout());

        lblCaries.setForeground(new java.awt.Color(145, 130, 171));
        lblCaries.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCaries.setText("Odontograma del paciente");
        jPanel9.add(lblCaries, java.awt.BorderLayout.PAGE_START);

        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(424, 60));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 20));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 53 (1).png"))); // NOI18N
        jPanel11.add(jLabel4);

        txtbuscar.setBackground(new java.awt.Color(200, 240, 239));
        txtbuscar.setForeground(new java.awt.Color(47, 186, 181));
        txtbuscar.setPreferredSize(new java.awt.Dimension(330, 35));
        txtbuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtbuscarKeyReleased(evt);
            }
        });
        jPanel11.add(txtbuscar);

        jPanel10.add(jPanel11, java.awt.BorderLayout.PAGE_START);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 10));

        tbOdontograma.setModel(new javax.swing.table.DefaultTableModel(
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
        tbOdontograma.setColorBackgoundHead(new java.awt.Color(204, 171, 216));
        tbOdontograma.setColorBordeFilas(new java.awt.Color(148, 72, 175));
        tbOdontograma.setColorBordeHead(new java.awt.Color(204, 171, 216));
        tbOdontograma.setColorFilasBackgound1(new java.awt.Color(230, 214, 234));
        tbOdontograma.setColorFilasBackgound2(new java.awt.Color(230, 214, 234));
        tbOdontograma.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbOdontograma.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbOdontograma.setColorSelBackgound(new java.awt.Color(132, 116, 161));
        tbOdontograma.setPreferredScrollableViewportSize(new java.awt.Dimension(400, 370));
        tbOdontograma.setPreferredSize(new java.awt.Dimension(400, 64));
        tbOdontograma.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbOdontogramaMouseClicked(evt);
            }
        });
        tbOdontograma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbOdontogramaKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tbOdontograma);

        jPanel12.add(jScrollPane1);

        btnEliminar.setBackground(new java.awt.Color(204, 171, 216));
        btnEliminar.setBorder(null);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColorClick(new java.awt.Color(132, 116, 161));
        btnEliminar.setColorOver(new java.awt.Color(132, 116, 161));
        btnEliminar.setEnabled(false);
        btnEliminar.setPreferredSize(new java.awt.Dimension(170, 35));
        btnEliminar.setRadius(15);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel12.add(btnEliminar);

        jPanel10.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanel9.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel5.add(jPanel9, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        // TODO add your handling code here:
        new CambiaPanel(FrmPrincipal.ContenedorPaneles, new Paneles.PExpedientes());
    }//GEN-LAST:event_jLabel1MouseClicked

    private void btnVerConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerConsultaActionPerformed
        // TODO add your handling code here:
        FrmConsultas consulta = new FrmConsultas();
        consulta.setVisible(true);
    }//GEN-LAST:event_btnVerConsultaActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        if (txtIDConsulta.getText().isEmpty()||txtDiagnostico.getText().isEmpty()||txtNPieza.getText().isEmpty()||txtPosicion.getText().isEmpty())
        {
            NotificacionError error = new NotificacionError(primeruso, true);
            NotificacionError.CodigoError.setText("UH-0029");
            NotificacionError.texto.setText("No se permiten campos vacios.");
            error.setVisible(true);
        }else{
            IngresarOdontograma();
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void tbOdontogramaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbOdontogramaKeyReleased
        // TODO add your handling code here:
        if(evt.getKeyCode() == KeyEvent.VK_ENTER)
        {
            JTable rcp = (JTable) evt.getSource();
            if (rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString().equals("")||rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).equals("")||rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).equals("")||rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).equals(""))
            {
                NotificacionError error = new NotificacionError(primeruso, true);
                NotificacionError.CodigoError.setText("UH-0029");
                NotificacionError.texto.setText("No se permiten campos vacios.");
                error.setVisible(true);
            }else{
                c.setIdConsulta(Integer.parseInt(rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString()));
                c.setdiagnostico(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
                int pieza = (Integer.parseInt(rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString()));
                obtenerNumeroPieza(pieza);
                c.setIdPieza(id_pieza);
                c.setPosicion(Integer.parseInt(rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString()));
                c.setIdDetalle(Integer.parseInt(rcp.getModel().getValueAt(rcp.getSelectedRow(), 4).toString()));
                boolean respuesta = c.ActualizarOdontogramaController();
                if (respuesta == true)
                {
                    NotificacionCorrecta correcta = new NotificacionCorrecta(primeruso, true);
                    NotificacionCorrecta.texto.setText("Odontograma actualizado exitosamente");
                    correcta.setVisible(true);
                    cargarTabla();
                } else
                {
                    NotificacionError error = new NotificacionError(primeruso, true);
                    NotificacionError.CodigoError.setText("UH-0029");
                    NotificacionError.texto.setText("Ha ocurrido un error. Verificar datos.");
                    error.setVisible(true);
            }
            }
        }
    }//GEN-LAST:event_tbOdontogramaKeyReleased

    private void txtbuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtbuscarKeyReleased
        // TODO add your handling code here:
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = c.searchOdontogramaController(txtbuscar.getText()+"%");
            while (rs.next()) {
                Object[] oValores = {rs.getInt("N° de Consulta"), rs.getString("Diagnóstico"), rs.getInt("Número de pieza"), rs.getInt("Posición"),rs.getString("id_detalle_consulta")};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }//GEN-LAST:event_txtbuscarKeyReleased

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        boolean respuesta = c.EliminarOdontogramaController();
        if (respuesta==true)
        {
            NotificacionCorrecta correcta = new NotificacionCorrecta(primeruso, true);
                    NotificacionCorrecta.texto.setText("Odontograma eliminado exitosamente");
                    correcta.setVisible(true);
                    cargarTabla();
                    btnEliminar.setEnabled(false);
        }else{
            NotificacionError error = new NotificacionError(primeruso, true);
                    NotificacionError.CodigoError.setText("UH-0029");
                    NotificacionError.texto.setText("Ha ocurrido un error. Verificar datos.");
                    error.setVisible(true);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void tbOdontogramaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbOdontogramaMouseClicked
        // TODO add your handling code here:
         if (evt.getClickCount() == 1) {
             btnEliminar.setEnabled(true);
            JTable rcp = (JTable) evt.getSource();
            c.setIdDetalle(Integer.parseInt(rcp.getModel().getValueAt(rcp.getSelectedRow(), 4).toString()));
         }
    }//GEN-LAST:event_tbOdontogramaMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnEliminar;
    private OtrasClases.BotonPersonalizado btnGuardar;
    private OtrasClases.BotonPersonalizado btnVerConsulta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCaries;
    private javax.swing.JLabel lblDetalle;
    private OtrasClases.PanelRedondeado panel;
    private rojerusan.RSTableMetro tbOdontograma;
    private OtrasClases.JtextFieldPersonalizado txtDiagnostico;
    public static OtrasClases.JtextFieldPersonalizado txtIDConsulta;
    private OtrasClases.JtextFieldPersonalizado txtNPieza;
    private OtrasClases.JtextFieldPersonalizado txtPosicion;
    private OtrasClases.JtextFieldPersonalizado txtbuscar;
    // End of variables declaration//GEN-END:variables
}
