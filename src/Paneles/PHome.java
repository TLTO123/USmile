/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Paneles;

import Controlador.CCitas;
import Controlador.CLogin;
import Controlador.CPaciente;
import Graficos.Chart;
import Graficos.LineChart;
import Graficos.ModelChart;
import OtrasClases.Fuentes;
import OtrasClases.MultiLineLabelUI;
import OtrasClases.TextPrompt;
import Vista.FrmLogin;
import com.mxrck.autocompleter.TextAutoCompleter;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author alexm
 */
public class PHome extends javax.swing.JPanel {

    Fuentes tipoFuente;
     private ImageIcon imgi;
     public static int id_pac;
     int NcitasHoy;
     int NcitasAyer;
     int NcitasAnteayer;
     private TextAutoCompleter ac;
    Chart chart1 = new Chart();
    Chart chart = new Chart();
    LineChart lineChart = new LineChart();
    CLogin clogin = new CLogin();
     
    @Override
    public boolean imageUpdate(Image img, int infoflags, int x, int y, int w, int h) {
        return super.imageUpdate(img, infoflags, x, y, w, h); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
     
    /**
     * Creates new form PHome
     */
    public PHome() {
        initComponents();
        fuentes();
        TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscar);
        ac = new TextAutoCompleter(txtBuscar);
        ac.addItem("Pacientes");
        ac.addItem("Citas");
        ac.addItem("Empleados");
        ac.addItem("Usuarios");
        setJTexFieldChanged(txtcambioTamanio);
        setBuscadorChanged(txtBuscar);
        txtcambioTamanio.setVisible(false);
        cargarImagenUser();
        cargarPacientes1();
        jLabel4.setUI(MultiLineLabelUI.labelUI);
        jLabel6.setUI(MultiLineLabelUI.labelUI);
        jLabel8.setUI(MultiLineLabelUI.labelUI);
        obtenerNCitas();
        init();
        lblBienvenida.setText("Bienvenido "+clogin.getUsuario());
//        cargarGraficoCitas();
       cargarGraficoEmpleados();
    }
    
    public PHome(int tamanio){
        initComponents();
        fuentes();
        TextPrompt ph2 = new TextPrompt("Buscar...", txtBuscar);
        tamanioPequenio();
        setJTexFieldChanged(txtcambioTamanio);
        txtcambioTamanio.setVisible(false);
        cargarImagenUser();
        cargarPacientes1();
        jLabel4.setUI(MultiLineLabelUI.labelUI);
        jLabel6.setUI(MultiLineLabelUI.labelUI);
        jLabel8.setUI(MultiLineLabelUI.labelUI);
        cargarGraficoCitas();
    }
    
