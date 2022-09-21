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
import java.util.Properties;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author alexm
 */
public class PCorreo extends javax.swing.JPanel {
    
    CRecuperacionClave recuperacionController = new CRecuperacionClave();
    FrmMenuRecuperacion principal = new FrmMenuRecuperacion();
    CValidacionesComunes encrypt = new CValidacionesComunes();
    String correo;
    String usuario;
    int codigo;
    int cargo;
    
    /**
     * Creates new form PCorreo
     */
    public PCorreo() {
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
        TextPrompt ph1 = new TextPrompt("Ingrese su usuario", txtUsuario);
        TextPrompt ph2 = new TextPrompt("Ingrese su correo electrónico", txtCorreo);
        TextPrompt ph3 = new TextPrompt("Ingrese código de verificación", txtCodigo);
        TextPrompt ph4 = new TextPrompt("Nueva contraseña", txtClave);
        TextPrompt ph5 = new TextPrompt("Confirmación de contraseña", txtClaveConfirmacion);
    }
    
    void limpiarCamposUsuario(){
        txtUsuario.setText("");
        txtCorreo.setText("");
        txtUsuario.setEnabled(false);
        txtCorreo.setEnabled(false);
        btnEnviar.setEnabled(false);
        txtCodigo.setEnabled(true);
        btnComprobar.setEnabled(true);
    }
    
    void limpiarCamposClave(){
         txtClave.setEnabled(false);
         txtClaveConfirmacion.setEnabled(false);
         btnGuardar.setEnabled(false);
         txtUsuario.setEnabled(true);
         txtCorreo.setEnabled(true);
         btnEnviar.setEnabled(true);
    }
    
