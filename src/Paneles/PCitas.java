/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Paneles;

import Controlador.CCitas;
import Controlador.CConexion;
import Controlador.CPaciente;
import Controlador.CUsuario;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.TextPrompt;
import Vista.FrmCitas;
import Vista.FrmPrimerUso;
import java.awt.event.ItemEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *is the main class of the "PCitas" panel in which the following methods are used
 * @author kb736
 */
public class PCitas extends javax.swing.JPanel {

    DefaultTableModel modelo;
    DefaultTableModel modelo2;
    private List myArrayList1;
    DefaultComboBoxModel<String> modelocombo1;
    private int estado = 1;
    
    /**
     * is a method that loads the titles of the table, combobox data, text prompt from some textfields and disable the delete buttom.
     */
    public PCitas() {
        initComponents();
        String[] TituloPacientes = {"ID", "Nombres", "Apellidos", "telefono", "correo", "fecha de nacimiento", "direccion","DUI", "genero", "estado civil"};
        modelo = new DefaultTableModel(null, TituloPacientes);
        tbPaciente.setModel(modelo);
        
        String[] TituloUsuarios = {"ID", "Usuario", "Nombres empleado", "Apellidos empleado", "Correo"};
        modelo2 = new DefaultTableModel(null, TituloUsuarios);
        tbUsuarios.setModel(modelo2);
        Cargartabla();
        CargartablaU();
        CargarComboEstadoCitas();
        TextPrompt ph2 = new TextPrompt("Hora cita", TxtHora);
        BtnEliminar.setEnabled(false);
    }
    
    /**
     * is a void method that loads data for the table "tbcitas" wich show the entire information of each appointment.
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
    
    /**
     * is a void method that loads data for the table "tbusuarios" wich show the entire information of each user.
     */
    final void CargartablaU() {
        CUsuario objUsuario = new CUsuario();
        while (modelo2.getRowCount() > 0) {
            modelo2.removeRow(0);
        }
        try {
            ResultSet rs = objUsuario.CargartablaVista();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_usuario"), rs.getString("usuario"), rs.getString("nombres_empleado"), rs.getString("apellidos_empleado"), rs.getString("correo_emp")};
                modelo2.addRow(oValores);
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Error al cargar tabla");
        }
    
    }
    
