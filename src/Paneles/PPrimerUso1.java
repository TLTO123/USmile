/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Paneles;

import Controlador.CEmpresa;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.CambiaPanel;
import OtrasClases.TextPrompt2;
import Vista.FrmPrimerUso;
import java.awt.Image;
import java.awt.event.ItemEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.DefaultCaret;

/**
 *
 * @author alexm
 */
public class PPrimerUso1 extends javax.swing.JPanel {
    private byte[] icono;
    private ImageIcon imgi;
    private List myArrayList;
    private int TipoEmpresa;
    private boolean disabled=true;
    DefaultComboBoxModel<String> modelocombo;
    Clip clip;
    
    /**
     * Creates new form PPrimerUso1
     */
    public PPrimerUso1() {
        initComponents();
        jScrollPane1.setBorder(null);
        textPrompt();
        CargarComboTipoEmpresa();
        try {
                    this.setVisible(true);
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(FrmPrimerUso.class.getName()).log(Level.SEVERE, null, ex);
                }
        sonido("PrimerUso3");
    }
    
    void sonido(String ruta){
        try
        {
            clip=AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(getClass().getResource("/Audios/"+ruta+".wav")));
            clip.start();
        } catch (Exception e)
        {
            System.out.println("error");
        }
    }
        
    void textPrompt(){
        TextPrompt2 ph2 = new TextPrompt2("Nombre de la clínica", txtNombreClinica);
        TextPrompt2 ph3 = new TextPrompt2("Representante legal", txtRepresentante);
        TextPrompt2 ph4 = new TextPrompt2("NIT", txtNIT);
        TextPrompt2 ph5 = new TextPrompt2("NRC", txtNRC);
        TextPrompt2 ph6 = new TextPrompt2("Dirección", txtdireccion);
    }
    
    void LimpiarCampos(){
        txtNombreClinica.setText("");
        txtRepresentante.setText("");
        txtNIT.setText("");
        txtNRC.setText("");
        txtdireccion.setText("");
    }
    
    void bloquear(){
        txtNombreClinica.setEnabled(false);
        txtRepresentante.setEnabled(false);
        txtNIT.setEnabled(false);
        txtNRC.setEnabled(false);
        txtdireccion.setEnabled(false);
        cmbTipoEmpresa.setEnabled(false);
        btnGuardarEmpresa.setEnabled(false);
    }
    
    final void CargarComboTipoEmpresa() {
        CEmpresa objeEmpresa = new CEmpresa();
        myArrayList = new ArrayList();
        try {
            ResultSet rs = objeEmpresa.CargarTipoEmpresaResultSet();
            if (rs.next()) {
                modelocombo = new DefaultComboBoxModel<>();
                modelocombo.addElement("Elija una opción");
                do {
                    myArrayList.add(rs.getInt("id_tipo_empresa"));
                    modelocombo.addElement(rs.getString("tipo_empresa"));
                    cmbTipoEmpresa.setModel(modelocombo);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }//End catch
    }//End method

    
    void guardarEmpresa(){
        FrmPrimerUso primeruso = new FrmPrimerUso();
         if (txtNombreClinica.getText().isEmpty()||txtRepresentante.getText().isEmpty()||txtNIT.getText().isEmpty()||txtdireccion.getText().isEmpty()||txtNRC.getText().isEmpty()) {
             
             NotificacionError error = new NotificacionError(primeruso, true);
             error.CodigoError.setText("UH-E0025: ");
             error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
             error.setVisible(true);
        }else{
             CEmpresa empresacontroller = new CEmpresa();
             empresacontroller.setNombreEmpresa(txtNombreClinica.getText());
             empresacontroller.setNIT(txtNIT.getText());
             empresacontroller.setRepresentante(txtRepresentante.getText());
             empresacontroller.setNRC(txtNRC.getText());
             empresacontroller.setDireccion(txtdireccion.getText());
             empresacontroller.setLogo(icono);
             empresacontroller.setTipoEmpresa(TipoEmpresa);
             boolean respuesta = empresacontroller.registrarEmpresaControlller();
             if (respuesta==true) {
                 disabled=false;
                 LimpiarCampos();
                 bloquear();
                 lblSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Siguiente.png")));
                 flecha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha gris.png")));
                 NotificacionCorrecta correcta = new NotificacionCorrecta(primeruso, true);
                 correcta.texto.setText("Empresa registrada exitosamente.");
                 correcta.setVisible(true);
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

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        lblSiguiente = new javax.swing.JLabel();
        flecha = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        jLabel1 = new javax.swing.JLabel();
        txtNombreClinica = new OtrasClases.JtextFieldPersonalizado();
        txtRepresentante = new OtrasClases.JtextFieldPersonalizado();
        txtNIT = new OtrasClases.JtextFieldPersonalizado();
        txtNRC = new OtrasClases.JtextFieldPersonalizado();
        cmbTipoEmpresa = new OtrasClases.ComboboxRosado();
        btnGuardarEmpresa = new OtrasClases.BotonPersonalizado();
        logoEmpresa = new OtrasClases.ImagenUsuario();
        btnBuscar = new OtrasClases.BotonPersonalizado();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtdireccion = new OtrasClases.TextAreaRedondeado();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(936, 10));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 936, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(936, 74));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new javax.swing.BoxLayout(jPanel7, javax.swing.BoxLayout.LINE_AXIS));

        lblSiguiente.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Siguiente gris.png"))); // NOI18N
        lblSiguiente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblSiguiente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSiguienteMouseClicked(evt);
            }
        });
        jPanel7.add(lblSiguiente);

        flecha.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        flecha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha gris.png"))); // NOI18N
        flecha.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        flecha.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                flechaMouseClicked(evt);
            }
        });
        jPanel7.add(flecha);

        jPanel3.add(jPanel7, java.awt.BorderLayout.LINE_END);

        add(jPanel3, java.awt.BorderLayout.PAGE_END);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setMinimumSize(new java.awt.Dimension(207, 100));
        jPanel4.setName(""); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 207, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 537, Short.MAX_VALUE)
        );

        add(jPanel4, java.awt.BorderLayout.LINE_END);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(214, 449));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/1.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 60));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/circuloMorado.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1, 1, 80, 80));

        jPanel5.add(jPanel1);

        add(jPanel5, java.awt.BorderLayout.LINE_START);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new java.awt.BorderLayout());

        panelRedondeado1.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Creación de clinica.png"))); // NOI18N

        txtNombreClinica.setBackground(new java.awt.Color(227, 209, 232));
        txtNombreClinica.setForeground(new java.awt.Color(132, 116, 161));

        txtRepresentante.setBackground(new java.awt.Color(227, 209, 232));
        txtRepresentante.setForeground(new java.awt.Color(132, 116, 161));

        txtNIT.setBackground(new java.awt.Color(227, 209, 232));
        txtNIT.setForeground(new java.awt.Color(132, 116, 161));

        txtNRC.setBackground(new java.awt.Color(227, 209, 232));
        txtNRC.setForeground(new java.awt.Color(132, 116, 161));

        cmbTipoEmpresa.setBackground(new java.awt.Color(227, 209, 232));
        cmbTipoEmpresa.setForeground(new java.awt.Color(132, 116, 161));
        cmbTipoEmpresa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tipo empresa" }));
        cmbTipoEmpresa.setLabeText("");
        cmbTipoEmpresa.setLineColor(new java.awt.Color(227, 209, 232));
        cmbTipoEmpresa.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbTipoEmpresaItemStateChanged(evt);
            }
        });

        btnGuardarEmpresa.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardarEmpresa.setBorder(null);
        btnGuardarEmpresa.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarEmpresa.setText("Guardar");
        btnGuardarEmpresa.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardarEmpresa.setColor(new java.awt.Color(204, 171, 216));
        btnGuardarEmpresa.setColorClick(new java.awt.Color(204, 171, 216));
        btnGuardarEmpresa.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardarEmpresa.setFocusPainted(false);
        btnGuardarEmpresa.setPreferredSize(new java.awt.Dimension(87, 32));
        btnGuardarEmpresa.setRadius(15);
        btnGuardarEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarEmpresaActionPerformed(evt);
            }
        });

        logoEmpresa.setGradientColor1(new java.awt.Color(132, 116, 161));
        logoEmpresa.setGradientColor2(new java.awt.Color(204, 171, 216));

        btnBuscar.setBorder(null);
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnBuscar.setColor(new java.awt.Color(204, 171, 216));
        btnBuscar.setColorClick(new java.awt.Color(204, 171, 216));
        btnBuscar.setColorOver(new java.awt.Color(132, 116, 161));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setPreferredSize(new java.awt.Dimension(87, 32));
        btnBuscar.setRadius(15);
        btnBuscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnBuscarMouseClicked(evt);
            }
        });

        txtdireccion.setBackground(new java.awt.Color(227, 209, 232));
        txtdireccion.setForeground(new java.awt.Color(132, 116, 161));
        txtdireccion.setLineWrap(true);
        txtdireccion.setRows(3);
        txtdireccion.setRadius(15);
        jScrollPane1.setViewportView(txtdireccion);

        javax.swing.GroupLayout panelRedondeado1Layout = new javax.swing.GroupLayout(panelRedondeado1);
        panelRedondeado1.setLayout(panelRedondeado1Layout);
        panelRedondeado1Layout.setHorizontalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(185, 185, 185)
                .addComponent(btnGuardarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1)
                    .addComponent(txtNRC, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 294, Short.MAX_VALUE)
                    .addComponent(txtNIT, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtRepresentante, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNombreClinica, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbTipoEmpresa, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(46, 46, 46)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(logoEmpresa, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );
        panelRedondeado1Layout.setVerticalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(txtNombreClinica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addComponent(txtRepresentante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtNIT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtNRC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cmbTipoEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addComponent(logoEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(263, 263, 263))))
        );

        jPanel6.add(panelRedondeado1, java.awt.BorderLayout.CENTER);

        add(jPanel6, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBuscarMouseClicked
        // TODO add your handling code here:
        CEmpresa empresacontroller = new CEmpresa();
        JFileChooser fc= new JFileChooser();
        fc.setDialogTitle("Buscar imagen");
        FileNameExtensionFilter fil = new FileNameExtensionFilter("JPG, PNG & GIF", "jpg", "png", "gif");
        fc.setFileFilter(fil);
        if (fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) {
            String ruta = fc.getSelectedFile().getAbsolutePath();
            Image image=(new ImageIcon(fc.getSelectedFile().toString()).getImage());
           logoEmpresa.setImage(new javax.swing.ImageIcon(image));
            try {
             File rutapath = new File(ruta);
             icono = new byte[(int) rutapath.length()];
             InputStream input = new FileInputStream(rutapath);
             input.read(icono);
             empresacontroller.setLogo(icono);
            } catch (Exception e) {
                empresacontroller.setLogo(null);
            }
            

        }
    }//GEN-LAST:event_btnBuscarMouseClicked

    private void btnGuardarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarEmpresaActionPerformed
        // TODO add your handling code here:
       guardarEmpresa();
    }//GEN-LAST:event_btnGuardarEmpresaActionPerformed

    private void cmbTipoEmpresaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbTipoEmpresaItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbTipoEmpresa.getSelectedIndex();
            if (pos == 0) {
                TipoEmpresa = 0;
            } else {
                int dim = myArrayList.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        TipoEmpresa = (int) myArrayList.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbTipoEmpresaItemStateChanged

    private void lblSiguienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSiguienteMouseClicked
        // TODO add your handling code here:
        if (disabled==false) {
            new CambiaPanel(this, new Paneles.PPrimerUso2());
 
        }
        
    }//GEN-LAST:event_lblSiguienteMouseClicked

    private void flechaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_flechaMouseClicked
        // TODO add your handling code here:
        if (disabled==false) {
            new CambiaPanel(this, new Paneles.PPrimerUso2());
        }
         
    }//GEN-LAST:event_flechaMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnBuscar;
    private OtrasClases.BotonPersonalizado btnGuardarEmpresa;
    private OtrasClases.ComboboxRosado cmbTipoEmpresa;
    private javax.swing.JLabel flecha;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblSiguiente;
    private OtrasClases.ImagenUsuario logoEmpresa;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.JtextFieldPersonalizado txtNIT;
    private OtrasClases.JtextFieldPersonalizado txtNRC;
    private OtrasClases.JtextFieldPersonalizado txtNombreClinica;
    private OtrasClases.JtextFieldPersonalizado txtRepresentante;
    private OtrasClases.TextAreaRedondeado txtdireccion;
    // End of variables declaration//GEN-END:variables
}