     void fuentes(){
         tipoFuente = new Fuentes();
         txtBuscar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
         lblBienvenida.setFont(tipoFuente.fuente(tipoFuente.DonegalOne, 0, 25));
         lblAgendaDia.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 27));
         jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 16));
         jLabel4.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
         jLabel5.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 16));
         jLabel6.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
         jLabel7.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 16));
         jLabel8.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 14));
         lblTituloGrafico.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
     }
     
     void fuentesPequenio(){
         tipoFuente = new Fuentes();
         txtBuscar.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 11));
         lblBienvenida.setFont(tipoFuente.fuente(tipoFuente.DonegalOne, 0, 20));
         lblAgendaDia.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 23));
         jLabel3.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 14));
         jLabel4.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
         jLabel5.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 14));
         jLabel6.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
         jLabel7.setFont(tipoFuente.fuente(tipoFuente.Inter, 1, 14));
         jLabel8.setFont(tipoFuente.fuente(tipoFuente.Inter, 0, 12));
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
        if (txtcambioTamanio.getText().equals("Uhlelo"))
        {
          tamanioPequenio();

        }else if (txtcambioTamanio.getText().equals("Uhlelo2"))
        {
            TamanioNormal();
        }
    }
    
    void tamanioPequenio(){
        fuentesPequenio();
        Contenedor1.setPreferredSize(new Dimension(377,658));
        txtBuscar.setBounds(txtBuscar.getX(), txtBuscar.getY(), 285, 35);
        Buscador.setPreferredSize(new Dimension(377,50));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 58_1.png")));
        jLabel2.setPreferredSize(new Dimension(377,193));
        panelRedondeado1.setPreferredSize(new Dimension(327,100));
        panelRedondeado4.setPreferredSize(new Dimension(327,100));
        panelRedondeado7.setPreferredSize(new Dimension(327,100));
    }
    
    void TamanioNormal(){
        fuentes();
        Contenedor1.setPreferredSize(new Dimension(650,733));
        txtBuscar.setBounds(txtBuscar.getX(), txtBuscar.getY(), 580, 35);
        Buscador.setPreferredSize(new Dimension(377,50));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 58.png")));
        jLabel2.setPreferredSize(new Dimension(507,229));
        panelRedondeado1.setPreferredSize(new Dimension(400,100));
        panelRedondeado4.setPreferredSize(new Dimension(400,100));
        panelRedondeado7.setPreferredSize(new Dimension(400,100));
    }
    
     public void cargarImagenUser(){
        CLogin login = new CLogin();
        login.setUsuario(FrmLogin.usuario);
        try{
            ResultSet rs=login.CargarImagenResultSet();
            if (rs.next()) {
                byte[] bi = rs.getBytes("imagen_usuario");
                BufferedImage image = null;
                InputStream in = new ByteArrayInputStream(bi);
                image = ImageIO.read(in);
                imgi = new ImageIcon(image);
                fotoUsuario.setImage(imgi);
            }else{
                System.out.println("error");
            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, e.toString());
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, ex.toString());
        } 
    }
     
     public void cargarPacientes1(){
         try
         {
             ResultSet rs;
             CPaciente pac = new CPaciente();
             rs = pac.obtenerUltimoIDController();
             if (rs.next())
         {
            id_pac= rs.getInt("id_paciente");
            pac.setID_pac(id_pac);
            rs=pac.ObtenerPacienteController();
             if (rs.next())
             {
                 jLabel3.setText(rs.getString("nombres_pac"));
                 jLabel4.setText("Teléfono: "+rs.getString("telefono_pac")+"\n"+"Correo: "+rs.getString("correo_pac")+"\n"+"Nacimiento: "+String.valueOf(rs.getDate("nacimiento_pac")));
                  byte[] foto = rs.getBytes("foto_pac");
                  InputStream in = new ByteArrayInputStream(foto);
                 BufferedImage image = ImageIO.read(in);
                  ImageIcon imgi = new ImageIcon(image);
                 Image imgEscalada = imgi.getImage().getScaledInstance(100,
                 100, Image.SCALE_SMOOTH);
                 Icon iconoEscalado = new ImageIcon(imgEscalada);
                 jLabel9.setIcon(iconoEscalado);
                 pac.setID_pac(id_pac-1);
                 rs=pac.ObtenerPacienteController();
                 if (rs.next())
                 {
                    jLabel5.setText(rs.getString("nombres_pac"));
                    jLabel6.setText("Teléfono: "+rs.getString("telefono_pac")+"\n"+"Correo: "+rs.getString("correo_pac")+"\n"+"Nacimiento: "+String.valueOf(rs.getDate("nacimiento_pac")));
                     byte[] foto2 = rs.getBytes("foto_pac");
                     InputStream in2 = new ByteArrayInputStream(foto2);
                    BufferedImage image2 = ImageIO.read(in2);
                     ImageIcon imgi2 = new ImageIcon(image2);
                    Image imgEscalada2 = imgi.getImage().getScaledInstance(100,
                    100, Image.SCALE_SMOOTH);
                    Icon iconoEscalado2 = new ImageIcon(imgEscalada2);
                    jLabel10.setIcon(iconoEscalado2);
                    pac.setID_pac(id_pac-2);
                    rs=pac.ObtenerPacienteController();
                     if (rs.next())
                     {
                         jLabel7.setText(rs.getString("nombres_pac"));
                        jLabel8.setText("Teléfono: "+rs.getString("telefono_pac")+"\n"+"Correo: "+rs.getString("correo_pac")+"\n"+"Nacimiento: "+String.valueOf(rs.getDate("nacimiento_pac")));
                         byte[] foto3 = rs.getBytes("foto_pac");
                         InputStream in3 = new ByteArrayInputStream(foto3);
                        BufferedImage image3 = ImageIO.read(in3);
                         ImageIcon imgi3= new ImageIcon(image3);
                        Image imgEscalada3 = imgi.getImage().getScaledInstance(100,
                        100, Image.SCALE_SMOOTH);
                        Icon iconoEscalado3 = new ImageIcon(imgEscalada3);
                        jLabel11.setIcon(iconoEscalado3);
                     }
                 }
             }else{
                 System.out.println("error");
             }
         }
         } catch (SQLException e)
         {
             System.out.println(e);
         } catch (IOException ex)
        {
            Logger.getLogger(PHome.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
     
     void obtenerNCitas(){
         try{
             CCitas citas = new CCitas();
             ResultSet rs;
             rs=citas.obtenerNCitasHoyController();
             if (rs.next())
             {
                 NcitasHoy=rs.getInt("N Citas");
                 rs=citas.obtenerNCitasAyerController();
                 if (rs.next())
                 {
                     NcitasAyer=rs.getInt("N Citas");
                     rs=citas.obtenerNCitasAnteayerController();
                     if (rs.next())
                     {
                         NcitasAnteayer=rs.getInt("N Citas");
                     }else{
                         System.out.println("error");
                     }
                 }else{
                     System.out.println("error");
                 }
             }else{
                 System.out.println("error");
             }
         }catch(SQLException e){
             System.out.println(e);
         }
     }
     
     void cargarGraficoCitas(){
        lblTituloGrafico.setText("N° de citas");
        jPanel12.add(chart1);
        jPanel12.revalidate();
        jPanel12.repaint();
        chart1.start();
     }
     
     void cargarGraficoPacientes(){
        lblTituloGrafico.setText("Pacientes");
        jPanel12.add(chart);
        jPanel12.revalidate();
        jPanel12.repaint();
        chart.start();
     }
     
     void cargarGraficoEmpleados(){
         lblTituloGrafico.setText("Empleados");
         jPanel12.add(lineChart);
         jPanel12.revalidate();
         jPanel12.repaint();
        lineChart.start();
     }
     
     
     private void setBuscadorChanged(JTextField txt)
    {
        DocumentListener documentListener = new DocumentListener() {

        @Override
        public void changedUpdate(DocumentEvent documentEvent) {
            printItBuscador(documentEvent);
        }

        @Override
        public void insertUpdate(DocumentEvent documentEvent) {
            printItBuscador(documentEvent);
        }

        @Override
        public void removeUpdate(DocumentEvent documentEvent) {
            printItBuscador(documentEvent);
        }
        };
        txt.getDocument().addDocumentListener(documentListener);

    }
     
     void init(){
        chart1.addLegend("Citas de hoy", new Color(0, 31, 78),new Color(0, 31, 78));
        chart1.addLegend("Citas de ayer", new Color(46, 52, 119), new Color(46, 52, 119));
        chart1.addLegend("Citas de anteayer", new Color(93, 72, 159), new Color(93, 72, 159));
        chart1.addData(new ModelChart("Hoy", new double[]{NcitasHoy,0,0}));
        chart1.addData(new ModelChart("Ayer", new double[]{0,NcitasAyer,0}));
        chart1.addData(new ModelChart("Anteayer", new double[]{0,0,NcitasAnteayer}));
        chart.addLegend("paciente 1", new Color(0, 31, 78),new Color(0, 31, 78));
        chart.addLegend("paciente 2", new Color(46, 52, 119), new Color(46, 52, 119));
        chart.addLegend("paciente 3", new Color(93, 72, 159), new Color(93, 72, 159));
        chart.addData(new ModelChart("prueba", new double[]{80,90,30,80,90,30}));
        chart.addData(new ModelChart("prueba 2", new double[]{30,100,90,80,90,30}));
        chart.addData(new ModelChart("prueba 3", new double[]{20,70,200,80,90,30}));
        lineChart.addLegend("Income", new Color(12, 84, 175), new Color(0, 108, 247));
        lineChart.addLegend("Expense", new Color(54, 4, 143), new Color(104, 49, 200));
        lineChart.addLegend("Profit", new Color(5, 125, 0), new Color(95, 209, 69));
        lineChart.addLegend("Cost", new Color(186, 37, 37), new Color(241, 100, 120));
        lineChart.addData(new ModelChart("January", new double[]{500, 200, 80, 89}));
        lineChart.addData(new ModelChart("February", new double[]{600, 750, 90, 150}));
        lineChart.addData(new ModelChart("March", new double[]{200, 350, 460, 900}));
        lineChart.addData(new ModelChart("April", new double[]{480, 150, 750, 700}));
        lineChart.addData(new ModelChart("May", new double[]{350, 540, 300, 150}));
        lineChart.addData(new ModelChart("June", new double[]{190, 280, 81, 200}));
     }

    private void printItBuscador(DocumentEvent documentEvent) {
        DocumentEvent.EventType type = documentEvent.getType();

        if (type.equals(DocumentEvent.EventType.CHANGE))
        {
            txtEjemploJTextFieldChangedBuscador();
        }
        else if (type.equals(DocumentEvent.EventType.INSERT))
        {
                        txtEjemploJTextFieldChangedBuscador();

        }
        else if (type.equals(DocumentEvent.EventType.REMOVE))
        {
                        txtEjemploJTextFieldChangedBuscador();

        }
    }

    private void txtEjemploJTextFieldChangedBuscador()
    {
        switch (txtBuscar.getText())
        {
            case "Citas":
                jPanel12.removeAll();
                cargarGraficoCitas();
                break;
            case "Pacientes":
                jPanel12.removeAll();
                cargarGraficoPacientes();
                break;
            case "Empleados":
                jPanel12.removeAll();
                cargarGraficoEmpleados();
            default:
                System.out.println("nada");
                break;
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

        Contenedor1 = new javax.swing.JPanel();
        Espacio = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        Buscador = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new OtrasClases.JtextFieldPersonalizado();
        jPanel1 = new javax.swing.JPanel();
        lblBienvenida = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtcambioTamanio = new javax.swing.JTextField();
        jPanel12 = new javax.swing.JPanel();
        lblTituloGrafico = new javax.swing.JLabel();
        Contenedor2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblAgendaDia = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        fotoUsuario = new OtrasClases.ImagenUsuario();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        panelRedondeado1 = new OtrasClases.PanelRedondeado();
        panelRedondeado2 = new OtrasClases.PanelRedondeado();
        jLabel9 = new javax.swing.JLabel();
        panelRedondeado3 = new OtrasClases.PanelRedondeado();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        panelRedondeado4 = new OtrasClases.PanelRedondeado();
        panelRedondeado5 = new OtrasClases.PanelRedondeado();
        jLabel10 = new javax.swing.JLabel();
        panelRedondeado6 = new OtrasClases.PanelRedondeado();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        panelRedondeado7 = new OtrasClases.PanelRedondeado();
        panelRedondeado8 = new OtrasClases.PanelRedondeado();
        jLabel11 = new javax.swing.JLabel();
        panelRedondeado9 = new OtrasClases.PanelRedondeado();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setMaximumSize(new java.awt.Dimension(1400, 733));
        setMinimumSize(new java.awt.Dimension(0, 0));
        setPreferredSize(new java.awt.Dimension(1134, 733));
        setLayout(new java.awt.BorderLayout());

        Contenedor1.setBackground(new java.awt.Color(255, 255, 255));
        Contenedor1.setPreferredSize(new java.awt.Dimension(650, 733));
        Contenedor1.setLayout(new java.awt.BorderLayout());

        Espacio.setBackground(new java.awt.Color(255, 255, 255));
        Espacio.setPreferredSize(new java.awt.Dimension(650, 25));

        javax.swing.GroupLayout EspacioLayout = new javax.swing.GroupLayout(Espacio);
        Espacio.setLayout(EspacioLayout);
        EspacioLayout.setHorizontalGroup(
            EspacioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
        );
        EspacioLayout.setVerticalGroup(
            EspacioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );

        Contenedor1.add(Espacio, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new java.awt.BorderLayout());

        Buscador.setBackground(new java.awt.Color(255, 255, 255));
        Buscador.setPreferredSize(new java.awt.Dimension(650, 50));
        Buscador.setLayout(null);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 53 (1).png"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(1000, 1000));
        Buscador.add(jLabel1);
        jLabel1.setBounds(17, 7, 31, 32);

        txtBuscar.setBackground(new java.awt.Color(200, 240, 239));
        txtBuscar.setForeground(new java.awt.Color(47, 186, 181));
        txtBuscar.setPreferredSize(new java.awt.Dimension(580, 36));
        Buscador.add(txtBuscar);
        txtBuscar.setBounds(53, 5, 580, 36);

        jPanel2.add(Buscador, java.awt.BorderLayout.PAGE_START);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        lblBienvenida.setForeground(new java.awt.Color(0, 0, 0));
        lblBienvenida.setText("¡Bienvenido!");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Rectangle 58.png"))); // NOI18N

        txtcambioTamanio.setEditable(false);
        txtcambioTamanio.setText("jTextField1");

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.BorderLayout());

        lblTituloGrafico.setForeground(new java.awt.Color(0, 0, 0));
        lblTituloGrafico.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTituloGrafico.setText("Titulo del grafico");
        lblTituloGrafico.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblTituloGrafico.setPreferredSize(new java.awt.Dimension(79, 25));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(lblBienvenida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(294, 294, 294)
                                .addComponent(txtcambioTamanio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 611, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 15, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTituloGrafico, javax.swing.GroupLayout.PREFERRED_SIZE, 611, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblBienvenida, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(lblTituloGrafico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtcambioTamanio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel2.add(jPanel1, java.awt.BorderLayout.CENTER);

        Contenedor1.add(jPanel2, java.awt.BorderLayout.CENTER);

        add(Contenedor1, java.awt.BorderLayout.LINE_START);

        Contenedor2.setBackground(new java.awt.Color(247, 235, 251));
        Contenedor2.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(247, 235, 251));
        jPanel3.setPreferredSize(new java.awt.Dimension(484, 60));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 10));

        lblAgendaDia.setForeground(new java.awt.Color(0, 0, 0));
        lblAgendaDia.setText("Agenda del día");
        jPanel3.add(lblAgendaDia);

        Contenedor2.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel4.setBackground(new java.awt.Color(247, 235, 251));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(247, 235, 251));
        jPanel5.setPreferredSize(new java.awt.Dimension(484, 150));
        jPanel5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 20, 5));

        fotoUsuario.setGradientColor1(new java.awt.Color(132, 116, 161));
        fotoUsuario.setGradientColor2(new java.awt.Color(204, 171, 216));
        fotoUsuario.setPreferredSize(new java.awt.Dimension(120, 110));
        jPanel5.add(fotoUsuario);

        jPanel4.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel6.setBackground(new java.awt.Color(247, 235, 251));
        jPanel6.setLayout(new java.awt.BorderLayout());

        jPanel7.setBackground(new java.awt.Color(247, 235, 251));
        jPanel7.setPreferredSize(new java.awt.Dimension(484, 120));
        jPanel7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        panelRedondeado1.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(400, 100));
        panelRedondeado1.setRoundBottomLeft(50);
        panelRedondeado1.setRoundBottomRight(50);
        panelRedondeado1.setRoundTopLeft(50);
        panelRedondeado1.setRoundTopRight(50);
        panelRedondeado1.setLayout(new java.awt.BorderLayout());

        panelRedondeado2.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado2.setPreferredSize(new java.awt.Dimension(150, 100));
        panelRedondeado2.setRoundBottomLeft(50);
        panelRedondeado2.setRoundTopLeft(50);
        panelRedondeado2.setLayout(new java.awt.BorderLayout());

        jLabel9.setPreferredSize(new java.awt.Dimension(100, 100));
        panelRedondeado2.add(jLabel9, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(panelRedondeado2, java.awt.BorderLayout.LINE_START);

        panelRedondeado3.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado3.setRoundBottomRight(50);
        panelRedondeado3.setRoundTopRight(50);
        panelRedondeado3.setLayout(new java.awt.BorderLayout());

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Paciente 1");
        jLabel3.setPreferredSize(new java.awt.Dimension(34, 30));
        panelRedondeado3.add(jLabel3, java.awt.BorderLayout.PAGE_START);

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Descripción");
        jLabel4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRedondeado3.add(jLabel4, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(panelRedondeado3, java.awt.BorderLayout.CENTER);

        jPanel7.add(panelRedondeado1);

        jPanel6.add(jPanel7, java.awt.BorderLayout.PAGE_START);

        jPanel8.setBackground(new java.awt.Color(247, 235, 251));
        jPanel8.setMaximumSize(new java.awt.Dimension(484, 120));
        jPanel8.setPreferredSize(new java.awt.Dimension(484, 120));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jPanel9.setBackground(new java.awt.Color(247, 235, 251));
        jPanel9.setMinimumSize(new java.awt.Dimension(484, 120));
        jPanel9.setPreferredSize(new java.awt.Dimension(484, 120));
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        panelRedondeado4.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado4.setPreferredSize(new java.awt.Dimension(400, 100));
        panelRedondeado4.setRoundBottomLeft(50);
        panelRedondeado4.setRoundBottomRight(50);
        panelRedondeado4.setRoundTopLeft(50);
        panelRedondeado4.setRoundTopRight(50);
        panelRedondeado4.setLayout(new java.awt.BorderLayout());

        panelRedondeado5.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado5.setPreferredSize(new java.awt.Dimension(150, 100));
        panelRedondeado5.setRoundBottomLeft(50);
        panelRedondeado5.setRoundTopLeft(50);
        panelRedondeado5.setLayout(new java.awt.BorderLayout());
        panelRedondeado5.add(jLabel10, java.awt.BorderLayout.CENTER);

        panelRedondeado4.add(panelRedondeado5, java.awt.BorderLayout.LINE_START);

        panelRedondeado6.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado6.setRoundBottomRight(50);
        panelRedondeado6.setRoundTopRight(50);
        panelRedondeado6.setLayout(new java.awt.BorderLayout());

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Paciente 2");
        jLabel5.setPreferredSize(new java.awt.Dimension(34, 30));
        panelRedondeado6.add(jLabel5, java.awt.BorderLayout.PAGE_START);

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Descripción");
        jLabel6.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRedondeado6.add(jLabel6, java.awt.BorderLayout.CENTER);

        panelRedondeado4.add(panelRedondeado6, java.awt.BorderLayout.CENTER);

        jPanel9.add(panelRedondeado4);

        jPanel8.add(jPanel9, java.awt.BorderLayout.PAGE_START);

        jPanel10.setBackground(new java.awt.Color(247, 235, 251));
        jPanel10.setLayout(new java.awt.BorderLayout());

        jPanel11.setBackground(new java.awt.Color(247, 235, 251));
        jPanel11.setMinimumSize(new java.awt.Dimension(484, 120));
        jPanel11.setPreferredSize(new java.awt.Dimension(484, 120));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 15));

        panelRedondeado7.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado7.setPreferredSize(new java.awt.Dimension(400, 100));
        panelRedondeado7.setRoundBottomLeft(50);
        panelRedondeado7.setRoundBottomRight(50);
        panelRedondeado7.setRoundTopLeft(50);
        panelRedondeado7.setRoundTopRight(50);
        panelRedondeado7.setLayout(new java.awt.BorderLayout());

        panelRedondeado8.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado8.setPreferredSize(new java.awt.Dimension(150, 100));
        panelRedondeado8.setRoundBottomLeft(50);
        panelRedondeado8.setRoundTopLeft(50);
        panelRedondeado8.setLayout(new java.awt.BorderLayout());
        panelRedondeado8.add(jLabel11, java.awt.BorderLayout.CENTER);

        panelRedondeado7.add(panelRedondeado8, java.awt.BorderLayout.LINE_START);

        panelRedondeado9.setBackground(new java.awt.Color(204, 171, 216));
        panelRedondeado9.setRoundBottomRight(50);
        panelRedondeado9.setRoundTopRight(50);
        panelRedondeado9.setLayout(new java.awt.BorderLayout());

        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Paciente 3");
        jLabel7.setPreferredSize(new java.awt.Dimension(34, 30));
        panelRedondeado9.add(jLabel7, java.awt.BorderLayout.PAGE_START);

        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Descripción");
        jLabel8.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        panelRedondeado9.add(jLabel8, java.awt.BorderLayout.CENTER);

        panelRedondeado7.add(panelRedondeado9, java.awt.BorderLayout.CENTER);

        jPanel11.add(panelRedondeado7);

        jPanel10.add(jPanel11, java.awt.BorderLayout.PAGE_START);

        jPanel8.add(jPanel10, java.awt.BorderLayout.CENTER);

        jPanel6.add(jPanel8, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel6, java.awt.BorderLayout.CENTER);

        Contenedor2.add(jPanel4, java.awt.BorderLayout.CENTER);

        add(Contenedor2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Buscador;
    private javax.swing.JPanel Contenedor1;
    private javax.swing.JPanel Contenedor2;
    private javax.swing.JPanel Espacio;
    private OtrasClases.ImagenUsuario fotoUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lblAgendaDia;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblTituloGrafico;
    private OtrasClases.PanelRedondeado panelRedondeado1;
    private OtrasClases.PanelRedondeado panelRedondeado2;
    private OtrasClases.PanelRedondeado panelRedondeado3;
    private OtrasClases.PanelRedondeado panelRedondeado4;
    private OtrasClases.PanelRedondeado panelRedondeado5;
    private OtrasClases.PanelRedondeado panelRedondeado6;
    private OtrasClases.PanelRedondeado panelRedondeado7;
    private OtrasClases.PanelRedondeado panelRedondeado8;
    private OtrasClases.PanelRedondeado panelRedondeado9;
    private OtrasClases.JtextFieldPersonalizado txtBuscar;
    public static javax.swing.JTextField txtcambioTamanio;
    // End of variables declaration//GEN-END:variables
}
