/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Paneles;

import Controlador.CEmpresa;
import Controlador.CUsuario;
import Controlador.CValidacionesComunes;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.TextPrompt2;
import Vista.FrmLogin;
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
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author alexm
 */
public class PPrimerUso2 extends javax.swing.JPanel  {
    private byte[] icono;
    private List myArrayList1;
    private List myArrayList2;
    private int Empresa;
    private int EstadoUsuario;
    DefaultComboBoxModel<String> modelocombo1;
    DefaultComboBoxModel<String> modelocombo2;
    private int intentos=0;
    private int empleado=1;
    private boolean disabled=true;
    Clip clip;
    
    /**
     * Creates new form PPrimerUso2
     */
    public PPrimerUso2() {
        initComponents();
        textPrompt();
        CargarComboTipoUsuario();
        CargarComboEmpresa();
        sonido("PrimerUso4");
    }
    
     void textPrompt(){
        TextPrompt2 ph2 = new TextPrompt2("Usuario", txtUsuario);
        TextPrompt2 ph3 = new TextPrompt2("Contraseña", txtClave);
    }
     
     void LimpiarCampos(){
         txtUsuario.setText("");
         txtClave.setText("");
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
     
     void bloquear(){
         txtUsuario.setEnabled(false);
         txtClave.setEnabled(false);
         cmbEmpresa.setEnabled(false);
         cmbEstadoUsuario.setEnabled(false);
         btnBuscar.setEnabled(false);
         btnGuardarUsuario.setEnabled(false);
     }
    
    final void CargarComboTipoUsuario() {
        //Crear objetos de cla clase ControllerAlumnos
        CUsuario objUsuario = new CUsuario();
        //Lista donde se guardarán los IDs
        myArrayList2 = new ArrayList();
        try {
            //Guardar en la variable rs los valores retornados por el modelo
            ResultSet rs = objUsuario.CargarEstadoUsuarioResultSet();
            //Verificamos si el resultset tiene datos
            if (rs.next()) {
                //Instanaciamos modelo combo para el combobox
                modelocombo1 = new DefaultComboBoxModel<>();
                //Se agrega opción por defecto
                modelocombo1.addElement("Elija una opción");
                do {
                    //Se guarda en la lista el id genero
                    myArrayList2.add(rs.getInt("id_estado_u"));
                    //Se agrega en el combobox el valor del campo genero
                    modelocombo1.addElement(rs.getString("estado_u"));
                    //Se asigna el modelo combo al combobox
                    cmbEstadoUsuario.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }//End catch
    }//End method
    
    final void CargarComboEmpresa() {
        //Crear objetos de cla clase ControllerAlumnos
        CUsuario objUsuario = new CUsuario();
        //Lista donde se guardarán los IDs
        myArrayList1 = new ArrayList();
        try {
            //Guardar en la variable rs los valores retornados por el modelo
            ResultSet rs = objUsuario.CargarEmpresaResultSet();
            //Verificamos si el resultset tiene datos
            if (rs.next()) {
                //Instanaciamos modelo combo para el combobox
                modelocombo2 = new DefaultComboBoxModel<>();
                //Se agrega opción por defecto
                modelocombo2.addElement("Elija una opción");
                do {
                    //Se guarda en la lista el id genero
                    myArrayList1.add(rs.getInt("id_empresa"));
                    //Se agrega en el combobox el valor del campo genero
                    modelocombo2.addElement(rs.getString("nombre_empresa"));
                    //Se asigna el modelo combo al combobox
                    cmbEmpresa.setModel(modelocombo2);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }//End catch
    }//End method
    
    
     void guardarUsuario(){
        FrmPrimerUso primeruso = new FrmPrimerUso();
         if (txtUsuario.getText().isEmpty()||txtClave.getText().isEmpty()) {
             
             NotificacionError error = new NotificacionError(primeruso, true);
             error.CodigoError.setText("UH-E0025: ");
             error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
             error.setVisible(true);
        }else{
             CValidacionesComunes validacion = new CValidacionesComunes();
             CUsuario usuariocontroller = new CUsuario();
             usuariocontroller.setUsuario(txtUsuario.getText());
             usuariocontroller.setClave(validacion.ecnode(String.valueOf(txtClave.getPassword())));
             usuariocontroller.setIntentos(intentos);
             usuariocontroller.setEstadoUsuario(EstadoUsuario);
             System.out.println(EstadoUsuario);
             usuariocontroller.setEmpresa(Empresa);
             usuariocontroller.setEmpleado(empleado);
             usuariocontroller.setImagenUsuario(icono);
             boolean respuesta = usuariocontroller.registrarUsuarioControlller();
             if (respuesta==true) {
                 disabled=false;
                 LimpiarCampos();
                 bloquear();
                 flecha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha gris.png")));
                 lblIniciarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Iniciar sesión.png")));
                 NotificacionCorrecta correcta = new NotificacionCorrecta(primeruso, true);
                 correcta.texto.setText("Usuario registrado exitosamente.");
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

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        lblIniciarSesion = new javax.swing.JLabel();
        flecha = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        txtUsuario = new OtrasClases.JtextFieldPersonalizado();
        jLabel1 = new javax.swing.JLabel();
        cmbEmpresa = new OtrasClases.ComboboxRosado();
        cmbEstadoUsuario = new OtrasClases.ComboboxRosado();
        imagenUsuario = new OtrasClases.ImagenUsuario();
        btnBuscar = new OtrasClases.BotonPersonalizado();
        btnGuardarUsuario = new OtrasClases.BotonPersonalizado();
        txtClave = new OtrasClases.BordeRedondeado();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(936, 10));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 936, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(936, 74));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new javax.swing.BoxLayout(jPanel7, javax.swing.BoxLayout.LINE_AXIS));

        lblIniciarSesion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblIniciarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Iniciar sesión gris.png"))); // NOI18N
        lblIniciarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblIniciarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblIniciarSesionMouseClicked(evt);
            }
        });
        jPanel7.add(lblIniciarSesion);

        flecha.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        flecha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/flecha gris.png"))); // NOI18N
        flecha.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        flecha.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                flechaMouseClicked(evt);
            }
        });
        jPanel7.add(flecha);

        jPanel2.add(jPanel7, java.awt.BorderLayout.LINE_END);

        add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(214, 449));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/2 png.png"))); // NOI18N
        jPanel6.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 60));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/circuloMorado.png"))); // NOI18N
        jPanel6.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1, 1, 80, 80));

        jPanel3.add(jPanel6);

        add(jPanel3, java.awt.BorderLayout.LINE_START);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(207, 537));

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
        jPanel5.setLayout(new java.awt.BorderLayout());

        panelRedondeado1.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);

        txtUsuario.setBackground(new java.awt.Color(227, 209, 232));
        txtUsuario.setForeground(new java.awt.Color(132, 116, 161));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Creación de usuario.png"))); // NOI18N

        cmbEmpresa.setBackground(new java.awt.Color(227, 209, 232));
        cmbEmpresa.setForeground(new java.awt.Color(132, 116, 161));
        cmbEmpresa.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Empresa" }));
        cmbEmpresa.setLabeText("");
        cmbEmpresa.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEmpresaItemStateChanged(evt);
            }
        });

        cmbEstadoUsuario.setBackground(new java.awt.Color(227, 209, 232));
        cmbEstadoUsuario.setForeground(new java.awt.Color(132, 116, 161));
        cmbEstadoUsuario.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Estado usuario" }));
        cmbEstadoUsuario.setLabeText("");
        cmbEstadoUsuario.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEstadoUsuarioItemStateChanged(evt);
            }
        });

        imagenUsuario.setGradientColor1(new java.awt.Color(132, 116, 161));
        imagenUsuario.setGradientColor2(new java.awt.Color(204, 171, 216));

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

        btnGuardarUsuario.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardarUsuario.setBorder(null);
        btnGuardarUsuario.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarUsuario.setText("Guardar");
        btnGuardarUsuario.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardarUsuario.setColor(new java.awt.Color(204, 171, 216));
        btnGuardarUsuario.setColorClick(new java.awt.Color(204, 171, 216));
        btnGuardarUsuario.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardarUsuario.setFocusPainted(false);
        btnGuardarUsuario.setPreferredSize(new java.awt.Dimension(87, 32));
        btnGuardarUsuario.setRadius(15);
        btnGuardarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarUsuarioActionPerformed(evt);
            }
        });

        txtClave.setBackground(new java.awt.Color(227, 209, 232));
        txtClave.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtClave.setForeground(new java.awt.Color(132, 116, 161));
        txtClave.setMinimumSize(new java.awt.Dimension(20, 34));
        txtClave.setPreferredSize(new java.awt.Dimension(20, 34));
        txtClave.setRoundBottomLeft(15);
        txtClave.setRoundBottomRight(15);
        txtClave.setRoundTopLeft(15);
        txtClave.setRoundTopRight(15);

        javax.swing.GroupLayout panelRedondeado1Layout = new javax.swing.GroupLayout(panelRedondeado1);
        panelRedondeado1.setLayout(panelRedondeado1Layout);
        panelRedondeado1Layout.setHorizontalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                        .addGap(193, 193, 193))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                        .addComponent(btnGuardarUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 159, Short.MAX_VALUE)
                        .addGap(166, 166, 166))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(imagenUsuario, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtClave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbEmpresa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbEstadoUsuario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 294, Short.MAX_VALUE)
                    .addComponent(txtUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(106, 106, 106))
        );
        panelRedondeado1Layout.setVerticalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(imagenUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(cmbEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cmbEstadoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnGuardarUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        jPanel5.add(panelRedondeado1, java.awt.BorderLayout.CENTER);

        add(jPanel5, java.awt.BorderLayout.CENTER);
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
            imagenUsuario.setImage(new javax.swing.ImageIcon(image));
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

    private void btnGuardarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarUsuarioActionPerformed
        // TODO add your handling code here:
        guardarUsuario();
    }//GEN-LAST:event_btnGuardarUsuarioActionPerformed

    private void cmbEmpresaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEmpresaItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEmpresa.getSelectedIndex();
            if (pos == 0) {
                Empresa = 0;
            } else {
                int dim = myArrayList1.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        Empresa = (int) myArrayList1.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEmpresaItemStateChanged

    private void cmbEstadoUsuarioItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEstadoUsuarioItemStateChanged
        // TODO add your handling code here:
          if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEstadoUsuario.getSelectedIndex();
            if (pos == 0) {
                EstadoUsuario = 0;
            } else {
                int dim = myArrayList2.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        EstadoUsuario = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEstadoUsuarioItemStateChanged

    private void lblIniciarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblIniciarSesionMouseClicked
        // TODO add your handling code here:
        if (disabled==false) {
            FrmPrimerUso primerUso = new FrmPrimerUso();
            FrmLogin login = new FrmLogin();
            login.setVisible(true); 
            primerUso.dispose();
        }
    }//GEN-LAST:event_lblIniciarSesionMouseClicked

    private void flechaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_flechaMouseClicked
        // TODO add your handling code here:
        if (disabled==false) {
            FrmPrimerUso primerUso = new FrmPrimerUso();
            FrmLogin login = new FrmLogin();
            login.setVisible(true); 
            primerUso.dispose();
        }
    }//GEN-LAST:event_flechaMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnBuscar;
    private OtrasClases.BotonPersonalizado btnGuardarUsuario;
    private OtrasClases.ComboboxRosado cmbEmpresa;
    private OtrasClases.ComboboxRosado cmbEstadoUsuario;
    private javax.swing.JLabel flecha;
    private OtrasClases.ImagenUsuario imagenUsuario;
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
    private javax.swing.JLabel lblIniciarSesion;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.BordeRedondeado txtClave;
    private OtrasClases.JtextFieldPersonalizado txtUsuario;
    // End of variables declaration//GEN-END:variables
}
