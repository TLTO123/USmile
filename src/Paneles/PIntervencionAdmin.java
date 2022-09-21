/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Paneles;

import Controlador.CRecuperacionClave;
import Controlador.CValidacionesComunes;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.CambiaPanel;
import OtrasClases.TextPrompt;
import Vista.FrmMenuRecuperacion;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author alexm
 */
public class PIntervencionAdmin extends javax.swing.JPanel {
    
    int cargo;
    FrmMenuRecuperacion principal = new FrmMenuRecuperacion();
    CRecuperacionClave recuperacionController = new CRecuperacionClave();
    CValidacionesComunes encriptar = new CValidacionesComunes();
    
    /**
     * Creates new form PIntervencionAdmin
     */
    public PIntervencionAdmin() {
        initComponents();
        TextPrompt();
        jTextField1.setVisible(false);
        setJTexFieldChanged(jTextField1);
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
         new CambiaPanel(jPanel1 , new Paneles.PMenuRecuperacion());
         FrmMenuRecuperacion.panel=0;
    }

    
    
    void TextPrompt(){
        TextPrompt ph1 = new TextPrompt("Ingrese su usuario", txtUsuarioAdmin);
        TextPrompt ph2 = new TextPrompt("Usuario a recuperar", txtUsuarioR);
        TextPrompt ph3 = new TextPrompt("Ingrese su contraseña", txtClaveAdmin);
        TextPrompt ph4 = new TextPrompt("Nueva contraseña", txtClaveR1);
        TextPrompt ph5 = new TextPrompt("Confirmación de contraseña", txtClaveR2);
    }
    
    void limpiarCamposAdmin(){
        txtUsuarioAdmin.setEnabled(false);
        txtClaveAdmin.setEnabled(false);
        btnVerificarAdmin.setEnabled(false);
        txtUsuarioAdmin.setText("");
        txtClaveAdmin.setText("");
    }
    
    void desbloquearCamposUsuario(){
        txtUsuarioR.setEnabled(true);
        txtClaveR1.setEnabled(true);
        txtClaveR2.setEnabled(true);
        btnGuardar.setEnabled(true);
    }
    
    void desbloquearCamposAdmin(){
        txtUsuarioR.setEnabled(false);
        txtClaveR1.setEnabled(false);
        txtClaveR2.setEnabled(false);
        btnGuardar.setEnabled(false);
        txtUsuarioAdmin.setEnabled(true);
        txtClaveAdmin.setEnabled(true);
        btnVerificarAdmin.setEnabled(true);
    }
    
    void ComprobarAdmin(){
        try{
            recuperacionController.setUsuario_admin(txtUsuarioAdmin.getText());
            recuperacionController.setClave_admin(encriptar.ecnode(String.valueOf(txtClaveAdmin.getPassword())));
            ResultSet rs = recuperacionController.obtenerUsuarioResultSet();
            if (rs.next()) {
                cargo=rs.getInt("id_cargo");
                if (cargo==1) {
                    limpiarCamposAdmin();
                    desbloquearCamposUsuario();
                    NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                    correcta.texto.setText("Administrador verificado correctamente");
                    correcta.setVisible(true);        
                }else{
                    NotificacionError error = new NotificacionError(principal, true);
                    error.texto.setText("El usuario ingresado no es un administrador. Verificar datos.");
                    error.setVisible(true);
                }
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("El usuario ingresado no ha podido ser encontrado. Verificar datos.");
                error.setVisible(true);
            }
        }catch(SQLException e){
            
        }
    }
    
    void ComprobarCargoUsuario(){
        try{
            ResultSet rs = recuperacionController.obtenerCargoUsuarioResultSet();
            if (rs.next()) {
                cargo=rs.getInt("id_cargo");
            }
        }catch(SQLException e){
            
        }
    }
    
