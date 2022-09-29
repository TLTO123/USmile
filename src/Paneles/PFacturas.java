/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Paneles;

import Controlador.Cfactura;
import Notificaciones.NotificacionCorrecta;
import Notificaciones.NotificacionError;
import OtrasClases.Fuentes;
import OtrasClases.TextPrompt;
import OtrasClases.TextPrompt2;
import Vista.FrmPrimerUso;
import java.awt.event.ItemEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author alexm
 */
public class PFacturas extends javax.swing.JPanel {

    Fuentes tipoFuente;
    DefaultTableModel modelo;
    DefaultTableModel modelo2;
    private List myArrayList;
    private List myArrayList1;
    private List myArrayList2;
    private List myArrayList3;
    DefaultComboBoxModel<String> modelcombo;
    DefaultComboBoxModel<String> modelcombo1;
    DefaultComboBoxModel<String> modelcombo2;
    DefaultComboBoxModel<String> modelcombo3;
    private int id_consulta = 0;
    private int id_estado = 0;
    private int id_tipo_trabajo = 0;
    private int id_factura = 0;
    Calendar c2 = new GregorianCalendar();
    
    /**
     * Creates new form PFacturas
     */
    public PFacturas() {
        initComponents();
        CargarConsulta();
        CargarEstado();
        CargarTipoTrabajo();
        CargarFactura();
        String[] Facturas = {"N° de factura", "N° de consulta", "Monto total", "Estado", "Fecha"};
        modelo = new DefaultTableModel(null, Facturas);
        tbFacturas.setModel(modelo);
        cargarTabla();
        Calendar c2 = new GregorianCalendar();
        dcFecha.setCalendar(c2);
        dcFecha.setEnabled(false);
        String[] Detalle_Facturas = {"N° de factura", "Cantidad", "Tipo Trabajo", "IVA", "Total parcial", "Factura"};
        modelo2 = new DefaultTableModel(null, Detalle_Facturas);
        tbDetalleFactura.setModel(modelo2);
        cargarTablaDetalle();
        dcFecha.setVisible(false);
        btnEliminar.setEnabled(false);
        
    }
    
