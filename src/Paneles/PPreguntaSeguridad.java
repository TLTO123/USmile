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
public class PPreguntaSeguridad extends javax.swing.JPanel {
    
    CRecuperacionClave recuperacionController = new CRecuperacionClave();
    FrmMenuRecuperacion principal = new FrmMenuRecuperacion();
    CValidacionesComunes encrypt = new CValidacionesComunes();
    int cargo;
    String pregunta;
    String respuesta;
    
    /**
     * Creates new form PPreguntaSeguridad
     */
    public PPreguntaSeguridad() {
        initComponents();
        textPrompt();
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
    
    void textPrompt(){
        TextPrompt ph1 = new TextPrompt("Ingrese su usuario", txtUsuario);
        TextPrompt ph2 = new TextPrompt("Pregunta", txtRespuesta);
        TextPrompt ph3 = new TextPrompt("Respuesta", txtRespuesta);
        TextPrompt ph4 = new TextPrompt("Nueva contraseña", txtClave);
        TextPrompt ph5 = new TextPrompt("Confirmación de contraseña", txtClaveConfirmacion);
    }
    
    void limpiarCamposUsuario(){
        txtUsuario.setEnabled(false);
        txtUsuario.setText("");
        btnComprobar.setEnabled(false);
        txtRespuesta.setEnabled(true);
        btnEnviar.setEnabled(true);
    }
    
    void limpiarCamposRespuesta(){
        txtRespuesta.setText("");
        txtRespuesta.setEnabled(false);
        btnEnviar.setEnabled(false);
        txtClave.setEnabled(true);
        txtClaveConfirmacion.setEnabled(true);
        btnGuardar.setEnabled(true);
    }
    
    void limpiarCamposClave(){
        txtClave.setEnabled(false);
        txtClaveConfirmacion.setEnabled(false);
        btnGuardar.setEnabled(false);
        txtUsuario.setEnabled(true);
        btnComprobar.setEnabled(true);
    }
    
    void cargarPregunta(){
        try {
            ResultSet rs = recuperacionController.obtenerPreguntaResultSet();
            if (rs.next()) {
                pregunta = rs.getString("pregunta");
                respuesta = rs.getString("respuesta");
                txtPregunta.setText(pregunta);
                limpiarCamposUsuario();
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("El usuario ingresado no posee pregunta de seguridad. Verificar datos.");
                error.setVisible(true); 
            }
        } catch (SQLException e) {
        }
    }
    
    void ComprobarUsuario(){
        try {
            recuperacionController.setUsuario_r(txtUsuario.getText());
            ResultSet rs = recuperacionController.obtenerCargoUsuarioResultSet();
            if (rs.next()) {
                cargo = rs.getInt("id_cargo");
                if (cargo!=1) {
                    NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                    correcta.texto.setText("Usuario verificado correctamente");
                    correcta.setVisible(true); 
                    cargarPregunta();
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
        } catch (SQLException e) {
        }
    }
    
    void comprobarRespuesta(){
        if (txtRespuesta.getText().isEmpty()) {
            NotificacionError error = new NotificacionError(principal, true);
            error.texto.setText("No se permiten campos vacíos. Llenar campos.");
            error.setVisible(true);
        }else{
            if (respuesta.equals(txtRespuesta.getText())) {
                 NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                 correcta.texto.setText("Respuesta verificada correctamente");
                 correcta.setVisible(true); 
                 limpiarCamposRespuesta();
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("Respuesta inválida. Verificar datos.");
                error.setVisible(true);               
            }
        }
    }
    
     void ActualizarUsuario(){
        recuperacionController.setClave_r(encrypt.ecnode(String.valueOf(txtClaveConfirmacion.getPassword())));
        String c1 = String.valueOf(txtClave.getPassword());
        String c2 = String.valueOf(txtClaveConfirmacion.getPassword());
        if (c1.equals(c2)) {
            boolean respuesta = recuperacionController.actualizarUsuario();
            if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Contraseña actualizada exitosamente.");
                correcta.setVisible(true);
                limpiarCamposClave();
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("Las contraseña no se pudo actualizar. Verificar datos.");
                error.setVisible(true);
            }
        } else {
            NotificacionError error = new NotificacionError(principal, true);
            error.texto.setText("Las contraseñas son no coinciden. Verificar contraseña");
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
        Contenedor = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        PanelAdmin = new OtrasClases.PanelRedondeado();
        btnAdmin = new OtrasClases.BotonPersonalizado();
        jLabel3 = new javax.swing.JLabel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        txtUsuario = new OtrasClases.JtextFieldPersonalizado();
        btnComprobar = new OtrasClases.BotonPersonalizado();
        txtClave = new OtrasClases.BordeRedondeado();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        btnEnviar = new OtrasClases.BotonPersonalizado();
        txtRespuesta = new OtrasClases.JtextFieldPersonalizado();
        txtClaveConfirmacion = new OtrasClases.BordeRedondeado();
        txtPregunta = new OtrasClases.JtextFieldPersonalizado();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setPreferredSize(new java.awt.Dimension(966, 585));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setLayout(new java.awt.BorderLayout());

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Polygon 2 (3).png"))); // NOI18N

        PanelAdmin.setBackground(new java.awt.Color(136, 201, 199));
        PanelAdmin.setPreferredSize(new java.awt.Dimension(264, 418));
        PanelAdmin.setRoundBottomLeft(50);
        PanelAdmin.setRoundBottomRight(50);
        PanelAdmin.setRoundTopLeft(50);
        PanelAdmin.setRoundTopRight(50);
        PanelAdmin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnAdmin.setBorder(null);
        btnAdmin.setForeground(new java.awt.Color(0, 140, 136));
        btnAdmin.setText("Pregunta de seguridad");
        btnAdmin.setBorderColor(new java.awt.Color(204, 204, 204));
        btnAdmin.setColorClick(new java.awt.Color(255, 255, 255));
        btnAdmin.setColorOver(new java.awt.Color(255, 255, 255));
        btnAdmin.setFocusPainted(false);
        btnAdmin.setPreferredSize(new java.awt.Dimension(224, 49));
        btnAdmin.setRadius(15);
        PanelAdmin.add(btnAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 33, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 64.png"))); // NOI18N
        PanelAdmin.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 144, 224, -1));

        panelRedondeado1.setBackground(new java.awt.Color(136, 201, 199));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(536, 506));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtUsuario.setBackground(new java.awt.Color(200, 240, 239));
        txtUsuario.setForeground(new java.awt.Color(47, 186, 181));
        txtUsuario.setMinimumSize(new java.awt.Dimension(415, 30));
        txtUsuario.setPreferredSize(new java.awt.Dimension(415, 36));
        panelRedondeado1.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 40, -1, -1));