    void ActualizarClaveUser(){
        if (txtUsuarioR.getText().isEmpty()|| txtClaveR1.getText().isEmpty()||txtClaveR2.getText().isEmpty()) {
            NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("No se permiten campos vacíos.");
                error.setVisible(true);
        }else{
            recuperacionController.setUsuario_r(txtUsuarioR.getText());
            recuperacionController.setClave_r(encriptar.ecnode(String.valueOf(txtClaveR2.getPassword())));
            String c1= String.valueOf(txtClaveR1.getPassword());
            String c2= String.valueOf(txtClaveR2.getPassword());
            if (c1.equals(c2)) {
                 ComprobarCargoUsuario();
                if (cargo!=1) {
                    boolean respuesta = recuperacionController.actualizarUsuario();
                if (respuesta==true) {
                    desbloquearCamposAdmin();
                    NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                    correcta.texto.setText("Contraseña actualizada exitosamente.");
                    correcta.setVisible(true);       
                }else{
                    NotificacionError error = new NotificacionError(principal, true);
                    error.texto.setText("Las contraseña no se pudo actualizar. Verificar datos.");
                    error.setVisible(true);
                }
                }else{
                    NotificacionError error = new NotificacionError(principal, true);
                    error.texto.setText("No se puede actualizar la contraseña de un usuario admin. Verificar datos.");
                    error.setVisible(true);
                }
            }else{
                 NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Las contraseñas son no coinciden. Verificar contraseña");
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
        Contenedor = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        PanelAdmin = new OtrasClases.PanelRedondeado();
        btnAdmin = new OtrasClases.BotonPersonalizado();
        jLabel3 = new javax.swing.JLabel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        txtUsuarioAdmin = new OtrasClases.JtextFieldPersonalizado();
        btnVerificarAdmin = new OtrasClases.BotonPersonalizado();
        txtUsuarioR = new OtrasClases.JtextFieldPersonalizado();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        txtClaveAdmin = new OtrasClases.BordeRedondeado();
        txtClaveR1 = new OtrasClases.BordeRedondeado();
        txtClaveR2 = new OtrasClases.BordeRedondeado();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setLayout(new java.awt.BorderLayout());

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Polygon 2 (1).png"))); // NOI18N

        PanelAdmin.setBackground(new java.awt.Color(0, 140, 136));
        PanelAdmin.setPreferredSize(new java.awt.Dimension(264, 418));
        PanelAdmin.setRoundBottomLeft(50);
        PanelAdmin.setRoundBottomRight(50);
        PanelAdmin.setRoundTopLeft(50);
        PanelAdmin.setRoundTopRight(50);
        PanelAdmin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnAdmin.setBorder(null);
        btnAdmin.setForeground(new java.awt.Color(0, 140, 136));
        btnAdmin.setText("Intervención de administrador");
        btnAdmin.setBorderColor(new java.awt.Color(204, 204, 204));
        btnAdmin.setColorClick(new java.awt.Color(255, 255, 255));
        btnAdmin.setColorOver(new java.awt.Color(255, 255, 255));
        btnAdmin.setFocusPainted(false);
        btnAdmin.setPreferredSize(new java.awt.Dimension(224, 49));
        btnAdmin.setRadius(15);
        PanelAdmin.add(btnAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 33, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 63.png"))); // NOI18N
        PanelAdmin.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 144, 224, -1));

        panelRedondeado1.setBackground(new java.awt.Color(0, 140, 136));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(536, 506));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);

        txtUsuarioAdmin.setBackground(new java.awt.Color(200, 240, 239));
        txtUsuarioAdmin.setForeground(new java.awt.Color(47, 186, 181));
        txtUsuarioAdmin.setCaretColor(new java.awt.Color(47, 186, 181));
        txtUsuarioAdmin.setPreferredSize(new java.awt.Dimension(415, 36));