    void EnviarCorreo(){
        try {
            Properties props = new Properties();
            props.setProperty("mail.smtp.host", "smtp.gmail.com");
            props.setProperty("mail.smtp.starttls.enable", "true");
            props.setProperty("mail.smtp.port", "587");
            props.setProperty("mail.smtp.auth", "true");
            
            Session sesion = Session.getDefaultInstance(props);
            Random random = new Random();
            codigo = random.nextInt(9999-1000+1)+1000;
            String correoRemitente = "soporteusmile@gmail.com";
            String claveRemitente = "hueoodntmbfiwvwc";
            String correoReceptor = txtCorreo.getText();
            String asunto = "Recuperación de contraseña";
            String mensaje = "Su codigo de verificación es: "+codigo;
            
            MimeMessage message = new MimeMessage(sesion);
            message.setFrom(new InternetAddress(correoRemitente));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(correoReceptor));
            message.setSubject(asunto);
            message.setText(mensaje);
            
            Transport t = sesion.getTransport("smtp");
            t.connect(correoRemitente,claveRemitente);
            t.sendMessage(message, message.getRecipients(Message.RecipientType.TO));
            t.close();
            
            NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
            correcta.texto.setText("Correo enviado exitosamente");
            correcta.setVisible(true);        
            
        } catch (AddressException ex) {
            Logger.getLogger(PCorreo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (MessagingException ex) {
            Logger.getLogger(PCorreo.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    void ComprobarCorreoUsuario(){
        try {
            recuperacionController.setUsuario_c(txtUsuario.getText().trim());
            ResultSet rs = recuperacionController.obtenerUsuarioCorreoResultSet();
            if (rs.next()) {
                cargo = rs.getInt("id_cargo");
                usuario = rs.getString("usuario");
                correo = rs.getString("correo_emp");
                System.out.println(cargo + "\n"+ usuario + "\n" + correo + "\n" + txtCorreo.getText().trim());
                if (cargo != 1) {
                    if (correo.equals(txtCorreo.getText().trim())) {
                        EnviarCorreo();
                        limpiarCamposUsuario();
                    } else {
                        //System.out.println(recuperacionController.getUsuario_c());
                        //System.out.println(recuperacionController.getcorreo());
                        NotificacionError error = new NotificacionError(principal, true);
                        error.texto.setText("El correo ingresado no coincide con el usuario. Verificar datos.");
                        error.setVisible(true);
                    }
                } else {
                    NotificacionError error = new NotificacionError(principal, true);
                    error.texto.setText("El usuario ingresado no es un administrador. Verificar datos.");
                    error.setVisible(true);
                }
            } else {
                NotificacionError error = new NotificacionError(principal, true);
                error.texto.setText("El usuario ingresado no ha podido ser encontrado. Verificar datos.");
                error.setVisible(true);
            }
        } catch (SQLException e) {
        }
    }
    
    void comprobarCodigo(){
        int jcodigo = Integer.parseInt(txtCodigo.getText());
        if (codigo==jcodigo) {
            txtCodigo.setEnabled(false);
            btnComprobar.setEnabled(false);
            txtClave.setEnabled(true);
            txtClaveConfirmacion.setEnabled(true);
            btnGuardar.setEnabled(true);
            NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
            correcta.texto.setText("Código verificado exitosamente.");
            correcta.setVisible(true);      
        }else{
            NotificacionError error = new NotificacionError(principal, true);
            error.texto.setText("El código ingresado es incorrecto. Verificar código.");
            error.setVisible(true);
        }
    }
    
    void ActualizarUsuario(){
        recuperacionController.setUsuario_r(usuario);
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
        btnEnviar = new OtrasClases.BotonPersonalizado();
        botonPersonalizado1 = new OtrasClases.BotonPersonalizado();
        jLabel5 = new javax.swing.JLabel();
        botonPersonalizado2 = new OtrasClases.BotonPersonalizado();
        txtCodigo = new OtrasClases.JtextFieldPersonalizado();
        btnComprobar = new OtrasClases.BotonPersonalizado();
        botonPersonalizado3 = new OtrasClases.BotonPersonalizado();
        txtClaveConfirmacion = new OtrasClases.BordeRedondeado();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        txtClave = new OtrasClases.BordeRedondeado();
        txtCorreo = new OtrasClases.JtextFieldPersonalizado();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setEnabled(false);
        setLayout(new java.awt.BorderLayout());

        jPanel1.setLayout(new java.awt.BorderLayout());

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Polygon 2 (2).png"))); // NOI18N

        PanelAdmin.setBackground(new java.awt.Color(47, 186, 181));
        PanelAdmin.setPreferredSize(new java.awt.Dimension(264, 418));
        PanelAdmin.setRoundBottomLeft(50);
        PanelAdmin.setRoundBottomRight(50);
        PanelAdmin.setRoundTopLeft(50);
        PanelAdmin.setRoundTopRight(50);
        PanelAdmin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnAdmin.setBorder(null);
        btnAdmin.setForeground(new java.awt.Color(0, 140, 136));
        btnAdmin.setText("Correo electrónico");
        btnAdmin.setBorderColor(new java.awt.Color(204, 204, 204));
        btnAdmin.setColorClick(new java.awt.Color(255, 255, 255));
        btnAdmin.setColorOver(new java.awt.Color(255, 255, 255));
        btnAdmin.setFocusPainted(false);
        btnAdmin.setPreferredSize(new java.awt.Dimension(224, 49));
        btnAdmin.setRadius(15);
        PanelAdmin.add(btnAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 33, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 64.png"))); // NOI18N
        PanelAdmin.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 144, 224, -1));

        panelRedondeado1.setBackground(new java.awt.Color(47, 186, 181));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(536, 506));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);

        txtUsuario.setBackground(new java.awt.Color(200, 240, 239));
        txtUsuario.setForeground(new java.awt.Color(47, 186, 181));
        txtUsuario.setPreferredSize(new java.awt.Dimension(415, 36));

        btnEnviar.setBackground(new java.awt.Color(10, 164, 159));
        btnEnviar.setBorder(null);
        btnEnviar.setForeground(new java.awt.Color(255, 255, 255));
        btnEnviar.setText("Enviar código");
        btnEnviar.setBorderColor(new java.awt.Color(10, 164, 159));
        btnEnviar.setColor(new java.awt.Color(10, 164, 159));
        btnEnviar.setColorClick(new java.awt.Color(52, 140, 137));
        btnEnviar.setColorOver(new java.awt.Color(52, 140, 137));
        btnEnviar.setFocusPainted(false);
        btnEnviar.setPreferredSize(new java.awt.Dimension(415, 30));
        btnEnviar.setRadius(15);
        btnEnviar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnviarActionPerformed(evt);
            }
        });

        botonPersonalizado1.setBackground(new java.awt.Color(10, 158, 153));
        botonPersonalizado1.setBorder(null);
        botonPersonalizado1.setForeground(new java.awt.Color(255, 255, 255));
        botonPersonalizado1.setText("1");
        botonPersonalizado1.setBorderColor(new java.awt.Color(10, 158, 153));
        botonPersonalizado1.setColor(new java.awt.Color(10, 158, 153));
        botonPersonalizado1.setColorClick(new java.awt.Color(10, 158, 153));
        botonPersonalizado1.setColorOver(new java.awt.Color(10, 158, 153));
        botonPersonalizado1.setFocusPainted(false);
        botonPersonalizado1.setRadius(360);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/__Verifique su correo electrónico__.png"))); // NOI18N

        botonPersonalizado2.setBackground(new java.awt.Color(10, 158, 153));
        botonPersonalizado2.setBorder(null);
        botonPersonalizado2.setForeground(new java.awt.Color(255, 255, 255));
        botonPersonalizado2.setText("2");
        botonPersonalizado2.setBorderColor(new java.awt.Color(10, 158, 153));
        botonPersonalizado2.setColor(new java.awt.Color(10, 158, 153));
        botonPersonalizado2.setColorClick(new java.awt.Color(10, 158, 153));
        botonPersonalizado2.setColorOver(new java.awt.Color(10, 158, 153));
        botonPersonalizado2.setFocusPainted(false);
        botonPersonalizado2.setRadius(360);

        txtCodigo.setBackground(new java.awt.Color(200, 240, 239));
        txtCodigo.setForeground(new java.awt.Color(47, 186, 181));
        txtCodigo.setEnabled(false);
        txtCodigo.setMinimumSize(new java.awt.Dimension(415, 30));
        txtCodigo.setPreferredSize(new java.awt.Dimension(415, 36));

        btnComprobar.setBackground(new java.awt.Color(10, 164, 159));
        btnComprobar.setBorder(null);
        btnComprobar.setForeground(new java.awt.Color(255, 255, 255));
        btnComprobar.setText("Comprobar");
        btnComprobar.setBorderColor(new java.awt.Color(10, 164, 159));
        btnComprobar.setColor(new java.awt.Color(10, 164, 159));
        btnComprobar.setColorClick(new java.awt.Color(52, 140, 137));
        btnComprobar.setColorOver(new java.awt.Color(52, 140, 137));
        btnComprobar.setEnabled(false);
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

        botonPersonalizado3.setBackground(new java.awt.Color(10, 158, 153));
        botonPersonalizado3.setBorder(null);
        botonPersonalizado3.setForeground(new java.awt.Color(255, 255, 255));
        botonPersonalizado3.setText("3");
        botonPersonalizado3.setBorderColor(new java.awt.Color(10, 158, 153));
        botonPersonalizado3.setColor(new java.awt.Color(10, 158, 153));
        botonPersonalizado3.setColorClick(new java.awt.Color(10, 158, 153));
        botonPersonalizado3.setColorOver(new java.awt.Color(10, 158, 153));
        botonPersonalizado3.setFocusPainted(false);
        botonPersonalizado3.setRadius(360);

        txtClaveConfirmacion.setBackground(new java.awt.Color(200, 240, 239));
        txtClaveConfirmacion.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClaveConfirmacion.setForeground(new java.awt.Color(47, 186, 181));
        txtClaveConfirmacion.setEnabled(false);
        txtClaveConfirmacion.setPreferredSize(new java.awt.Dimension(415, 36));
        txtClaveConfirmacion.setRoundBottomLeft(15);
        txtClaveConfirmacion.setRoundBottomRight(15);
        txtClaveConfirmacion.setRoundTopLeft(15);
        txtClaveConfirmacion.setRoundTopRight(15);

        btnGuardar.setBackground(new java.awt.Color(10, 164, 159));
        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(10, 164, 159));
        btnGuardar.setColor(new java.awt.Color(10, 164, 159));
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

        txtClave.setBackground(new java.awt.Color(200, 240, 239));
        txtClave.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClave.setForeground(new java.awt.Color(47, 186, 181));
        txtClave.setEnabled(false);
        txtClave.setPreferredSize(new java.awt.Dimension(415, 36));
        txtClave.setRoundBottomLeft(15);
        txtClave.setRoundBottomRight(15);
        txtClave.setRoundTopLeft(15);
        txtClave.setRoundTopRight(15);

        txtCorreo.setBackground(new java.awt.Color(200, 240, 239));
        txtCorreo.setForeground(new java.awt.Color(47, 186, 181));
        txtCorreo.setMinimumSize(new java.awt.Dimension(415, 30));
        txtCorreo.setPreferredSize(new java.awt.Dimension(415, 36));

        javax.swing.GroupLayout panelRedondeado1Layout = new javax.swing.GroupLayout(panelRedondeado1);
        panelRedondeado1.setLayout(panelRedondeado1Layout);
        panelRedondeado1Layout.setHorizontalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelRedondeado1Layout.createSequentialGroup()
                            .addComponent(botonPersonalizado3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtClaveConfirmacion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(panelRedondeado1Layout.createSequentialGroup()
                            .addComponent(botonPersonalizado2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(btnComprobar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtCodigo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addComponent(botonPersonalizado1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnEnviar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(17, 17, 17))
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(51, Short.MAX_VALUE))
        );
        panelRedondeado1Layout.setVerticalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(botonPersonalizado1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnEnviar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)))
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(botonPersonalizado2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnComprobar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(botonPersonalizado3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(138, 138, 138))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(txtClaveConfirmacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))))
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
                                .addGap(50, 50, 50)
                                .addComponent(PanelAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(ContenedorLayout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(33, 33, 33)
                        .addComponent(panelRedondeado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(129, Short.MAX_VALUE))
            .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenedorLayout.createSequentialGroup()
                    .addContainerGap(335, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(608, Short.MAX_VALUE)))
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jLabel1)
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(panelRedondeado1, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE)
                        .addGap(42, 42, 42))
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(PanelAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenedorLayout.createSequentialGroup()
                    .addContainerGap(279, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(280, Short.MAX_VALUE)))
        );

        jPanel1.add(Contenedor, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEnviarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnviarActionPerformed
        // TODO add your handling code here:
        ComprobarCorreoUsuario();
    }//GEN-LAST:event_btnEnviarActionPerformed

    private void btnComprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprobarActionPerformed
        // TODO add your handling code here:
        comprobarCodigo();
    }//GEN-LAST:event_btnComprobarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        ActualizarUsuario();
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Contenedor;
    private OtrasClases.PanelRedondeado PanelAdmin;
    private OtrasClases.BotonPersonalizado botonPersonalizado1;
    private OtrasClases.BotonPersonalizado botonPersonalizado2;
    private OtrasClases.BotonPersonalizado botonPersonalizado3;
    private OtrasClases.BotonPersonalizado btnAdmin;
    private OtrasClases.BotonPersonalizado btnComprobar;
    private OtrasClases.BotonPersonalizado btnEnviar;
    private OtrasClases.BotonPersonalizado btnGuardar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    public static javax.swing.JTextField jTextField1;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.BordeRedondeado txtClave;
    private OtrasClases.BordeRedondeado txtClaveConfirmacion;
    private OtrasClases.JtextFieldPersonalizado txtCodigo;
    private OtrasClases.JtextFieldPersonalizado txtCorreo;
    private OtrasClases.JtextFieldPersonalizado txtUsuario;
    // End of variables declaration//GEN-END:variables
}
