/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import Controlador.CConexion;
import Controlador.CExpediente;
import Controlador.CPaciente;
import Notificaciones.CUPreguntaUser;
import OtrasClases.TextPrompt;
import Paneles.PExpedientes;
import java.awt.Image;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.geom.RoundRectangle2D;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import Paneles.PPacientes;
import Paneles.PUsuarios;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 * is the main class of the "FrmPaciente" view in which the following methods are used
 * @author alexm
 */
public class FrmPaciente extends javax.swing.JFrame {

    PUsuarios usuario = new PUsuarios();
    DefaultTableModel modelo;
    String secretKey = "SomosProgramadores";
    public static boolean Formulario;

    /**
     * Creates new form FrmUsuario
     */
    public FrmPaciente() {
        initComponents();
        setBounds(0, 0, 782, 641);
        setLocationRelativeTo(null);
        Shape forma = new RoundRectangle2D.Double(0, 0, this.getBounds().width, this.getBounds().height, 27, 27);
        this.setShape(forma);
        TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscarPaciente);
        String[] TituloUsuarios = {"ID", "Nombre", "Apellido", "telefono", "correo", "fecha de nacimiento", "direccion","DUI", "genero", "estado civil"};
        modelo = new DefaultTableModel(null, TituloUsuarios);
        tbPaciente.setModel(modelo);
        Cargartabla();
    }

    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("imagenes/logo U-Smile (2).png"));
        return retValue;
    }

    /**
     * is a void method that loads data for the table "tbpacientes" wich show the entire information of each patients.
     */
    final void Cargartabla() {
        CPaciente objPaciente = new CPaciente();
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = objPaciente.Cargartabla();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_pac"), rs.getString("nombres_pac"), rs.getString("apellidos_pac"), rs.getString("telefono_pac"), rs.getString("correo_pac"), rs.getString("nacimiento_pac"), rs.getString("direccion_pac"), rs.getString("DUI_pac"), rs.getString("genero"), rs.getString("estado_civil")};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }
    
    public static byte[] icono;
    public ImageIcon imgi;
    
    /**
     * is a void method that loads the patient's image
     */
    public void cargarImagenUser(){
        CPaciente pac = new CPaciente();
        pac.setID_pac(Integer.parseInt(PPacientes.lblID.getText()));
        try{
            ResultSet rs=pac.ObtenerPacienteController();
            if (rs.next()) {
                byte[] bi = rs.getBytes("foto_pac");
                icono=rs.getBytes("foto_pac");
                BufferedImage image = null;
                InputStream in = new ByteArrayInputStream(bi);
                image = ImageIO.read(in);
                imgi = new ImageIcon(image);
                PPacientes.fotoPac.setImage(imgi);
            }else{

            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.toString());
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        }
    }
    
    int IDpaciente;
    int responsable;
    String parentesco;
    
    /**
     * is a method to load responsibles data
     */
    void ObtenerResponsable(){
        try{
            CExpediente expediente = new CExpediente();
            expediente.setIDpaciente(IDpaciente);
            ResultSet rs = expediente.CargarResponsablesResultSet();
            if (rs.next()) {
                responsable = rs.getInt("id_responsable");
            }
        }catch(SQLException e){
            
        }
    }
    
    /**
     * is a method to load relatives data
     */
    void ObtenerParentesco(){
        try{
            CExpediente expediente = new CExpediente();
            expediente.setIDresponsable(responsable);
            ResultSet rs = expediente.CargarParentescoResultSet();
            if (rs.next()) {
                parentesco = rs.getString("parentesco");
            }
        }catch(SQLException e){
            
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

        Contenedor = new javax.swing.JPanel();
        BtnRegresar = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscarPaciente = new OtrasClases.JtextFieldPersonalizado();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbPaciente = new rojerusan.RSTableMetro();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("U-Smile-Pacientes");
        setIconImage(getIconImage());
        setUndecorated(true);

        Contenedor.setBackground(new java.awt.Color(255, 255, 255));

        BtnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 104.png"))); // NOI18N
        BtnRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnRegresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnRegresarMouseClicked(evt);
            }
        });

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 53.png"))); // NOI18N

        txtBuscarPaciente.setBackground(new java.awt.Color(200, 240, 239));
        txtBuscarPaciente.setForeground(new java.awt.Color(47, 186, 181));
        txtBuscarPaciente.setCaretColor(new java.awt.Color(47, 186, 181));
        txtBuscarPaciente.setSelectionColor(new java.awt.Color(47, 186, 181));
        txtBuscarPaciente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarPacienteKeyReleased(evt);
            }
        });

        tbPaciente.setBackground(new java.awt.Color(255, 255, 255));
        tbPaciente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        tbPaciente.setForeground(new java.awt.Color(0, 0, 0));
        tbPaciente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Usuario", "Clave", "Estado Usuario", "Empresa", "Empleado", "Imagen", "Intentos", "Title 9", "Title 10", "Title 11"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbPaciente.setColorBackgoundHead(new java.awt.Color(47, 186, 181));
        tbPaciente.setColorBordeFilas(new java.awt.Color(136, 201, 199));
        tbPaciente.setColorBordeHead(new java.awt.Color(136, 201, 199));
        tbPaciente.setColorFilasBackgound1(new java.awt.Color(200, 240, 239));
        tbPaciente.setColorFilasBackgound2(new java.awt.Color(200, 240, 239));
        tbPaciente.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbPaciente.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbPaciente.setColorSelBackgound(new java.awt.Color(47, 186, 181));
        tbPaciente.setColorSelForeground(new java.awt.Color(0, 0, 0));
        tbPaciente.setFuenteHead(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbPaciente.setGridColor(new java.awt.Color(136, 201, 199));
        tbPaciente.setRowHeight(20);
        tbPaciente.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tbPaciente.getTableHeader().setReorderingAllowed(false);
        tbPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPacienteMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbPaciente);

        javax.swing.GroupLayout ContenedorLayout = new javax.swing.GroupLayout(Contenedor);
        Contenedor.setLayout(ContenedorLayout);
        ContenedorLayout.setHorizontalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addComponent(BtnRegresar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(739, 739, 739))
                    .addGroup(ContenedorLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 695, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, ContenedorLayout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtBuscarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(49, Short.MAX_VALUE))))
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtBuscarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(55, 55, 55)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 782, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(Contenedor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 641, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(Contenedor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnRegresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegresarMouseClicked
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_BtnRegresarMouseClicked

    

    private void tbPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPacienteMouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 1) {
             if (Formulario == true) {
                 JTable rcp = (JTable) evt.getSource();
            PPacientes.lblID.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString());
            PPacientes.txtNombres.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
            PPacientes.lblNombres.setText("Nombre: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
            PPacientes.txtApellidos.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
            PPacientes.lblApellidos.setText("Apellido: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
            PPacientes.txtApellidos.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString());
            PPacientes.lblTelefono.setText("Teléfono: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString());
            PPacientes.txtCorreo.setText((String) rcp.getModel().getValueAt(rcp.getSelectedRow(), 4));
            PPacientes.lblCorreo.setText("Correo: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 4).toString());
            PPacientes.txtDireccion.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 6).toString());
            PPacientes.lblDireccion.setText("Dirección: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 6).toString());
            PPacientes.txtDUI.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 7).toString());
            PPacientes.lblDUI.setText("DUI: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 7).toString());
            PPacientes.cmbGenero.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 8));
            PPacientes.lblGenero.setText("Género: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 8).toString());
            PPacientes.cmbEstadoCivil.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 9).toString());
            PPacientes.lblEstadoCivil.setText("Estado civil: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 9));
            DateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            PPacientes.lblTelefono.setText("nacimiento: " + rcp.getModel().getValueAt(rcp.getSelectedRow(), 5));
            try {
                PPacientes.dcNacimiento.setDatoFecha((Date) simpleDateFormat.parse(rcp.getModel().getValueAt(rcp.getSelectedRow(), 5).toString()));
            } catch (ParseException ex) {
                Logger.getLogger(FrmPaciente.class.getName()).log(Level.SEVERE, null, ex);
            }
            cargarImagenUser();
            PPacientes.btnIngresar.setEnabled(false);
            FrmPrincipal principal = new FrmPrincipal();
             CUPreguntaUser pregunta = new CUPreguntaUser(principal, true);
             pregunta.setVisible(true);
             if (pregunta.eliminar==true) {
                 PPacientes.bloquear();
                 PPacientes.btnActualizar.setEnabled(false);
                 PPacientes.btnEliminar.setEnabled(true);
                 this.dispose();
             }else if(pregunta.actualizar==true){
                PPacientes.activar();
                PPacientes.btnActualizar.setEnabled(true);
                 PPacientes.btnEliminar.setEnabled(false);
                 this.dispose();
             }
             }else{
                 JTable rcp = (JTable) evt.getSource();
            IDpaciente =(int) rcp.getModel().getValueAt(rcp.getSelectedRow(), 0);
            ObtenerResponsable();
            ObtenerParentesco();
            PExpedientes.txtNombres.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
            PExpedientes.cmbGenero.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 8).toString());
            PExpedientes.txtParentesco.setText(parentesco);
            PExpedientes.txtApellidos.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
            PExpedientes.txtDUI.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 7).toString());
            PExpedientes.txtNPaciente.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString());
            this.dispose();
            PExpedientes.btnGuardar.setEnabled(true);
            PExpedientes.cmbPatologia.setEnabled(true);
            PExpedientes.txtReceta.setEnabled(true);
             }
            
        }
    }//GEN-LAST:event_tbPacienteMouseClicked

    private void txtBuscarPacienteKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarPacienteKeyReleased
        // TODO add your handling code here:
        CPaciente objPaciente = new CPaciente();
        CConexion conn = new CConexion();
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = objPaciente.SearchCrnt(txtBuscarPaciente.getText()+"%");
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_pac"), rs.getString("nombres_pac"), rs.getString("apellidos_pac"), rs.getString("telefono_pac"), rs.getString("correo_pac"), rs.getString("nacimiento_pac"), rs.getString("direccion_pac"), rs.getString("DUI_pac"), rs.getString("genero"), rs.getString("estado_civil"),true,conn};
                
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }//GEN-LAST:event_txtBuscarPacienteKeyReleased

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
            java.util.logging.Logger.getLogger(FrmPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmPaciente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnRegresar;
    private javax.swing.JPanel Contenedor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private rojerusan.RSTableMetro tbPaciente;
    private OtrasClases.JtextFieldPersonalizado txtBuscarPaciente;
    // End of variables declaration//GEN-END:variables
}