        btnVerificarAdmin.setBackground(new java.awt.Color(1, 111, 107));
        btnVerificarAdmin.setBorder(null);
        btnVerificarAdmin.setForeground(new java.awt.Color(255, 255, 255));
        btnVerificarAdmin.setText("Verificar administrador");
        btnVerificarAdmin.setBorderColor(new java.awt.Color(1, 111, 107));
        btnVerificarAdmin.setColor(new java.awt.Color(1, 111, 107));
        btnVerificarAdmin.setColorClick(new java.awt.Color(52, 140, 137));
        btnVerificarAdmin.setColorOver(new java.awt.Color(52, 140, 137));
        btnVerificarAdmin.setFocusPainted(false);
        btnVerificarAdmin.setPreferredSize(new java.awt.Dimension(415, 30));
        btnVerificarAdmin.setRadius(15);
        btnVerificarAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerificarAdminActionPerformed(evt);
            }
        });

        txtUsuarioR.setBackground(new java.awt.Color(200, 240, 239));
        txtUsuarioR.setForeground(new java.awt.Color(47, 186, 181));
        txtUsuarioR.setCaretColor(new java.awt.Color(47, 186, 181));
        txtUsuarioR.setEnabled(false);
        txtUsuarioR.setPreferredSize(new java.awt.Dimension(415, 36));

        btnGuardar.setBackground(new java.awt.Color(1, 111, 107));
        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(1, 111, 107));
        btnGuardar.setColor(new java.awt.Color(1, 111, 107));
        btnGuardar.setColorClick(new java.awt.Color(52, 140, 137));
        btnGuardar.setColorOver(new java.awt.Color(52, 140, 137));
        btnGuardar.setEnabled(false);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setPreferredSize(new java.awt.Dimension(415, 30));
        btnGuardar.setRadius(15);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        txtClaveAdmin.setBackground(new java.awt.Color(200, 240, 239));
        txtClaveAdmin.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClaveAdmin.setForeground(new java.awt.Color(47, 186, 181));
        txtClaveAdmin.setCaretColor(new java.awt.Color(47, 186, 181));
        txtClaveAdmin.setPreferredSize(new java.awt.Dimension(415, 30));
        txtClaveAdmin.setRoundBottomLeft(15);
        txtClaveAdmin.setRoundBottomRight(15);
        txtClaveAdmin.setRoundTopLeft(15);
        txtClaveAdmin.setRoundTopRight(15);

        txtClaveR1.setBackground(new java.awt.Color(200, 240, 239));
        txtClaveR1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClaveR1.setForeground(new java.awt.Color(47, 186, 181));
        txtClaveR1.setCaretColor(new java.awt.Color(47, 186, 181));
        txtClaveR1.setEnabled(false);
        txtClaveR1.setPreferredSize(new java.awt.Dimension(415, 30));
        txtClaveR1.setRoundBottomLeft(15);
        txtClaveR1.setRoundBottomRight(15);
        txtClaveR1.setRoundTopLeft(15);
        txtClaveR1.setRoundTopRight(15);

        txtClaveR2.setBackground(new java.awt.Color(200, 240, 239));
        txtClaveR2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClaveR2.setForeground(new java.awt.Color(47, 186, 181));
        txtClaveR2.setCaretColor(new java.awt.Color(47, 186, 181));
        txtClaveR2.setEnabled(false);
        txtClaveR2.setPreferredSize(new java.awt.Dimension(415, 30));
        txtClaveR2.setRoundBottomLeft(15);
        txtClaveR2.setRoundBottomRight(15);
        txtClaveR2.setRoundTopLeft(15);
        txtClaveR2.setRoundTopRight(15);

        javax.swing.GroupLayout panelRedondeado1Layout = new javax.swing.GroupLayout(panelRedondeado1);
        panelRedondeado1.setLayout(panelRedondeado1Layout);
        panelRedondeado1Layout.setHorizontalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtClaveAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtClaveR2, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtClaveR1, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtUsuarioR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtUsuarioAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVerificarAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        panelRedondeado1Layout.setVerticalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(txtUsuarioAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(txtClaveAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(btnVerificarAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addComponent(txtUsuarioR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(txtClaveR1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(txtClaveR2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Recuperación de contraseña.png"))); // NOI18N

        jTextField1.setText("jTextField1");

        javax.swing.GroupLayout ContenedorLayout = new javax.swing.GroupLayout(Contenedor);
        Contenedor.setLayout(ContenedorLayout);
        ContenedorLayout.setHorizontalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(312, 312, 312)
                        .addComponent(jLabel1))
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(ContenedorLayout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(PanelAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(ContenedorLayout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(33, 33, 33)
                        .addComponent(panelRedondeado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(106, Short.MAX_VALUE))
            .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenedorLayout.createSequentialGroup()
                    .addContainerGap(323, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(596, Short.MAX_VALUE)))
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(33, 33, 33)
                        .addComponent(panelRedondeado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(PanelAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenedorLayout.createSequentialGroup()
                    .addContainerGap(252, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(253, Short.MAX_VALUE)))
        );

        jPanel1.add(Contenedor, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnVerificarAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerificarAdminActionPerformed
        // TODO add your handling code here:
        ComprobarAdmin();
    }//GEN-LAST:event_btnVerificarAdminActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        ActualizarClaveUser();
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenedor;
    private OtrasClases.PanelRedondeado PanelAdmin;
    private OtrasClases.BotonPersonalizado btnAdmin;
    private OtrasClases.BotonPersonalizado btnGuardar;
    private OtrasClases.BotonPersonalizado btnVerificarAdmin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    public static javax.swing.JTextField jTextField1;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.BordeRedondeado txtClaveAdmin;
    private OtrasClases.BordeRedondeado txtClaveR1;
    private OtrasClases.BordeRedondeado txtClaveR2;
    private OtrasClases.JtextFieldPersonalizado txtUsuarioAdmin;
    private OtrasClases.JtextFieldPersonalizado txtUsuarioR;
    // End of variables declaration//GEN-END:variables
}