    void fuentes(){
        tipoFuente = new Fuentes();
        jLabel1.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 17));
        jLabel6.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 17));        
        btnGenerar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnGuardar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        btnEliminar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        jLabel2.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        jLabel4.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        jLabel5.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 13));
        txtMonto.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtIDFactura.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtCantidad.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        txtTotalParcial.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbTipoTrabajo.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbNFactura.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbNConsulta.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
        cmbEstado.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 15));
    }
    
    void textPrompt(){
        TextPrompt2 ph2 = new TextPrompt2("Cantidad", txtCantidad);
        TextPrompt2 ph3 = new TextPrompt2("Total parcial", txtTotalParcial);
    }
    
    /**
     * is a void method that resets text fields and combobox to a null value.
     */
    void limpiarCamposFactura(){
        cmbNConsulta.setSelectedIndex(0);
        txtMonto.setText("");
        cmbEstado.setSelectedItem(0);
        txtIDFactura.setText("");
    }
    
    /**
     * is a void method that resets text fields and combobox to a null value.
     */
    void limpiarCamposDetalleFac(){
        txtCantidad.setText("");
        cmbTipoTrabajo.setSelectedIndex(0);
        txtTotalParcial.setText("");
        cmbNFactura.setSelectedIndex(0);
    }

    /**
     * is a void method that loads data for the table "tbcitas" wich show the entire information of each bill.
     */
    void cargarTabla() {
        Cfactura tabla = new Cfactura();
        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
        try {
            ResultSet rs = tabla.CargarTabla();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_factura"), rs.getInt("id_consulta"), rs.getString("monto_total"), rs.getInt("id_estado_factura"), rs.getDate("fecha_factura")};
                modelo.addRow(oValores);
            }
        } catch (Exception e) {
        }
    }

    void cargarTablaDetalle() {
        Cfactura tabla1 = new Cfactura();
        while (modelo2.getRowCount() > 0) {
            modelo2.removeRow(0);
        }
        try {
            ResultSet rs = tabla1.CargarTablaDetalle();
            while (rs.next()) {
                Object[] oValores = {rs.getInt("id_detalle_factura"), rs.getDouble("cantidad"), rs.getInt("id_tipo_trabajo"), rs.getDouble("IVA"), rs.getDouble("total_parcial"), rs.getInt("id_factura")};
                modelo2.addRow(oValores);
            }
        } catch (Exception e) {
        }
    }

    /**
     * is a void method that loads data for the table "tbcitas" wich show the entire information of each query.
     */
    final void CargarConsulta() {
        FrmPrimerUso fac = new FrmPrimerUso("Uhlelo");
        Cfactura objfac = new Cfactura();
        myArrayList = new ArrayList();
        try {
            ResultSet rs = objfac.CargarConsultaResultSet();
            if (rs.next()) {
                modelcombo = new DefaultComboBoxModel<>();
                modelcombo.addElement("Seleccione la consulta");
                do {
                    myArrayList.add(rs.getInt("id_consulta"));
                    modelcombo.addElement(rs.getString("id_consulta"));
                    cmbNConsulta.setModel(modelcombo);
                } while (rs.next());
            } else {
                NotificacionError error = new NotificacionError(fac, true);
                error.CodigoError.setText("UH-E0025: ");
                error.texto.setText("No existen consultas por cargar");
                error.setVisible(true);

            }
        } catch (SQLException e) {
            NotificacionError error = new NotificacionError(fac, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se han podido cargar los datos, consulte a el Administrador");
            error.setVisible(true);
        }
    }

    /**
     * Is a void method that loads type of job into a combobox to select the required data 
     */
    final void CargarTipoTrabajo() {
        FrmPrimerUso fac = new FrmPrimerUso("Uhlelo");
        Cfactura objfac2 = new Cfactura();
        myArrayList2 = new ArrayList();
        try {
            ResultSet rs = objfac2.CargarTrabajoResultSet();
            if (rs.next()) {
                modelcombo2 = new DefaultComboBoxModel<>();
                modelcombo2.addElement("Seleccione el Trabajo");
                do {
                    myArrayList2.add(rs.getInt("id_tipo_trabajo"));
                    modelcombo2.addElement(rs.getString("trabajo"));
                    cmbTipoTrabajo.setModel(modelcombo2);
                } while (rs.next());
            } else {
                NotificacionError error = new NotificacionError(fac, true);
                error.CodigoError.setText("UH-E0025: ");
                error.texto.setText("No existen trabajos por cargar");
                error.setVisible(true);

            }
        } catch (SQLException e) {
            NotificacionError error = new NotificacionError(fac, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se han podido cargar los datos, consulte a el Administrador");
            error.setVisible(true);
        }
    }

    /**
     * Is a void method that loads bills into a combobox to select the required data 
     */
    final void CargarFactura() {
        FrmPrimerUso fac = new FrmPrimerUso("Uhlelo");
        Cfactura objfac2 = new Cfactura();
        myArrayList3 = new ArrayList();
        try {
            ResultSet rs = objfac2.CargarFacturaResultSet();
            if (rs.next()) {
                modelcombo3 = new DefaultComboBoxModel<>();
                modelcombo3.addElement("Seleccione la factura");
                do {
                    myArrayList3.add(rs.getInt("id_factura"));
                    modelcombo3.addElement(rs.getString("id_factura"));
                    cmbNFactura.setModel(modelcombo3);
                } while (rs.next());
            } else {
                

            }
        } catch (SQLException e) {
            NotificacionError error = new NotificacionError(fac, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se han podido cargar los datos, consulte a el Administrador");
            error.setVisible(true);
        }
    }

    /**
     * Is a void method that loads bill status into a combobox to select the required data 
     */
    final void CargarEstado() {
        FrmPrimerUso fac1 = new FrmPrimerUso("Uhlelo");
        Cfactura objfac1 = new Cfactura();
        myArrayList1 = new ArrayList();
        try {
            ResultSet rs = objfac1.CargarEstadoResultSet();
            if (rs.next()) {
                modelcombo1 = new DefaultComboBoxModel<>();
                modelcombo1.addElement("Seleccione el estado");
                do {
                    myArrayList.add(rs.getInt("id_estado_factura"));
                    modelcombo1.addElement(rs.getString("estado_factura"));
                    cmbEstado.setModel(modelcombo1);
                } while (rs.next());
            } else {
                NotificacionError error = new NotificacionError(fac1, true);
                error.CodigoError.setText("UH-E0025: ");
                error.texto.setText("No existen estados por cargar");
                error.setVisible(true);

            }
        } catch (SQLException e) {
            NotificacionError error = new NotificacionError(fac1, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("No se han podido cargar los datos, consulte a el Administrador");
            error.setVisible(true);
        }
    }

    public Calendar c;

    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table bills.
     */
    void CrearFactura() {
        if (txtMonto.getText().trim().isEmpty()) {
            FrmPrimerUso fac1 = new FrmPrimerUso("Uhlelo");
            NotificacionError error = new NotificacionError(fac1, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("Existen campos vacios, informacion incompleta");
            error.setVisible(true);
        } else {
            Cfactura add = new Cfactura();
            add.id_consulta = (id_consulta);
            add.monto_total = txtMonto.getText();
            add.id_estado_factura = (cmbEstado.getSelectedIndex());
            Date date = dcFecha.getDate();
            c = new GregorianCalendar();
            c.setTime(date);
            String fecha = String.valueOf(c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DAY_OF_MONTH));
            add.setFecha_factura(fecha);
            boolean respuesta = add.FechaController();
            if (respuesta == true) {
                FrmPrimerUso fac1 = new FrmPrimerUso("Uhlelo");
                NotificacionCorrecta gg = new NotificacionCorrecta(fac1, true);
                gg.texto.setText("Factura generada exitosamente");
                gg.setVisible(true);
                limpiarCamposFactura();
            } else {
                FrmPrimerUso fac2 = new FrmPrimerUso("Uhlelo");
                NotificacionError error = new NotificacionError(fac2, true);
                error.CodigoError.setText("UH-E0022: ");
                error.texto.setText("Ocurrio un error al generar la factura");
                error.setVisible(true);
            }
        }
    }

    double monto_total;
    int id_factura2;

    /**
     * is a void method that calculate the total bill amount
     */
    void ObtenerMonto() {
        try {
            Cfactura obj = new Cfactura();
            ResultSet rs = obj.ObtenerMontoResultSet();
            if (rs.next()) {
                id_factura2 = rs.getInt("id_factura");
                System.out.println(id_factura2);
                monto_total = rs.getDouble("monto_total");
                System.out.println(monto_total);
            }
        } catch (SQLException e) {
        }

    }

    /**
     * is a void method where the writen data in each textfield and selected from each combobox is inserted into the table bill detail.
     */
    void CrearDetalleFactura() {
        if (txtCantidad.getText().trim().isEmpty() || txtTotalParcial.getText().trim().isEmpty()) {
            FrmPrimerUso fac1 = new FrmPrimerUso("Uhlelo");
            NotificacionError error = new NotificacionError(fac1, true);
            error.CodigoError.setText("UH-E0025: ");
            error.texto.setText("Existen campos vacios, informacion incompleta");
            error.setVisible(true);
        } else {
            Cfactura add2 = new Cfactura();
            add2.cantidad = txtCantidad.getText();
            add2.setId_tipo_trabajo(id_tipo_trabajo); 
            ObtenerMonto();
            add2.id_factura2 = id_factura2;
            double IVA = (monto_total * 13) / 100;
            add2.setIVA(IVA);
            double total_parcial1 = Double.valueOf(txtTotalParcial.getText());
            add2.setTotal_parcial(total_parcial1);
            boolean respuesta2 = add2.DetalleFacturaControler();
            if (respuesta2 == true) {
                FrmPrimerUso fac1 = new FrmPrimerUso("Uhlelo");
                NotificacionCorrecta gg = new NotificacionCorrecta(fac1, true);
                gg.texto.setText("El detalle de la factura se a generado exitosamente");
                gg.setVisible(true);
                cargarTablaDetalle();
                limpiarCamposDetalleFac();
            } else {
                FrmPrimerUso fac2 = new FrmPrimerUso("Uhlelo");
                NotificacionError error = new NotificacionError(fac2, true);
                error.CodigoError.setText("UH-E0022: ");
                error.texto.setText("Ocurrio un error al generar el detalle de la factura");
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
        jPanel2 = new javax.swing.JPanel();
        dcFecha = new com.toedter.calendar.JDateChooser();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        jLabel1 = new javax.swing.JLabel();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        cmbNConsulta = new OtrasClases.Combobox();
        txtMonto = new OtrasClases.JtextFieldPersonalizado();
        cmbEstado = new OtrasClases.Combobox();
        txtIDFactura = new OtrasClases.JtextFieldPersonalizado();
        btnGenerar = new OtrasClases.BotonPersonalizado();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbFacturas = new rojerusan.RSTableMetro();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbDetalleFactura = new rojerusan.RSTableMetro();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        panelRedondeado5 = new OtrasClases.PanelRedondeado();
        jLabel6 = new javax.swing.JLabel();
        panelRedondeado6 = new OtrasClases.PanelRedondeado();
        jPanel4 = new javax.swing.JPanel();
        txtCantidad = new OtrasClases.JtextFieldPersonalizado();
        cmbTipoTrabajo = new OtrasClases.ComboboxRosado();
        txtTotalParcial = new OtrasClases.JtextFieldPersonalizado();
        cmbNFactura = new OtrasClases.ComboboxRosado();
        panelRedondeado7 = new OtrasClases.PanelRedondeado();
        btnGuardar = new OtrasClases.BotonPersonalizado();
        btnEliminar = new OtrasClases.BotonPersonalizado();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1134, 330));
        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 20));

        dcFecha.setPreferredSize(new java.awt.Dimension(0, 0));
        jPanel2.add(dcFecha);

        panelRedondeado1.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(900, 150));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new java.awt.BorderLayout());

        panelRedondeado2.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(800, 50));
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setRoundTopRight(50);
        panelRedondeado2.setLayout(new java.awt.BorderLayout());

        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Información de la factura");
        panelRedondeado2.add(jLabel1, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(panelRedondeado2, java.awt.BorderLayout.PAGE_START);

        panelRedondeado3.setBackground(new java.awt.Color(224, 244, 243));
        panelRedondeado3.setRoundBottomLeft(50);
        panelRedondeado3.setRoundBottomRight(50);
        panelRedondeado3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        cmbNConsulta.setBackground(new java.awt.Color(200, 240, 239));
        cmbNConsulta.setLabeText("");
        cmbNConsulta.setPreferredSize(new java.awt.Dimension(125, 35));
        cmbNConsulta.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbNConsultaItemStateChanged(evt);
            }
        });
        panelRedondeado3.add(cmbNConsulta, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 35, -1, -1));

        txtMonto.setBackground(new java.awt.Color(200, 240, 239));
        txtMonto.setForeground(new java.awt.Color(47, 186, 181));
        txtMonto.setMinimumSize(new java.awt.Dimension(136, 35));
        txtMonto.setPreferredSize(new java.awt.Dimension(136, 35));
        panelRedondeado3.add(txtMonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(165, 35, -1, -1));

        cmbEstado.setBackground(new java.awt.Color(200, 240, 239));
        cmbEstado.setLabeText("");
        cmbEstado.setPreferredSize(new java.awt.Dimension(125, 35));
        cmbEstado.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbEstadoItemStateChanged(evt);
            }
        });
        panelRedondeado3.add(cmbEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(321, 35, -1, -1));

        txtIDFactura.setBackground(new java.awt.Color(200, 240, 239));
        txtIDFactura.setForeground(new java.awt.Color(47, 186, 181));
        txtIDFactura.setEnabled(false);
        txtIDFactura.setPreferredSize(new java.awt.Dimension(200, 35));
        panelRedondeado3.add(txtIDFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(466, 35, -1, -1));

        btnGenerar.setBackground(new java.awt.Color(136, 201, 199));
        btnGenerar.setBorder(null);
        btnGenerar.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerar.setText("Generar");
        btnGenerar.setBorderColor(new java.awt.Color(136, 201, 199));
        btnGenerar.setColor(new java.awt.Color(136, 201, 199));
        btnGenerar.setColorClick(new java.awt.Color(47, 186, 181));
        btnGenerar.setColorOver(new java.awt.Color(47, 186, 181));
        btnGenerar.setPreferredSize(new java.awt.Dimension(150, 35));
        btnGenerar.setRadius(15);
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });
        panelRedondeado3.add(btnGenerar, new org.netbeans.lib.awtextra.AbsoluteConstraints(686, 35, -1, -1));

        jLabel2.setForeground(new java.awt.Color(47, 185, 180));
        jLabel2.setText("N° de consulta");
        panelRedondeado3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        jLabel3.setForeground(new java.awt.Color(47, 185, 180));
        jLabel3.setText("Monto total");
        panelRedondeado3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, -1, -1));

        jLabel4.setForeground(new java.awt.Color(47, 185, 180));
        jLabel4.setText("N° de la factura");
        panelRedondeado3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 10, -1, -1));

        jLabel5.setForeground(new java.awt.Color(47, 185, 180));
        jLabel5.setText("Estado ");
        panelRedondeado3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 10, -1, -1));

        panelRedondeado1.add(panelRedondeado3, java.awt.BorderLayout.CENTER);

        jPanel2.add(panelRedondeado1);

        tbFacturas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbFacturas.setColorBackgoundHead(new java.awt.Color(47, 186, 181));
        tbFacturas.setColorBordeFilas(new java.awt.Color(136, 201, 199));
        tbFacturas.setColorBordeHead(new java.awt.Color(136, 201, 199));
        tbFacturas.setColorFilasBackgound1(new java.awt.Color(200, 240, 239));
        tbFacturas.setColorFilasBackgound2(new java.awt.Color(200, 240, 239));
        tbFacturas.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbFacturas.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbFacturas.setColorSelBackgound(new java.awt.Color(47, 186, 181));
        tbFacturas.setColorSelForeground(new java.awt.Color(0, 0, 0));
        tbFacturas.setPreferredScrollableViewportSize(new java.awt.Dimension(950, 150));
        tbFacturas.setPreferredSize(new java.awt.Dimension(400, 50));
        jScrollPane1.setViewportView(tbFacturas);

        jPanel2.add(jScrollPane1);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 40, 40));

        tbDetalleFactura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDetalleFactura.setColorBackgoundHead(new java.awt.Color(204, 171, 216));
        tbDetalleFactura.setColorBordeFilas(new java.awt.Color(151, 73, 178));
        tbDetalleFactura.setColorBordeHead(new java.awt.Color(151, 73, 178));
        tbDetalleFactura.setColorFilasBackgound1(new java.awt.Color(230, 214, 234));
        tbDetalleFactura.setColorFilasBackgound2(new java.awt.Color(230, 214, 234));
        tbDetalleFactura.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbDetalleFactura.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbDetalleFactura.setColorSelBackgound(new java.awt.Color(151, 73, 178));
        tbDetalleFactura.setColorSelForeground(new java.awt.Color(0, 0, 0));
        tbDetalleFactura.setPreferredScrollableViewportSize(new java.awt.Dimension(600, 200));
        tbDetalleFactura.setPreferredSize(new java.awt.Dimension(310, 64));
        tbDetalleFactura.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDetalleFacturaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbDetalleFactura);

        jPanel3.add(jScrollPane2);

        panelRedondeado4.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado4.setPreferredSize(new java.awt.Dimension(400, 305));
        panelRedondeado4.setRoundBottomLeft(50);
        panelRedondeado4.setRoundBottomRight(50);
        panelRedondeado4.setRoundTopLeft(50);
        panelRedondeado4.setRoundTopRight(50);
        panelRedondeado4.setLayout(new java.awt.BorderLayout());

        panelRedondeado5.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado5.setPreferredSize(new java.awt.Dimension(400, 35));
        panelRedondeado5.setRoundTopLeft(50);
        panelRedondeado5.setRoundTopRight(50);
        panelRedondeado5.setLayout(new java.awt.BorderLayout());

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Detalle de la factura");
        panelRedondeado5.add(jLabel6, java.awt.BorderLayout.CENTER);

        panelRedondeado4.add(panelRedondeado5, java.awt.BorderLayout.PAGE_START);

        panelRedondeado6.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado6.setRoundBottomLeft(50);
        panelRedondeado6.setRoundBottomRight(50);
        panelRedondeado6.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(243, 235, 243));
        jPanel4.setPreferredSize(new java.awt.Dimension(100, 200));
        jPanel4.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 10));

        txtCantidad.setBackground(new java.awt.Color(227, 209, 232));
        txtCantidad.setForeground(new java.awt.Color(132, 116, 161));
        txtCantidad.setPreferredSize(new java.awt.Dimension(330, 38));
        jPanel4.add(txtCantidad);

        cmbTipoTrabajo.setBackground(new java.awt.Color(227, 209, 232));
        cmbTipoTrabajo.setLabeText("");
        cmbTipoTrabajo.setPreferredSize(new java.awt.Dimension(330, 35));
        cmbTipoTrabajo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbTipoTrabajoItemStateChanged(evt);
            }
        });
        jPanel4.add(cmbTipoTrabajo);

        txtTotalParcial.setBackground(new java.awt.Color(227, 209, 232));
        txtTotalParcial.setForeground(new java.awt.Color(132, 116, 161));
        txtTotalParcial.setPreferredSize(new java.awt.Dimension(330, 38));
        jPanel4.add(txtTotalParcial);

        cmbNFactura.setBackground(new java.awt.Color(227, 209, 232));
        cmbNFactura.setLabeText("");
        cmbNFactura.setPreferredSize(new java.awt.Dimension(330, 35));
        cmbNFactura.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbNFacturaItemStateChanged(evt);
            }
        });
        jPanel4.add(cmbNFactura);

        panelRedondeado6.add(jPanel4, java.awt.BorderLayout.PAGE_START);

        panelRedondeado7.setBackground(new java.awt.Color(243, 235, 243));
        panelRedondeado7.setRoundBottomLeft(50);
        panelRedondeado7.setRoundBottomRight(50);
        panelRedondeado7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        btnGuardar.setBackground(new java.awt.Color(204, 171, 216));
        btnGuardar.setBorder(null);
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColor(new java.awt.Color(204, 171, 216));
        btnGuardar.setColorClick(new java.awt.Color(132, 116, 161));
        btnGuardar.setColorOver(new java.awt.Color(132, 116, 161));
        btnGuardar.setPreferredSize(new java.awt.Dimension(150, 35));
        btnGuardar.setRadius(15);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        panelRedondeado7.add(btnGuardar);

        btnEliminar.setBackground(new java.awt.Color(204, 171, 216));
        btnEliminar.setBorder(null);
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColor(new java.awt.Color(204, 171, 216));
        btnEliminar.setColorClick(new java.awt.Color(132, 116, 161));
        btnEliminar.setColorOver(new java.awt.Color(132, 116, 161));
        btnEliminar.setPreferredSize(new java.awt.Dimension(150, 35));
        btnEliminar.setRadius(15);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        panelRedondeado7.add(btnEliminar);

        panelRedondeado6.add(panelRedondeado7, java.awt.BorderLayout.CENTER);

        panelRedondeado4.add(panelRedondeado6, java.awt.BorderLayout.CENTER);

        jPanel3.add(panelRedondeado4);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbNConsultaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbNConsultaItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbNConsulta.getSelectedIndex();
            if (pos == 0) {
                id_consulta = 0;
            } else {
                int dim = myArrayList.size();
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        id_consulta = (int) myArrayList.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbNConsultaItemStateChanged

    private void cmbEstadoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbEstadoItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbEstado.getSelectedIndex();
            if (pos == 0) {
                id_estado = 0;
            } else {
                int dim = myArrayList.size();
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        id_estado = (int) myArrayList.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbEstadoItemStateChanged

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        // TODO add your handling code here:
        CrearFactura();
        cargarTabla();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void cmbTipoTrabajoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbTipoTrabajoItemStateChanged
        // TODO add your handling code here:
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbTipoTrabajo.getSelectedIndex();
            if (pos == 0) {
                id_tipo_trabajo = 0;
            } else {
                int dim = myArrayList2.size();
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        id_tipo_trabajo = (int) myArrayList2.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbTipoTrabajoItemStateChanged

    private void cmbNFacturaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbNFacturaItemStateChanged
        // TODO add your handling code here:
         if (evt.getStateChange() == ItemEvent.SELECTED) {
            int pos = cmbNFactura.getSelectedIndex();
            if (pos == 0) {
                id_factura = 0;
            } else {
                int dim = myArrayList3.size();
                for (int i = 0; i < dim; i++) {
                    if (i == pos - 1) {
                        id_factura = (int) myArrayList3.get(i);
                    }
                }
            }
        }
    }//GEN-LAST:event_cmbNFacturaItemStateChanged

    private void tbDetalleFacturaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDetalleFacturaMouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() ==1) {
            JTable rcp =(JTable) evt.getSource();
            txtIDFactura.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(),0).toString());
            txtCantidad.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(),1).toString());
            cmbTipoTrabajo.setSelectedIndex((int)rcp.getModel().getValueAt(rcp.getSelectedRow(),2));
            txtTotalParcial.setText(rcp.getModel().getValueAt(rcp.getSelectedRow(),4).toString());
            cmbNFactura.setSelectedItem((int)rcp.getModel().getValueAt(rcp.getSelectedRow(),5));
            txtCantidad.setEnabled(false);
            cmbTipoTrabajo.setEnabled(false);
            txtTotalParcial.setEnabled(false);
            cmbNFactura.setEnabled(false);
            btnGuardar.setEnabled(false);
            btnEliminar.setEnabled(true);
        }
    }//GEN-LAST:event_tbDetalleFacturaMouseClicked

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        CrearDetalleFactura();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        if (txtIDFactura.getText().trim().isEmpty()) {
            FrmPrimerUso fac2 = new FrmPrimerUso("Uhlelo");
            NotificacionError error = new NotificacionError(fac2, true);
            error.CodigoError.setText("UH-E0022: ");
            error.texto.setText("Seleccione el registro");
            error.setVisible(true);
        } else {
            Cfactura objeliminar = new Cfactura();
            objeliminar.setId_detalle_factura(Integer.parseInt(txtIDFactura.getText()));
            boolean valor = objeliminar.EliminarDetalleFactura();
            if (valor == true) {
                FrmPrimerUso fac1 = new FrmPrimerUso("Uhlelo");
                NotificacionCorrecta gg = new NotificacionCorrecta(fac1, true);
                gg.texto.setText("El detalle de la factura se elimino exitosamente");
                gg.setVisible(true);
                cargarTablaDetalle();
                btnGuardar.setEnabled(true);
                 btnEliminar.setEnabled(false);
            }else{
                FrmPrimerUso fac2 = new FrmPrimerUso("Uhlelo");
                NotificacionError error = new NotificacionError(fac2, true);
                error.CodigoError.setText("UH-E0022: ");
                error.texto.setText("Ocurrio un error al eliminar el detalle de la factura");
                error.setVisible(true);
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private OtrasClases.BotonPersonalizado btnEliminar;
    private OtrasClases.BotonPersonalizado btnGenerar;
    private OtrasClases.BotonPersonalizado btnGuardar;
    private OtrasClases.Combobox cmbEstado;
    private OtrasClases.Combobox cmbNConsulta;
    private OtrasClases.ComboboxRosado cmbNFactura;
    private OtrasClases.ComboboxRosado cmbTipoTrabajo;
    private com.toedter.calendar.JDateChooser dcFecha;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado2;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    private OtrasClases.PanelRedondeado panelRedondeado4;
    private OtrasClases.PanelRedondeado panelRedondeado5;
    private OtrasClases.PanelRedondeado panelRedondeado6;
    private OtrasClases.PanelRedondeado panelRedondeado7;
    private rojerusan.RSTableMetro tbDetalleFactura;
    private rojerusan.RSTableMetro tbFacturas;
    private OtrasClases.JtextFieldPersonalizado txtCantidad;
    private OtrasClases.JtextFieldPersonalizado txtIDFactura;
    private OtrasClases.JtextFieldPersonalizado txtMonto;
    private OtrasClases.JtextFieldPersonalizado txtTotalParcial;
    // End of variables declaration//GEN-END:variables
}
