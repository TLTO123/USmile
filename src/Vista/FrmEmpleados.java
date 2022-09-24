/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import Controlador.CConexion;
import Controlador.CEmpleado;
import Notificaciones.CUPreguntaUser;
import OtrasClases.TextPrompt;
import Paneles.PDentista;
import Paneles.PEmpleados;
import java.awt.Image;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * is the main class of the "FrmEmpleados" view in which the following methods are used
 * @author alexm
 */
public class FrmEmpleados extends javax.swing.JFrame {
    
    public static byte[] icono;
     public static byte[] icono2;
    DefaultTableModel modelo;
    private ImageIcon imgi;
    private ImageIcon imgi2;
    public static boolean formulario;
    CEmpleado objEmpleado = new CEmpleado();
    CConexion conn = new CConexion();
    
    /**
     * Creates new form FrmEmpleados
     */
    public FrmEmpleados() {
        initComponents();
        setBounds(0,0,782,641);
        setLocationRelativeTo(null);
        Shape forma = new RoundRectangle2D.Double(0,0,this.getBounds().width,this.getBounds().height,27,27);
        this.setShape(forma);
        TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscarUsuario);
        opcionTabla();
    }
    
     @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("imagenes/logo U-Smile (2).png"));
        return retValue;
    }
    
    /**
     * is a method that loads some data depending the job title of the employee
     */
    void opcionTabla(){
         if (formulario==true) {
            String[] TituloUsuarios = {"ID", "Nombres", "Apellidos", "Teléfono", "DUI", "Correo", "Genero", "Cargo","Especialidad"};
        modelo = new DefaultTableModel(null, TituloUsuarios);
        tbEmpleados.setModel(modelo);
        Cargartabla();
        }else{
            String[] TituloUsuarios = {"ID", "Nombres", "Apellidos", "Teléfono", "DUI", "Correo", "Genero", "Cargo"};
        modelo = new DefaultTableModel(null, TituloUsuarios);
        tbEmpleados.setModel(modelo);
        CargartablaEmp();
        }
    }
    //sa
    /**
     * is a method that loads data from table employees
     */
    final void Cargartabla() {
        CEmpleado empleado = new CEmpleado();
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = empleado.cargarTablaController();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_empleado"), rs.getString("nombres_empleado"), rs.getString("apellidos_empleado"), rs.getString("telefono_emp"), rs.getString("DUI_emp"), rs.getString("correo_emp"), rs.getString("genero"), rs.getString("cargo"),rs.getString("especialidad")};
                modelo.addRow(oValores);
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }
    
    /**
     * is a method that loads data from table employees without speciality
     */
     final void CargartablaEmp() {
        CEmpleado empleado = new CEmpleado();
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = empleado.cargarTablaEmpController();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_empleado"), rs.getString("nombres_empleado"), rs.getString("apellidos_empleado"), rs.getString("telefono_emp"), rs.getString("DUI_emp"), rs.getString("correo_emp"), rs.getString("genero"), rs.getString("cargo")};
                modelo.addRow(oValores);
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }
    
     /**
      * is a method that loads employee's image
      */
    public void cargarImagenUser(){
        CEmpleado empleado = new CEmpleado();
        empleado.setId_emp(Integer.parseInt(PDentista.lblID.getText()));
        try{
            ResultSet rs=empleado.obtenerFotoResultSet();
            if (rs.next()) {
                byte[] bi = rs.getBytes("foto_emp");
                icono=rs.getBytes("foto_emp");
                BufferedImage image = null;
                InputStream in = new ByteArrayInputStream(bi);
                image = ImageIO.read(in);
                imgi = new ImageIcon(image);
                PDentista.fotoDentista.setImage(imgi);
            }else{
                
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.toString());
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        } 
    }
    
    /**
     * is a method that loads employee's image
     */
    public void cargarImagenUser2(){
        CEmpleado empleado = new CEmpleado();
        empleado.setId_emp(Integer.parseInt(PEmpleados.lblID.getText()));
        try{
            ResultSet rs=empleado.obtenerFotoResultSet();
            if (rs.next()) {
                byte[] bi = rs.getBytes("foto_emp");
                icono2=rs.getBytes("foto_emp");
                BufferedImage image = null;
                InputStream in = new ByteArrayInputStream(bi);
                image = ImageIO.read(in);
                imgi2 = new ImageIcon(image);
                PEmpleados.fotoEmpleado.setImage(imgi2);
            }else{
                
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.toString());
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        } 
    }
    
    void buscarDent() {
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = objEmpleado.SearchCrntDent(txtBuscarUsuario.getText() + "%");
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_empleado"), rs.getString("nombres_empleado"), rs.getString("apellidos_empleado"), rs.getString("telefono_emp"), rs.getString("DUI_emp"), rs.getString("correo_emp"), rs.getString("genero"), rs.getString("cargo"), rs.getString("especialidad"), true, conn};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    }

    void buscarEmp() {
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = objEmpleado.SearchCrntEmp(txtBuscarUsuario.getText() + "%");
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_empleado"), rs.getString("nombres_empleado"), rs.getString("apellidos_empleado"), rs.getString("telefono_emp"), rs.getString("DUI_emp"), rs.getString("correo_emp"), rs.getString("genero"), rs.getString("cargo"), true, conn};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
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
        txtBuscarUsuario = new OtrasClases.JtextFieldPersonalizado();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbEmpleados = new rojerusan.RSTableMetro();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Empleados - U-Smile");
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

        txtBuscarUsuario.setBackground(new java.awt.Color(200, 240, 239));
        txtBuscarUsuario.setForeground(new java.awt.Color(47, 186, 181));
        txtBuscarUsuario.setCaretColor(new java.awt.Color(47, 186, 181));
        txtBuscarUsuario.setSelectionColor(new java.awt.Color(47, 186, 181));
        txtBuscarUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarUsuarioKeyReleased(evt);
            }
        });

        tbEmpleados.setBackground(new java.awt.Color(255, 255, 255));
        tbEmpleados.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        tbEmpleados.setForeground(new java.awt.Color(0, 0, 0));
        tbEmpleados.setModel(new javax.swing.table.DefaultTableModel(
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
        tbEmpleados.setColorBackgoundHead(new java.awt.Color(47, 186, 181));
        tbEmpleados.setColorBordeFilas(new java.awt.Color(136, 201, 199));
        tbEmpleados.setColorBordeHead(new java.awt.Color(136, 201, 199));
        tbEmpleados.setColorFilasBackgound1(new java.awt.Color(200, 240, 239));
        tbEmpleados.setColorFilasBackgound2(new java.awt.Color(200, 240, 239));
        tbEmpleados.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbEmpleados.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbEmpleados.setColorSelBackgound(new java.awt.Color(47, 186, 181));
        tbEmpleados.setColorSelForeground(new java.awt.Color(0, 0, 0));
        tbEmpleados.setFuenteHead(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbEmpleados.setGridColor(new java.awt.Color(136, 201, 199));
        tbEmpleados.setRowHeight(20);
        tbEmpleados.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tbEmpleados.getTableHeader().setReorderingAllowed(false);
        tbEmpleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbEmpleadosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbEmpleados);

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
                        .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(ContenedorLayout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtBuscarUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(49, 49, 49))))
        );
        ContenedorLayout.setVerticalGroup(
            ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenedorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(ContenedorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtBuscarUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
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
        this.dispose();
    }//GEN-LAST:event_BtnRegresarMouseClicked

    private void tbEmpleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbEmpleadosMouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 1) {
            JTable rcp = (JTable) evt.getSource();
            if (formulario==true) {
            PDentista.lblID.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString());
            PDentista.txtNombres.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
            PDentista.lblNombres.setText("Nombres: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
            PDentista.txtApellidos.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
            PDentista.lblApellidos.setText("Apellidos: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
            PDentista.txtTelefono.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString());
            PDentista.lblTelefono.setText("Teléfono: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString());
            PDentista.txtDUI.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 4).toString());
            PDentista.txtCorreo.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 5).toString());
            PDentista.lblCorreo.setText("Correo: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 5).toString());
            PDentista.cmbGenero.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 6).toString());
            PDentista.lblGenero.setText("Género: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 6).toString());
            PDentista.cmbEspecialidad.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 8).toString());
            PDentista.lblCargo.setText("Cargo: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 7).toString());
            PDentista.lblNombreDentista.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
            cargarImagenUser();
            PDentista.btnIngresar.setEnabled(false);
             FrmPrincipal principal = new FrmPrincipal();
             CUPreguntaUser pregunta = new CUPreguntaUser(principal, true);
             pregunta.setVisible(true);
             if (pregunta.eliminar==true) {
                 PDentista.txtNombres.setEnabled(false);
                 PDentista.txtApellidos.setEnabled(false);
                 PDentista.txtCorreo.setEnabled(false);
                 PDentista.txtDUI.setEnabled(false);
                 PDentista.txtTelefono.setEnabled(false);
                 PDentista.cmbGenero.setEnabled(false);
                 PDentista.cmbEspecialidad.setEnabled(false);
                 PDentista.btnActualizar.setEnabled(false);
                 PDentista.btnEliminar.setEnabled(true);
                 PDentista.btnBuscarFoto.setEnabled(false);
                 this.dispose();
             }else if(pregunta.actualizar==true){
                 PDentista.txtNombres.setEnabled(true);
                 PDentista.txtApellidos.setEnabled(true);
                 PDentista.txtCorreo.setEnabled(true);
                 PDentista.txtDUI.setEnabled(true);
                 PDentista.txtTelefono.setEnabled(true);
                 PDentista.cmbGenero.setEnabled(true);
                 PDentista.cmbEspecialidad.setEnabled(true);
                 PDentista.btnActualizar.setEnabled(true);
                 PDentista.btnEliminar.setEnabled(false);
                 PDentista.btnBuscarFoto.setEnabled(true);
                 this.dispose();
             }
            }else{
                PEmpleados.lblID.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 0).toString());
                PEmpleados.txtNombres.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
                PEmpleados.lblNombres.setText("Nombres: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
                PEmpleados.txtApellidos.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
                PEmpleados.lblApellidos.setText("Apellidos: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 2).toString());
                PEmpleados.txtTelefono.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString());
                PEmpleados.lblTelefono.setText("Teléfono: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 3).toString());
                PEmpleados.txtDUI.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 4).toString());
                PEmpleados.txtCorreo.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 5).toString());
                PEmpleados.lblCorreo.setText("Correo: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 5).toString());
                PEmpleados.cmbGenero.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 6).toString());
                PEmpleados.lblGenero.setText("Género: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 6).toString());
                PEmpleados.cmbCargo.setSelectedItem(rcp.getModel().getValueAt(rcp.getSelectedRow(), 7).toString());
                PEmpleados.lblCargo.setText("Cargo: "+rcp.getModel().getValueAt(rcp.getSelectedRow(), 7).toString());
                PEmpleados.lblNombreEmp.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(), 1).toString());
                cargarImagenUser2();
                PEmpleados.btnIngresar.setEnabled(false);
             FrmPrincipal principal = new FrmPrincipal();
             CUPreguntaUser pregunta = new CUPreguntaUser(principal, true);
             pregunta.setVisible(true);
             if (pregunta.eliminar==true) {
                 PEmpleados.txtNombres.setEnabled(false);
                 PEmpleados.txtApellidos.setEnabled(false);
                 PEmpleados.txtCorreo.setEnabled(false);
                 PEmpleados.txtDUI.setEnabled(false);
                 PEmpleados.txtTelefono.setEnabled(false);
                 PEmpleados.cmbGenero.setEnabled(false);
                 PEmpleados.cmbCargo.setEnabled(false);
                 PEmpleados.btnActualizar.setEnabled(false);
                 PEmpleados.btnEliminar.setEnabled(true);
                 PEmpleados.btnBuscarFoto.setEnabled(false);
                 this.dispose();
             }else if(pregunta.actualizar==true){
                 PEmpleados.txtNombres.setEnabled(true);
                 PEmpleados.txtApellidos.setEnabled(true);
                 PEmpleados.txtCorreo.setEnabled(true);
                 PEmpleados.txtDUI.setEnabled(true);
                 PEmpleados.txtTelefono.setEnabled(true);
                 PEmpleados.cmbGenero.setEnabled(true);
                 PEmpleados.cmbCargo.setEnabled(true);
                 PEmpleados.btnActualizar.setEnabled(true);
                 PEmpleados.btnEliminar.setEnabled(false);
                 PEmpleados.btnBuscarFoto.setEnabled(true);
                 this.dispose();
             }
            }
        }
    }//GEN-LAST:event_tbEmpleadosMouseClicked

    private void txtBuscarUsuarioKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarUsuarioKeyReleased
        // TODO add your handling code here:
        if (formulario == true) {
            buscarDent();
        } else{
            buscarEmp();
        }
    }//GEN-LAST:event_txtBuscarUsuarioKeyReleased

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
            java.util.logging.Logger.getLogger(FrmEmpleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmEmpleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmEmpleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmEmpleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmEmpleados().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnRegresar;
    private javax.swing.JPanel Contenedor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private rojerusan.RSTableMetro tbEmpleados;
    private OtrasClases.JtextFieldPersonalizado txtBuscarUsuario;
    // End of variables declaration//GEN-END:variables
}
