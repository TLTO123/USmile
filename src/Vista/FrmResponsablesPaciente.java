/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import Controlador.CPaciente;
import Controlador.CResponsables;
import FiveCodMover.FiveCodMoverJFrame;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.TextPrompt;
import Paneles.PPacientes;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

/**
 *is the main class of the "FrmResponsablePaciente" view in which the following methods are used
 * @author alexm
 */
public class FrmResponsablesPaciente extends javax.swing.JFrame {

    /**
     * Creates new form FrmResponsablesPaciente
     */
    public FrmResponsablesPaciente() {
        initComponents();
        setLocationRelativeTo(null);
        Shape forma = new RoundRectangle2D.Double(0,0,this.getBounds().width,this.getBounds().height,27,27);
        this.setShape(forma);
        TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscarEmpleado);
        txtNPaciente.setText(String.valueOf(PPacientes.ultimoID));
        CargarComboGenero();
        btnEliminar.setEnabled(false);
        if(PPacientes.registrarOeliminar==true){
            btnIngresar.setEnabled(false);
            txtNombreRes.setEnabled(false);
            txtApellidoRes.setEnabled(false);
            txtDuiRes.setEnabled(false);
            txtParentesco.setEnabled(false);
            cmbGenero.setEnabled(false);
        }else{
            btnIngresar.setEnabled(true);
            txtNombreRes.setEnabled(true);
            txtApellidoRes.setEnabled(true);
            txtDuiRes.setEnabled(true);
            txtParentesco.setEnabled(true);
            cmbGenero.setEnabled(true);
            btnResponsables.setEnabled(false);
        }
    }
    
    private int id_res;
    private int genero = 1;
    private List myArrayList1;
    DefaultComboBoxModel<String> modelocombo1;

    /**
     * Is a void method that loads gender into a combobox to select the required data 
     */
    final void CargarComboGenero() {
        CResponsables objres = new CResponsables();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objres.CargarGenerosResultSet();
            if (rs.next()) {
                modelocombo1 = new DefaultComboBoxModel<>();
                modelocombo1.addElement("Elija una opción");
                do {
                    myArrayList1.add(rs.getInt("id_genero"));
                    modelocombo1.addElement(rs.getString("genero"));
                    cmbGenero.setModel(modelocombo1);
                } while (rs.next());
            } else {
            }
        } catch (SQLException e) {
        }
    }
    
    /**
     * Is a void method that loads the last id inserted in table patients
     */
    void obtenerUltimoID(){
        try{
           CResponsables responsables = new CResponsables();
           ResultSet rs = responsables.obtenerUltimoIDResultSet();
            if (rs.next()) {
                id_res = rs.getInt("id_responsable");
            }
        }catch(SQLException e){
        
       }
    }
   
    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table patients responsible.
     */
    void GuardarResponsables(){
    FrmPrincipal pacientes = new FrmPrincipal();
        if (txtNombreRes.getText().isEmpty() || txtApellidoRes.getText().isEmpty() || txtDuiRes.getText().isEmpty() || txtParentesco.getText().isEmpty() || cmbGenero.getSelectedIndex() == 0) {
            NotificacionError error = new NotificacionError(pacientes, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se permiten campos vacíos, favor llenar todos los campos. ");
            error.setVisible(true);
        }else{
        CResponsables responsablesController = new CResponsables();
        responsablesController.setNombre_res(txtNombreRes.getText());
        responsablesController.setApellido_res(txtApellidoRes.getText());
        responsablesController.setDui_res(txtDuiRes.getText());
        responsablesController.setParentesco(txtParentesco.getText());
        responsablesController.setGenero_res(genero);
        boolean respuesta1 = responsablesController.RegistrarResponsablesController();
        responsablesController.setId_pac(Integer.parseInt(txtNPaciente.getText()));
        obtenerUltimoID();
        responsablesController.setId_res(id_res);
        boolean respuesta2 = responsablesController.RegistrarDetalleResponsableController();
            if(respuesta1 == true && respuesta2==true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(pacientes, true);
                correcta.texto.setText("Responsable registrado con éxito.");
                correcta.setVisible(true);
            } else {
                 NotificacionError error = new NotificacionError(pacientes, true);
                 error.texto.setText("Error al registrar el responsable, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
    
    /**
     * is a void method that delete a record row from table patients responsible by selecting the id
     */
    void EliminarResponsable(){
        FrmPrincipal principal = new FrmPrincipal();
        CResponsables obj = new CResponsables();
        CPaciente objpac = new CPaciente();
        obj.setId_res(Integer.parseInt(lblID.getText()));
        boolean respuesta1 = obj.EliminarDetalleResponsable();
        if (respuesta1==true) {
            boolean respuesta2=obj.EliminarResponsable();
            objpac.setID_pac(Integer.parseInt(txtNPaciente.getText()));
            boolean respuesta3 = objpac.EliminarPacienteController();
            if (respuesta2==true && respuesta3==true) {
                NotificacionCorrecta correcta = new NotificacionCorrecta(principal, true);
                correcta.texto.setText("Responsable eliminado con éxito.");
                correcta.setVisible(true); 
                btnEliminar.setEnabled(false);
            }else{
                NotificacionError error = new NotificacionError(principal, true);
                 error.texto.setText("Error al eliminar el responsable, favor consultar datos.");
                 error.setVisible(true);
            }
        }
    }
    
    /**
     * is a void method that resets text fields and combobox to a null value.
     */
    void LimpiarCampos(){
    txtNombreRes.setText("");
    txtApellidoRes.setText("");
    txtDuiRes.setText("");
    txtParentesco.setText("");
    cmbGenero.setSelectedIndex(0);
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
        jLabel1 = new javax.swing.JLabel();
        txtBuscarEmpleado = new OtrasClases.JtextFieldPersonalizado();
        btnIngresar = new OtrasClases.BotonPersonalizado();
        btnResponsables = new OtrasClases.BotonPersonalizado();
        btnEliminar = new OtrasClases.BotonPersonalizado();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        lblID = new javax.swing.JLabel();
        txtNombreRes = new OtrasClases.JtextFieldPersonalizado();
        txtParentesco = new OtrasClases.JtextFieldPersonalizado();
        txtApellidoRes = new OtrasClases.JtextFieldPersonalizado();
        txtDuiRes = new OtrasClases.JtextFieldPersonalizado();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        cmbGenero = new OtrasClases.ComboboxRosado();
        txtNPaciente = new OtrasClases.JtextFieldPersonalizado();
        jPanel2 = new javax.swing.JPanel();
        BtnRegresar = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(251, 249, 249));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 53.png"))); // NOI18N

        txtBuscarEmpleado.setBackground(new java.awt.Color(243, 235, 243));
        txtBuscarEmpleado.setForeground(new java.awt.Color(47, 186, 181));
        txtBuscarEmpleado.setCaretColor(new java.awt.Color(47, 186, 181));
        txtBuscarEmpleado.setSelectionColor(new java.awt.Color(47, 186, 181));

        btnIngresar.setBackground(new java.awt.Color(204, 171, 216));
        btnIngresar.setBorder(null);
        btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        btnIngresar.setText("Guardar");
        btnIngresar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnIngresar.setColor(new java.awt.Color(204, 171, 216));
        btnIngresar.setColorClick(new java.awt.Color(204, 171, 216));
        btnIngresar.setColorOver(new java.awt.Color(132, 116, 161));
        btnIngresar.setPreferredSize(new java.awt.Dimension(87, 32));
        btnIngresar.setRadius(15);
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });

        btnResponsables.setBorder(null);
        btnResponsables.setForeground(new java.awt.Color(255, 255, 255));
        btnResponsables.setText("Ver responsables");
        btnResponsables.setBorderColor(new java.awt.Color(204, 171, 216));
        btnResponsables.setColor(new java.awt.Color(204, 171, 216));
        btnResponsables.setColorClick(new java.awt.Color(204, 171, 216));
        btnResponsables.setColorOver(new java.awt.Color(132, 116, 161));
        btnResponsables.setPreferredSize(new java.awt.Dimension(87, 32));
        btnResponsables.setRadius(15);
        btnResponsables.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResponsablesActionPerformed(evt);
            }
        });

        btnEliminar.setBorder(null);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColorClick(new java.awt.Color(204, 171, 216));
        btnEliminar.setColorOver(new java.awt.Color(132, 116, 161));
        btnEliminar.setPreferredSize(new java.awt.Dimension(87, 32));
        btnEliminar.setRadius(15);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        panelRedondeado1.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);

        panelRedondeado3.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado3.setRoundTopLeft(50);

        lblID.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblID.setForeground(new java.awt.Color(217, 192, 225));
        lblID.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblID.setText("1");

        javax.swing.GroupLayout panelRedondeado3Layout = new javax.swing.GroupLayout(panelRedondeado3);
        panelRedondeado3.setLayout(panelRedondeado3Layout);
        panelRedondeado3Layout.setHorizontalGroup(
            panelRedondeado3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblID, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelRedondeado3Layout.setVerticalGroup(
            panelRedondeado3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado3Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(lblID, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        txtNombreRes.setBackground(new java.awt.Color(227, 209, 232));
        txtNombreRes.setForeground(new java.awt.Color(132, 116, 161));
        txtNombreRes.setDisabledTextColor(new java.awt.Color(132, 116, 161));
        txtNombreRes.setSelectionColor(new java.awt.Color(132, 116, 161));

        txtParentesco.setBackground(new java.awt.Color(227, 209, 232));
        txtParentesco.setForeground(new java.awt.Color(132, 116, 161));
        txtParentesco.setDisabledTextColor(new java.awt.Color(132, 116, 161));
        txtParentesco.setSelectionColor(new java.awt.Color(132, 116, 161));

        txtApellidoRes.setBackground(new java.awt.Color(227, 209, 232));
        txtApellidoRes.setForeground(new java.awt.Color(132, 116, 161));
        txtApellidoRes.setDisabledTextColor(new java.awt.Color(132, 116, 161));
        txtApellidoRes.setSelectionColor(new java.awt.Color(132, 116, 161));

        txtDuiRes.setBackground(new java.awt.Color(227, 209, 232));
        txtDuiRes.setForeground(new java.awt.Color(132, 116, 161));
        txtDuiRes.setDisabledTextColor(new java.awt.Color(132, 116, 161));
        txtDuiRes.setSelectionColor(new java.awt.Color(132, 116, 161));

        jLabel2.setForeground(new java.awt.Color(132, 116, 161));
        jLabel2.setText("Nombres");

        jLabel3.setForeground(new java.awt.Color(132, 116, 161));
        jLabel3.setText("Apellidos");

        jLabel5.setForeground(new java.awt.Color(132, 116, 161));
        jLabel5.setText("Género");

        jLabel6.setForeground(new java.awt.Color(132, 116, 161));
        jLabel6.setText("DUI");

        jLabel7.setForeground(new java.awt.Color(132, 116, 161));
        jLabel7.setText("Parentesco");

        jLabel8.setForeground(new java.awt.Color(132, 116, 161));
        jLabel8.setText("N° de paciente");

        cmbGenero.setBackground(new java.awt.Color(227, 209, 232));
        cmbGenero.setForeground(new java.awt.Color(132, 116, 161));
        cmbGenero.setLabeText("");

        txtNPaciente.setBackground(new java.awt.Color(227, 209, 232));
        txtNPaciente.setForeground(new java.awt.Color(132, 116, 161));
        txtNPaciente.setDisabledTextColor(new java.awt.Color(132, 116, 161));
        txtNPaciente.setSelectionColor(new java.awt.Color(132, 116, 161));

        javax.swing.GroupLayout panelRedondeado1Layout = new javax.swing.GroupLayout(panelRedondeado1);
        panelRedondeado1.setLayout(panelRedondeado1Layout);
        panelRedondeado1Layout.setHorizontalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addComponent(panelRedondeado3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombreRes, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(43, 43, 43)
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                                .addComponent(cmbGenero, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(27, 27, 27)))
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(txtParentesco, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtApellidoRes, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(43, 43, 43)
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDuiRes, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(86, 86, 86))
                            .addComponent(txtNPaciente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(15, 15, 15))
        );
        panelRedondeado1Layout.setVerticalGroup(
            panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addComponent(panelRedondeado3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelRedondeado1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel5)
                    .addComponent(jLabel7))
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRedondeado1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombreRes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtParentesco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRedondeado1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cmbGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelRedondeado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellidoRes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDuiRes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNPaciente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        jPanel2.setBackground(new java.awt.Color(251, 249, 249));
        jPanel2.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jPanel2MouseDragged(evt);
            }
        });
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jPanel2MousePressed(evt);
            }
        });

        BtnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 99.png"))); // NOI18N
        BtnRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        BtnRegresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnRegresarMouseClicked(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Responsable del paciente");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnRegresar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(352, 352, 352))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(BtnRegresar, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(138, 138, 138)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelRedondeado1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBuscarEmpleado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(93, 93, 93)
                        .addComponent(btnResponsables, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(107, 107, 107))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtBuscarEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(71, 71, 71)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnResponsables, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 66, Short.MAX_VALUE)
                .addComponent(panelRedondeado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnRegresarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegresarMouseClicked
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_BtnRegresarMouseClicked

    private void jPanel2MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseDragged
        // TODO add your handling code here:
        FiveCodMoverJFrame.MouseDraggedFrame(evt,this);
    }//GEN-LAST:event_jPanel2MouseDragged

    private void jPanel2MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MousePressed
        // TODO add your handling code here:
         FiveCodMoverJFrame.MousePressed(evt);
    }//GEN-LAST:event_jPanel2MousePressed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        // TODO add your handling code here:
        GuardarResponsables();
        LimpiarCampos();
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void btnResponsablesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResponsablesActionPerformed
        // TODO add your handling code here:
        FrmListaResponsable lista = new FrmListaResponsable();
        lista.setVisible(true);
    }//GEN-LAST:event_btnResponsablesActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        EliminarResponsable();
        LimpiarCampos();
    }//GEN-LAST:event_btnEliminarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmResponsablesPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmResponsablesPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmResponsablesPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmResponsablesPaciente.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmResponsablesPaciente().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BtnRegresar;
    public static OtrasClases.BotonPersonalizado btnEliminar;
    public static OtrasClases.BotonPersonalizado btnIngresar;
    public static OtrasClases.BotonPersonalizado btnResponsables;
    public static OtrasClases.ComboboxRosado cmbGenero;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    public static javax.swing.JLabel lblID;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    public static OtrasClases.JtextFieldPersonalizado txtApellidoRes;
    private OtrasClases.JtextFieldPersonalizado txtBuscarEmpleado;
    public static OtrasClases.JtextFieldPersonalizado txtDuiRes;
    public static OtrasClases.JtextFieldPersonalizado txtNPaciente;
    public static OtrasClases.JtextFieldPersonalizado txtNombreRes;
    public static OtrasClases.JtextFieldPersonalizado txtParentesco;
    // End of variables declaration//GEN-END:variables
}
