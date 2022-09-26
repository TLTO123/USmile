/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import Controlador.CConexion;
import Controlador.CConfiguracion;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import java.awt.Color;
import java.awt.Image;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import jnafilechooser.api.JnaFileChooser;

/**
 *
 * @author alexm
 */
public class FrmConfiguracionConexion extends javax.swing.JFrame {

    /**
     * Creates new form FrmConfiguracionConexion
     */
    public String ruta;
    Clip clip;

    public FrmConfiguracionConexion() {
        initComponents();
        setLocationRelativeTo(null);
        Shape forma = new RoundRectangle2D.Double(0, 0, this.getBounds().width, this.getBounds().height, 27, 27);
        txtPassword.setEchoChar('•');
        this.setShape(forma);
        sonido("PrimerUso2");
    }
    
    String valor = "";
    
    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("imagenes/logo U-Smile (2).png"));
        return retValue;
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
    
    public static void LeerArchivo(){
        try
        {
            Scanner input = new Scanner(new File(CConfiguracion.Dir(), "ruta.txt"));
                String line = input.nextLine();
                String ruta;
                ruta=line;
                System.out.println(ruta);
                Scanner input2 = new Scanner(new File(ruta, "config.txt"));
                 int i = 0;
                 while (input2.hasNextLine()) {
                     String line2 = input2.nextLine();
                switch (i) {
                    case 0:
                        CConfiguracion.setIP(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 1:
                        CConfiguracion.setPort(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 2:
                        CConfiguracion.setDatabase(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 3:
                        CConfiguracion.setUser(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    case 4:
                        CConfiguracion.setPassword(line2);
                        System.out.println(line2);
                        i++;
                        break;
                    default:
                        System.out.println("error");
                        break;}}
                  if (i == 5 && CConexion.getConnectionController() != null) {
                   ClaseMain.existenciaDatos();
            }
        } catch (Exception ex)
        {
             ex.printStackTrace();
        }
    }
        
            
               
    
    void asignarRuta() {
        try {
            valor = CConfiguracion.Dir();
            PrintWriter writer = new PrintWriter(valor + "\\ruta.txt");
            writer.println(txtRuta.getText());
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    void crearRuta(){
        File archivo = archivo = new File(CConfiguracion.Dir() + "\\ruta.txt");
        if (archivo.exists()) {
            archivo.delete();
            asignarRuta();
        } else {
            asignarRuta();
        }
    }
    
     void AsignarDatos() {
        try {
            PrintWriter writer = new PrintWriter(ruta + "\\config.txt");
            writer.println(txtIP.getText());
            writer.println(txtPuerto.getText());
            writer.println(txtDatabase.getText());
            writer.println(txtUsuario.getText());
            writer.println(String.valueOf(txtPassword.getPassword()));
            OcultarArchivo();
            writer.close();
            crearRuta();
            System.out.println(String.valueOf(txtPassword.getPassword()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     
      void CrearArchivo() {
        File archivo = archivo = new File(ruta + "\\config.txt");
        if (archivo.exists()) {
            archivo.delete();
            AsignarDatos();
        } else {
            AsignarDatos();
        }
    }

    void OcultarArchivo() {
        try {
            Path path = Paths.get(ruta, "config.txt");
            Boolean hidden = (Boolean) Files.getAttribute(path, "dos:hidden", LinkOption.NOFOLLOW_LINKS);
            if (hidden != null && !hidden) {
                Files.setAttribute(path, "dos:hidden", Boolean.TRUE, LinkOption.NOFOLLOW_LINKS);
                System.out.println("File is now hidden!");
            }
        } catch (IOException ex) {
            System.err.println("Things went wrong" + ex.getMessage());
            ex.printStackTrace();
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
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        txtIP = new OtrasClases.JtextFieldPersonalizado();
        txtPuerto = new OtrasClases.JtextFieldPersonalizado();
        txtDatabase = new OtrasClases.JtextFieldPersonalizado();
        txtUsuario = new OtrasClases.JtextFieldPersonalizado();
        btnGuardarConexion = new OtrasClases.BotonPersonalizado();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtRuta = new OtrasClases.JtextFieldPersonalizado();
        jLabel9 = new javax.swing.JLabel();
        btnBuscar = new OtrasClases.BotonPersonalizado();
        txtPassword = new OtrasClases.BordeRedondeado();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(getIconImage());
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(719, 40));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/conexion.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 0, -1, 40));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Conectar con el servidor.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 0, -1, 40));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel3.setPreferredSize(new java.awt.Dimension(20, 20));
        jPanel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel3MouseExited(evt);
            }
        });

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 54.png"))); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 0, 40, 40));

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(719, 361));

        jSeparator1.setBackground(new java.awt.Color(203, 170, 215));
        jSeparator1.setForeground(new java.awt.Color(203, 170, 215));

        txtIP.setBackground(new java.awt.Color(227, 209, 232));
        txtIP.setForeground(new java.awt.Color(132, 116, 161));

        txtPuerto.setBackground(new java.awt.Color(227, 209, 232));
        txtPuerto.setForeground(new java.awt.Color(132, 116, 161));

        txtDatabase.setBackground(new java.awt.Color(227, 209, 232));
        txtDatabase.setForeground(new java.awt.Color(132, 116, 161));

        txtUsuario.setBackground(new java.awt.Color(227, 209, 232));
        txtUsuario.setForeground(new java.awt.Color(132, 116, 161));

        btnGuardarConexion.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardarConexion.setBorder(null);
        btnGuardarConexion.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarConexion.setText("Guardar conexión");
        btnGuardarConexion.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardarConexion.setColor(new java.awt.Color(204, 171, 216));
        btnGuardarConexion.setColorClick(new java.awt.Color(204, 171, 216));
        btnGuardarConexion.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardarConexion.setFocusPainted(false);
        btnGuardarConexion.setFont(new java.awt.Font("Dialog", 1, 13)); // NOI18N
        btnGuardarConexion.setPreferredSize(new java.awt.Dimension(87, 32));
        btnGuardarConexion.setRadius(15);
        btnGuardarConexion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarConexionActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(132, 116, 161));
        jLabel4.setText("IP:");

        jLabel5.setForeground(new java.awt.Color(132, 116, 161));
        jLabel5.setText("Database:");

        jLabel6.setForeground(new java.awt.Color(132, 116, 161));
        jLabel6.setText("Puerto:");

        jLabel7.setForeground(new java.awt.Color(132, 116, 161));
        jLabel7.setText("Usuario:");

        jLabel8.setForeground(new java.awt.Color(132, 116, 161));
        jLabel8.setText("Password:");

        txtRuta.setEditable(false);
        txtRuta.setBackground(new java.awt.Color(227, 209, 232));
        txtRuta.setForeground(new java.awt.Color(132, 116, 161));

        jLabel9.setForeground(new java.awt.Color(132, 116, 161));
        jLabel9.setText("Ruta:");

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

        txtPassword.setBackground(new java.awt.Color(227, 209, 232));
        txtPassword.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtPassword.setForeground(new java.awt.Color(132, 116, 161));
        txtPassword.setRoundBottomLeft(15);
        txtPassword.setRoundBottomRight(15);
        txtPassword.setRoundTopLeft(15);
        txtPassword.setRoundTopRight(15);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnGuardarConexion, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtDatabase, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtPuerto, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtIP, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtRuta, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                            .addComponent(txtPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(62, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPuerto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDatabase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnGuardarConexion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13))
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jPanel3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseEntered
        // TODO add your handling code here:
        jPanel3.setBackground(Color.LIGHT_GRAY);
    }//GEN-LAST:event_jPanel3MouseEntered

    private void jPanel3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseExited
        // TODO add your handling code here:
        jPanel3.setBackground(Color.WHITE);

    }//GEN-LAST:event_jPanel3MouseExited

    private void jPanel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseClicked
        // TODO add your handling code here: 
        clip.stop();
        this.setVisible(false);
    }//GEN-LAST:event_jPanel3MouseClicked

    private void btnBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBuscarMouseClicked
        // TODO add your handling code here:
        JnaFileChooser ch = new JnaFileChooser();
        ch.setMode(JnaFileChooser.Mode.Directories);
        boolean action = ch.showOpenDialog(this);
        if (action) {
            ruta = ch.getSelectedFile().toString();
            txtRuta.setText(ruta);
        }
    }//GEN-LAST:event_btnBuscarMouseClicked


    private void btnGuardarConexionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarConexionActionPerformed
        // TODO add your handling code here:
        if (txtRuta.getText().isEmpty()||txtDatabase.getText().isEmpty()||txtIP.getText().isEmpty()||txtPassword.getText().isEmpty()||txtPuerto.getText().isEmpty()||txtUsuario.getText().isEmpty())
        {
            NotificacionError error = new NotificacionError(this, true);
            NotificacionError.CodigoError.setText("UH-001");
            NotificacionError.texto.setText("No se permiten campos vacios");
            error.setVisible(true);
        }else{
            CrearArchivo();
            LeerArchivo();
            NotificacionCorrecta correcta = new NotificacionCorrecta(this, true);
            correcta.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnGuardarConexionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmConfiguracionConexion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmConfiguracionConexion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmConfiguracionConexion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmConfiguracionConexion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmConfiguracionConexion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnBuscar;
    private OtrasClases.BotonPersonalizado btnGuardarConexion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private OtrasClases.JtextFieldPersonalizado txtDatabase;
    private OtrasClases.JtextFieldPersonalizado txtIP;
    private OtrasClases.BordeRedondeado txtPassword;
    private OtrasClases.JtextFieldPersonalizado txtPuerto;
    private OtrasClases.JtextFieldPersonalizado txtRuta;
    private OtrasClases.JtextFieldPersonalizado txtUsuario;
    // End of variables declaration//GEN-END:variables
}