        btnComprobar.setBackground(new java.awt.Color(97, 174, 172));
        btnComprobar.setBorder(null);
        btnComprobar.setForeground(new java.awt.Color(255, 255, 255));
        btnComprobar.setText("Comprobar usuario");
        btnComprobar.setBorderColor(new java.awt.Color(97, 174, 172));
        btnComprobar.setColor(new java.awt.Color(97, 174, 172));
        btnComprobar.setColorClick(new java.awt.Color(52, 140, 137));
        btnComprobar.setColorOver(new java.awt.Color(52, 140, 137));
        btnComprobar.setFocusPainted(false);
        btnComprobar.setMaximumSize(new java.awt.Dimension(415, 30));
        btnComprobar.setMinimumSize(new java.awt.Dimension(415, 30));
        btnComprobar.setPreferredSize(new java.awt.Dimension(415, 30));
        btnComprobar.setRadius(15);
        btnComprobar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnComprobarActionPerformed(evt);
            }
        });
        panelRedondeado1.add(btnComprobar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, -1, -1));

        txtClave.setBackground(new java.awt.Color(200, 240, 239));
        txtClave.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClave.setForeground(new java.awt.Color(47, 186, 181));
        txtClave.setEnabled(false);
        txtClave.setPreferredSize(new java.awt.Dimension(415, 36));
        txtClave.setRoundBottomLeft(15);
        txtClave.setRoundBottomRight(15);
        txtClave.setRoundTopLeft(15);
        txtClave.setRoundTopRight(15);
        panelRedondeado1.add(txtClave, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 350, -1, -1));

        btnGuardar.setBackground(new java.awt.Color(97, 174, 172));
        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(97, 174, 172));
        btnGuardar.setColor(new java.awt.Color(97, 174, 172));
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
        panelRedondeado1.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 452, -1, -1));

        btnEnviar.setBackground(new java.awt.Color(97, 174, 172));
        btnEnviar.setBorder(null);
        btnEnviar.setForeground(new java.awt.Color(255, 255, 255));
        btnEnviar.setText("Comprobar respuesta");
        btnEnviar.setBorderColor(new java.awt.Color(97, 174, 172));
        btnEnviar.setColor(new java.awt.Color(97, 174, 172));
        btnEnviar.setColorClick(new java.awt.Color(52, 140, 137));
        btnEnviar.setColorOver(new java.awt.Color(52, 140, 137));
        btnEnviar.setEnabled(false);
        btnEnviar.setFocusPainted(false);
        btnEnviar.setPreferredSize(new java.awt.Dimension(415, 30));
        btnEnviar.setRadius(15);
        btnEnviar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnviarActionPerformed(evt);
            }
        });
        panelRedondeado1.add(btnEnviar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, -1, -1));

        txtRespuesta.setBackground(new java.awt.Color(200, 240, 239));
        txtRespuesta.setForeground(new java.awt.Color(47, 186, 181));
        txtRespuesta.setEnabled(false);
        txtRespuesta.setPreferredSize(new java.awt.Dimension(415, 36));
        panelRedondeado1.add(txtRespuesta, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 220, -1, 40));

        txtClaveConfirmacion.setBackground(new java.awt.Color(200, 240, 239));
        txtClaveConfirmacion.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClaveConfirmacion.setForeground(new java.awt.Color(47, 186, 181));
        txtClaveConfirmacion.setEnabled(false);
        txtClaveConfirmacion.setPreferredSize(new java.awt.Dimension(415, 36));
        txtClaveConfirmacion.setRoundBottomLeft(15);
        txtClaveConfirmacion.setRoundBottomRight(15);
        txtClaveConfirmacion.setRoundTopLeft(15);
        txtClaveConfirmacion.setRoundTopRight(15);
        panelRedondeado1.add(txtClaveConfirmacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 404, -1, -1));

        txtPregunta.setBackground(new java.awt.Color(200, 240, 239));
        txtPregunta.setForeground(new java.awt.Color(47, 186, 181));
        txtPregunta.setEnabled(false);
        txtPregunta.setPreferredSize(new java.awt.Dimension(415, 36));
        panelRedondeado1.add(txtPregunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 160, -1, 40));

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
                        .addGap(47, 47, 47)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(ContenedorLayout.createSequentialGroup()
                                .addComponent(PanelAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(2, 2, 2)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(panelRedondeado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jLabel1)
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(panelRedondeado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenedorLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(221, 221, 221))
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(PanelAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(Contenedor, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnComprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprobarActionPerformed
        // TODO add your handling code here:
        ComprobarUsuario();
    }//GEN-LAST:event_btnComprobarActionPerformed

    private void btnEnviarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnviarActionPerformed
        // TODO add your handling code here:
        comprobarRespuesta();
    }//GEN-LAST:event_btnEnviarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        ActualizarUsuario();
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenedor;
    private OtrasClases.PanelRedondeado PanelAdmin;
    private OtrasClases.BotonPersonalizado btnAdmin;
    private OtrasClases.BotonPersonalizado btnComprobar;
    private OtrasClases.BotonPersonalizado btnEnviar;
    private OtrasClases.BotonPersonalizado btnGuardar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    public static javax.swing.JTextField jTextField1;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.BordeRedondeado txtClave;
    private OtrasClases.BordeRedondeado txtClaveConfirmacion;
    private OtrasClases.JtextFieldPersonalizado txtPregunta;
    private OtrasClases.JtextFieldPersonalizado txtRespuesta;
    private OtrasClases.JtextFieldPersonalizado txtUsuario;
    // End of variables declaration//GEN-END:variables
}