    /**
     * Is a void method that loads appointment status into a combobox to select the required data 
     */
    final void CargarComboEstadoCitas() {
        CCitas objCita = new CCitas();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objCita.CargarEstadoCitasResultSet();
            if (rs.next()) {
                modelocombo1= new DefaultComboBoxModel<>();
                modelocombo1.addElement("Elija una opción");
                do {
                    myArrayList1.add(rs.getInt("id_estado_cita"));
                    modelocombo1.addElement(rs.getString("estado_cita"));
                    cmbEstadoCita.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    public static int id_pac;
    public static int id_usuario;
    private Calendar c;
    FrmPrimerUso pacientes = new FrmPrimerUso("Uhlelo");
    
    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table appointments.
     */
    void GuardarCita(){
        CCitas citas = new CCitas();
        if (TxtHora.getText().isEmpty() || cmbEstadoCita.getSelectedIndex() == 0 || id_pac == 0 || id_usuario == 0 ) {
            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
            error.setVisible(true);
        }else{
            Date date = FechaCita.getDatoFecha();
            c = new GregorianCalendar();
            c.setTime(date);
            String Fecha = String.valueOf(c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DAY_OF_MONTH));
            citas.setFecha(Fecha);
            citas.setHora(TxtHora.getText());
            citas.setId_usuario(id_usuario);
            citas.setId_pac(id_pac);
            citas.setId_estadoCita(estado);
            boolean respuesta = citas.registrarCitasControlller();
            if (respuesta == true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(pacientes, true);
                correcta.texto.setText("Cita registrada con éxito.");
                correcta.setVisible(true);
            }else{
                NotificacionError error = new NotificacionError(pacientes, true);
                error.texto.setText("Error al registrar la cita, favor consultar datos.");
                error.setVisible(true);
            }
        }
    }
    
    /**
     * is a void method that delete a record from table appointment by selecting the id
     */
    void EliminarCita(){
        CCitas citas = new CCitas();
        citas.setId_cita(Integer.parseInt(LblID.getText()));
        boolean respuesta = citas.EliminarCitasController();
        if (respuesta == true ) {
            NotificacionCorrecta correcta = new NotificacionCorrecta(pacientes, true);
            correcta.texto.setText("Cita eliminada con éxito.");
            correcta.setVisible(true);
            BtnEliminar.setEnabled(false);
            BtnGuardar.setEnabled(true);
        }else{
            NotificacionError error = new NotificacionError(pacientes, true);
            error.texto.setText("Error al eliminar la cita, favor consultar datos.");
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
        FechaCita = new rojeru_san.componentes.RSDateChooser();
        TxtHora = new OtrasClases.JtextFieldPersonalizado();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbUsuarios = new rojerusan.RSTableMetro();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbPaciente = new rojerusan.RSTableMetro();
        cmbEstadoCita = new OtrasClases.Combobox();
        BtnGuardar = new OtrasClases.BotonPersonalizado();
        LblID = new javax.swing.JLabel();
        BtnEliminar = new OtrasClases.BotonPersonalizado();
        BtnVerCitas = new OtrasClases.BotonPersonalizado();
        jLabel1 = new javax.swing.JLabel();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        FechaCita.setBackground(new java.awt.Color(200, 240, 239));
        FechaCita.setColorBackground(new java.awt.Color(136, 201, 199));
        FechaCita.setColorForeground(new java.awt.Color(47, 186, 181));
        FechaCita.setPlaceholder("Fecha Cita");

        TxtHora.setBackground(new java.awt.Color(200, 240, 239));
        TxtHora.setForeground(new java.awt.Color(47, 186, 181));

        tbUsuarios.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        tbUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "N° Expediente", "Motivo", "Cita", "Paciente", "Editar", "Eliminar"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbUsuarios.setColorBackgoundHead(new java.awt.Color(47, 186, 181));
        tbUsuarios.setColorBordeFilas(new java.awt.Color(136, 201, 199));
        tbUsuarios.setColorBordeHead(new java.awt.Color(136, 201, 199));
        tbUsuarios.setColorFilasBackgound1(new java.awt.Color(200, 240, 239));
        tbUsuarios.setColorFilasBackgound2(new java.awt.Color(200, 240, 239));
        tbUsuarios.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbUsuarios.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbUsuarios.setColorSelBackgound(new java.awt.Color(47, 186, 181));
        tbUsuarios.setColorSelForeground(new java.awt.Color(0, 0, 0));
        tbUsuarios.setFuenteHead(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbUsuarios.setGridColor(new java.awt.Color(136, 201, 199));
        tbUsuarios.setRowHeight(20);
        tbUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbUsuariosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbUsuarios);

        tbPaciente.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        tbPaciente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "N° Expediente", "Motivo", "Cita", "Paciente", "Editar", "Eliminar"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, true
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
        tbPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPacienteMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbPaciente);

        cmbEstadoCita.setBackground(new java.awt.Color(200, 240, 239));
        cmbEstadoCita.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        cmbEstadoCita.setForeground(new java.awt.Color(47, 185, 180));
        cmbEstadoCita.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Masculino", "Femenino" }));
        cmbEstadoCita.setSelectedIndex(-1);
        cmbEstadoCita.setKeySelectionManager(null);
        cmbEstadoCita.setLabeText("");
        cmbEstadoCita.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEstadoCitaItemStateChanged(evt);
            }
        });
        cmbEstadoCita.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cmbEstadoCitaMouseClicked(evt);
            }
        });

        BtnGuardar.setBackground(new java.awt.Color(136, 201, 199));
        BtnGuardar.setBorder(null);
        BtnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setText("Guardar ");
        BtnGuardar.setBorderColor(new java.awt.Color(136, 201, 199));
        BtnGuardar.setColor(new java.awt.Color(136, 201, 199));
        BtnGuardar.setColorClick(new java.awt.Color(136, 201, 199));
        BtnGuardar.setColorOver(new java.awt.Color(47, 186, 181));
        BtnGuardar.setFocusPainted(false);
        BtnGuardar.setPreferredSize(new java.awt.Dimension(87, 32));
        BtnGuardar.setRadius(15);
        BtnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGuardarActionPerformed(evt);
            }
        });

        LblID.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        LblID.setForeground(new java.awt.Color(47, 186, 181));
        LblID.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblID.setText("1");

        BtnEliminar.setBackground(new java.awt.Color(136, 201, 199));
        BtnEliminar.setBorder(null);
        BtnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setBorderColor(new java.awt.Color(136, 201, 199));
        BtnEliminar.setColor(new java.awt.Color(136, 201, 199));
        BtnEliminar.setColorClick(new java.awt.Color(136, 201, 199));
        BtnEliminar.setColorOver(new java.awt.Color(47, 186, 181));
        BtnEliminar.setFocusPainted(false);
        BtnEliminar.setPreferredSize(new java.awt.Dimension(87, 32));
        BtnEliminar.setRadius(15);
        BtnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEliminarActionPerformed(evt);
            }
        });

        BtnVerCitas.setBackground(new java.awt.Color(136, 201, 199));
        BtnVerCitas.setBorder(null);
        BtnVerCitas.setForeground(new java.awt.Color(255, 255, 255));
        BtnVerCitas.setText("Ver citas");
        BtnVerCitas.setBorderColor(new java.awt.Color(136, 201, 199));
        BtnVerCitas.setColor(new java.awt.Color(136, 201, 199));
        BtnVerCitas.setColorClick(new java.awt.Color(136, 201, 199));
        BtnVerCitas.setColorOver(new java.awt.Color(47, 186, 181));
        BtnVerCitas.setFocusPainted(false);
        BtnVerCitas.setPreferredSize(new java.awt.Dimension(87, 32));
        BtnVerCitas.setRadius(15);
        BtnVerCitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnVerCitasActionPerformed(evt);
            }
        });

        jLabel1.setForeground(new java.awt.Color(46, 184, 179));
        jLabel1.setText("Generar reporte");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(158, 158, 158)
                .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(156, 156, 156))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LblID, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TxtHora, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(FechaCita, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                        .addComponent(cmbEstadoCita, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55)
                        .addComponent(BtnVerCitas, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(33, 33, 33))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LblID, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel1)))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FechaCita, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmbEstadoCita, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(BtnVerCitas, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(TxtHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(49, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbEstadoCitaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cmbEstadoCitaMouseClicked
        // TODO add your handling code here:
        cmbEstadoCita.setLabeText("");

    }//GEN-LAST:event_cmbEstadoCitaMouseClicked

    /**
     * Is a buttom event where the selected item state changed when is chosen a specified selected index
     * @param evt 
     */
    private void cmbEstadoCitaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEstadoCitaItemStateChanged
        // TODO add your handling code here:
        
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEstadoCita.getSelectedIndex();
            if (pos == 0) {
                estado = 0;
            } else {
                int dim = myArrayList1.size();//Longitud de la lista (2)
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        estado = (int) myArrayList1.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEstadoCitaItemStateChanged

    /**
     * is a void event where the data in the selected row in the table patients is gotten to use it in the insertion
     * @param evt 
     */
    private void tbPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPacienteMouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 1) {
            JTable rsp = (JTable) evt.getSource();
            id_pac = (int)rsp.getModel().getValueAt(rsp.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tbPacienteMouseClicked

    /**
     * is a void event where the data in the selected row in the table users is gotten to use it in the insertion
     * @param evt 
     */
    private void tbUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbUsuariosMouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 1) {
            JTable rsp = (JTable) evt.getSource();
            id_usuario = (int)rsp.getModel().getValueAt(rsp.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tbUsuariosMouseClicked

    /**
     * is a void event where is called and used the method "GuardarCitas" when is clicked the buttom
     * @param evt 
     */
    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        // TODO add your handling code here:
        GuardarCita();
    }//GEN-LAST:event_BtnGuardarActionPerformed

    /**
     * is a void event where is called and used the method "EliminarCita" when is clicked the buttom
     * @param evt 
     */
    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
        // TODO add your handling code here:
        EliminarCita();
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnVerCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerCitasActionPerformed
        // TODO add your handling code here:
        FrmCitas citas = new FrmCitas();
        citas.setVisible(true);
    }//GEN-LAST:event_BtnVerCitasActionPerformed

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        // TODO add your handling code here:
        try {
            // TODO add your handling code here:
            JasperReport reporte = null;
            String path = "src/Reportes/RCitas.jasper";

            Map parametro = new HashMap();

            reporte = (JasperReport) JRLoader.loadObjectFromFile(path);

            JasperPrint jprint = JasperFillManager.fillReport(reporte, parametro, CConexion.getConnectionController());
            JasperViewer view = new JasperViewer(jprint, false);
            view.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

            view.setVisible(true);

        } catch (JRException ex) {
            Logger.getLogger(PEmpleados.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jLabel1MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static OtrasClases.BotonPersonalizado BtnEliminar;
    public static OtrasClases.BotonPersonalizado BtnGuardar;
    public static OtrasClases.BotonPersonalizado BtnVerCitas;
    public static rojeru_san.componentes.RSDateChooser FechaCita;
    public static javax.swing.JLabel LblID;
    public static OtrasClases.JtextFieldPersonalizado TxtHora;
    public static OtrasClases.Combobox cmbEstadoCita;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private rojerusan.RSTableMetro tbPaciente;
    private rojerusan.RSTableMetro tbUsuarios;
    // End of variables declaration//GEN-END:variables
}
