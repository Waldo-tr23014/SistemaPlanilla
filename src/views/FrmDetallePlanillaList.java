/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package views;

import recursos.PanelRedondeado;
// Controllers
import controllers.DetallePlanillaController;
import controllers.PlanillaController;
// Models
import models.Planilla;
// Java IO
import java.io.File;
import java.io.IOException;
import java.io.BufferedWriter;
// Java NIO
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
// Java SQL
import java.sql.SQLException;
// Java Time
import java.time.format.DateTimeFormatter;
// Java Util
import java.util.Locale;
// Java Swing
import javax.swing.JTable;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author waldi
 */
public class FrmDetallePlanillaList extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDetallePlanillaList.class.getName());
    private final DetallePlanillaController controller = new DetallePlanillaController();
    private final PlanillaController planillaController = new PlanillaController();
    private final DetallePlanillaController detalleController = new DetallePlanillaController();

    /**
     * Creates new form FrmDetallePlanillaList
     */
    public FrmDetallePlanillaList() {
        initComponents();
        try {

            // Cargar todos los detalles de todas las planillas
            controller.cargarDetalles(tabladetalle);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al cargar los detalles de planilla:\n"
                    + e.getMessage(),
                "Error de SQL Server",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    public FrmDetallePlanillaList(String idPlanilla) {
        initComponents();

        // Colocar el ID recibido en el JTextField
        idplanillatxt.setText(idPlanilla);

        // Buscar automáticamente la planilla
        buscarPlanilla();
    }
    
    
    private void buscarPlanilla() {

        String idPlanilla = idplanillatxt.getText().trim();

        if (idPlanilla.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Debe ingresar un ID de planilla."
            );
            return;
        }

        try {

            // 1. Buscar los datos generales
            Planilla planilla =
                planillaController.buscarPlanillaPorId(idPlanilla);

            if (planilla == null) {

                limpiarDatosPlanilla();

                JOptionPane.showMessageDialog(
                    this,
                    "No se encontró la planilla: " + idPlanilla
                );
                return;
            }

            // 2. Cargar los detalles de esa planilla
            detalleController.cargarDetalles(
                tabladetalle,
                planilla.getId_planilla()
            );

            // 3. Formatear fechas
            DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

            // 4. Completar los JTextField
            periodotxt.setText(planilla.getPeriodo());

            finiciotxt.setText(
                planilla.getFecha_inicio().format(formato)
            );

            ffintxt.setText(
                planilla.getFecha_fin().format(formato)
            );

            estadotxt.setText(planilla.getEstado());

            fpagotxt.setText(
                planilla.getFecha_pago() != null
                    ? planilla.getFecha_pago().format(formato)
                    : "Sin pagar"
            );

            templeadostxt.setText(
                String.valueOf(planilla.getTotal_empleados())
            );

            tplanillatxt.setText(
                String.format(
                    java.util.Locale.US,
                    "%.2f",
                    planilla.getTotal_planilla()
                )
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al consultar la planilla:\n"
                    + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    
    private void limpiarDatosPlanilla() {

        periodotxt.setText("NONE");
        finiciotxt.setText("NONE");
        ffintxt.setText("NONE");
        estadotxt.setText("NONE");
        fpagotxt.setText("NONE");
        templeadostxt.setText("NONE");
        tplanillatxt.setText("");

        // Limpiar las filas de la tabla
        javax.swing.table.DefaultTableModel modelo =
            (javax.swing.table.DefaultTableModel)
            tabladetalle.getModel();

        modelo.setRowCount(0);
    }
    
    
    private String escaparCSV(Object valor) {

        if (valor == null) {
            return "";
        }

        String texto = valor.toString();
        if (!texto.isEmpty() &&"=+-@\t\r".indexOf(texto.charAt(0)) >= 0) {
            texto = "'" + texto;
        }
        return "\"" + texto.replace("\"", "\"\"") + "\"";
    }

    private void exportarTablaCSV(
            JTable tabla,
            File archivo
    ) throws IOException {

        try (BufferedWriter escritor = Files.newBufferedWriter(
                archivo.toPath(),
                StandardCharsets.UTF_8)) {

            // BOM para compatibilidad con Excel
            escritor.write('\uFEFF');

            // 1. Exportar encabezados
            for (int col = 0; col < tabla.getColumnCount(); col++) {

                escritor.write(
                    escaparCSV(tabla.getColumnName(col))
                );

                if (col < tabla.getColumnCount() - 1) {
                    escritor.write(";");
                }
            }

            escritor.newLine();

            // 2. Exportar todas las filas visibles
            for (int fila = 0; fila < tabla.getRowCount(); fila++) {

                for (int col = 0;
                        col < tabla.getColumnCount(); col++) {

                    Object valor = tabla.getValueAt(fila, col);

                    escritor.write(escaparCSV(valor));

                    if (col < tabla.getColumnCount() - 1) {
                        escritor.write(";");
                    }
                }

                escritor.newLine();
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

        encabezadopnl = new javax.swing.JPanel();
        titulolistalbl = new javax.swing.JLabel();
        descripcionlbl = new javax.swing.JLabel();
        formulariopnl = new javax.swing.JPanel();
        planillatitulolbl = new javax.swing.JLabel();
        idlbl = new javax.swing.JLabel();
        idplanillatxt = new javax.swing.JTextField();
        estadolb = new javax.swing.JLabel();
        estadotxt = new javax.swing.JTextField();
        periodolbl = new javax.swing.JLabel();
        periodotxt = new javax.swing.JTextField();
        fpagolbl = new javax.swing.JLabel();
        fpagotxt = new javax.swing.JTextField();
        finiciolbl = new javax.swing.JLabel();
        finiciotxt = new javax.swing.JTextField();
        templeadoslbl = new javax.swing.JLabel();
        templeadostxt = new javax.swing.JTextField();
        ffinlbl = new javax.swing.JLabel();
        ffintxt = new javax.swing.JTextField();
        tplanillalbl = new javax.swing.JLabel();
        tplanillatxt = new javax.swing.JTextField();
        buscarbtn = new javax.swing.JButton();
        limpiarformbtn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabladetalle = new javax.swing.JTable();
        botonespnl = new PanelRedondeado(25);
        exportarbtn = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(1500, 800));

        encabezadopnl.setBackground(new java.awt.Color(23, 43, 69));
        encabezadopnl.setPreferredSize(new java.awt.Dimension(1360, 100));

        titulolistalbl.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        titulolistalbl.setForeground(new java.awt.Color(255, 255, 255));
        titulolistalbl.setText("Administración de Lista de Planilla");

        descripcionlbl.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        descripcionlbl.setForeground(new java.awt.Color(255, 255, 255));
        descripcionlbl.setText("Consulta todos los registros de detalle correspondiente a la planilla seleccionada");

        javax.swing.GroupLayout encabezadopnlLayout = new javax.swing.GroupLayout(encabezadopnl);
        encabezadopnl.setLayout(encabezadopnlLayout);
        encabezadopnlLayout.setHorizontalGroup(
            encabezadopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(encabezadopnlLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(encabezadopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titulolistalbl)
                    .addComponent(descripcionlbl))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        encabezadopnlLayout.setVerticalGroup(
            encabezadopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(encabezadopnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titulolistalbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(descripcionlbl)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        formulariopnl.setBackground(new java.awt.Color(204, 204, 204));

        planillatitulolbl.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        planillatitulolbl.setForeground(new java.awt.Color(51, 65, 85));
        planillatitulolbl.setText("Información de la planilla");

        idlbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        idlbl.setForeground(new java.awt.Color(0, 51, 102));
        idlbl.setText("ID Planilla:");

        estadolb.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        estadolb.setForeground(new java.awt.Color(0, 51, 102));
        estadolb.setText("Estado:");

        estadotxt.setText("NONE");
        estadotxt.setEnabled(false);

        periodolbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        periodolbl.setForeground(new java.awt.Color(0, 51, 102));
        periodolbl.setText("Periodo:");

        periodotxt.setText("NONE");
        periodotxt.setEnabled(false);

        fpagolbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        fpagolbl.setForeground(new java.awt.Color(0, 51, 102));
        fpagolbl.setText("Fecha de Pago:");

        fpagotxt.setText("NONE");
        fpagotxt.setEnabled(false);

        finiciolbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        finiciolbl.setForeground(new java.awt.Color(0, 51, 102));
        finiciolbl.setText("Fecha Inicio:");

        finiciotxt.setText("NONE");
        finiciotxt.setEnabled(false);

        templeadoslbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        templeadoslbl.setForeground(new java.awt.Color(0, 51, 102));
        templeadoslbl.setText("Total Empleados:");

        templeadostxt.setText("NONE");
        templeadostxt.setEnabled(false);

        ffinlbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        ffinlbl.setForeground(new java.awt.Color(0, 51, 102));
        ffinlbl.setText("Fecha Fin:");

        ffintxt.setText("NONE");
        ffintxt.setEnabled(false);

        tplanillalbl.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        tplanillalbl.setForeground(new java.awt.Color(0, 51, 102));
        tplanillalbl.setText("Total Planilla:");

        tplanillatxt.setText("NONE");
        tplanillatxt.setEnabled(false);

        buscarbtn.setBackground(new java.awt.Color(36, 77, 112));
        buscarbtn.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        buscarbtn.setForeground(new java.awt.Color(255, 255, 255));
        buscarbtn.setText("BUSCAR PLANILLA");
        buscarbtn.setBorderPainted(false);
        buscarbtn.addActionListener(this::buscarbtnActionPerformed);

        limpiarformbtn.setBackground(new java.awt.Color(36, 77, 112));
        limpiarformbtn.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        limpiarformbtn.setForeground(new java.awt.Color(255, 255, 255));
        limpiarformbtn.setText("LIMPIAR FORMULARIO");
        limpiarformbtn.addActionListener(this::limpiarformbtnActionPerformed);

        javax.swing.GroupLayout formulariopnlLayout = new javax.swing.GroupLayout(formulariopnl);
        formulariopnl.setLayout(formulariopnlLayout);
        formulariopnlLayout.setHorizontalGroup(
            formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formulariopnlLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(planillatitulolbl)
                    .addGroup(formulariopnlLayout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(idplanillatxt)
                            .addComponent(idlbl)
                            .addComponent(estadolb)
                            .addComponent(estadotxt, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addGap(48, 48, 48)
                        .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(periodolbl)
                            .addComponent(periodotxt)
                            .addComponent(fpagolbl)
                            .addComponent(fpagotxt, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addGap(27, 27, 27)
                        .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(finiciolbl)
                            .addComponent(finiciotxt)
                            .addComponent(templeadoslbl)
                            .addComponent(templeadostxt, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addGap(37, 37, 37)
                        .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(ffinlbl)
                            .addComponent(ffintxt, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(tplanillalbl)
                            .addComponent(tplanillatxt))
                        .addGap(69, 69, 69)
                        .addComponent(buscarbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(limpiarformbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        formulariopnlLayout.setVerticalGroup(
            formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formulariopnlLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(planillatitulolbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(idlbl)
                    .addComponent(periodolbl)
                    .addComponent(finiciolbl)
                    .addComponent(ffinlbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(idplanillatxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(periodotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(finiciotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ffintxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(limpiarformbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(estadolb)
                    .addComponent(fpagolbl)
                    .addComponent(templeadoslbl)
                    .addComponent(tplanillalbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(formulariopnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(estadotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fpagotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(templeadostxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tplanillatxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        tabladetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID EMPLEADO", "EMPLEADO", "MIN. TRABAJADOS", "SALARIO DEV.", "MIN. EXTRA", "PAGO H. EXTRA", "MIN. NOCT", "PAGO NOCT.", "BONIFICACION", "RENTA", "PRESTAMO", "ANTICIPO", "ISSS", "AFP", "INCAPACIDAD", "SALARIO NETO"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabladetalle);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1481, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        botonespnl.setBackground(new java.awt.Color(204, 204, 204));

        exportarbtn.setBackground(new java.awt.Color(36, 77, 112));
        exportarbtn.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        exportarbtn.setForeground(new java.awt.Color(255, 255, 255));
        exportarbtn.setText("EXPORTAR");
        exportarbtn.setBorderPainted(false);
        exportarbtn.addActionListener(this::exportarbtnActionPerformed);

        jButton1.setBackground(new java.awt.Color(36, 77, 112));
        jButton1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("VOLVER");
        jButton1.setBorderPainted(false);
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout botonespnlLayout = new javax.swing.GroupLayout(botonespnl);
        botonespnl.setLayout(botonespnlLayout);
        botonespnlLayout.setHorizontalGroup(
            botonespnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(botonespnlLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(exportarbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(261, Short.MAX_VALUE))
        );
        botonespnlLayout.setVerticalGroup(
            botonespnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(botonespnlLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(botonespnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(exportarbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(encabezadopnl, javax.swing.GroupLayout.DEFAULT_SIZE, 1500, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(formulariopnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(botonespnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 7, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(encabezadopnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(formulariopnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(botonespnl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buscarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarbtnActionPerformed
        // TODO add your handling code here:
        String idPlanilla = idplanillatxt.getText().trim();
        
        // 1. Validar ID
        if (idPlanilla.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Ingrese el ID de una planilla.",
                "Campo obligatorio",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {

            // 2. Buscar planilla en la BD
            Planilla planilla =
                planillaController.buscarPlanillaPorId(idPlanilla);

            // 3. Verificar si existe
            if (planilla == null) {

                limpiarDatosPlanilla();

                JOptionPane.showMessageDialog(
                    this,
                    "No se encontró la planilla: " + idPlanilla,
                    "Planilla no encontrada",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            // 4. Cargar los detalles en la tabla
            detalleController.cargarDetalles(
                tabladetalle,
                planilla.getId_planilla()
            );

            // 5. Formatear fechas
            DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

            // 6. Completar campos generales
            periodotxt.setText(
                planilla.getPeriodo()
            );

            finiciotxt.setText(
                planilla.getFecha_inicio().format(formato)
            );

            ffintxt.setText(
                planilla.getFecha_fin().format(formato)
            );

            estadotxt.setText(
                planilla.getEstado()
            );

            // Fecha de pago puede ser NULL
            if (planilla.getFecha_pago() != null) {

                fpagotxt.setText(
                    planilla.getFecha_pago().format(formato)
                );

            } else {
                fpagotxt.setText("Sin pagar");
            }

            // 7. Cantidad de empleados
            templeadostxt.setText(
                String.valueOf(
                    planilla.getTotal_empleados()
                )
            );

            // 8. Total monetario de la planilla
            tplanillatxt.setText(
                String.format(
                    java.util.Locale.US,
                    "%.2f",
                    planilla.getTotal_planilla()
                )
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al consultar la planilla:\n"
                    + e.getMessage(),
                "Error de SQL Server",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Datos incorrectos",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }//GEN-LAST:event_buscarbtnActionPerformed

    private void limpiarformbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarformbtnActionPerformed
        // TODO add your handling code here:
        // 1. Limpiar el ID de búsqueda
        idplanillatxt.setText("");

        // 2. Limpiar los datos de la planilla
        limpiarDatosPlanilla();

        // 3. Cargar nuevamente todos los detalles
        try {

            detalleController.cargarDetalles(tabladetalle);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al cargar los detalles:\n"
                    + e.getMessage(),
                "Error de SQL Server",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_limpiarformbtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        FrmPlanillas ventana = new FrmPlanillas();
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(
            javax.swing.WindowConstants.DISPOSE_ON_CLOSE
        );
        ventana.setVisible(true);
        // Cierra la ventana actual
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void exportarbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exportarbtnActionPerformed
        // TODO add your handling code here:
        // 1. Verificar que existan datos
        if (tabladetalle.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                this,
                "No hay datos para exportar.",
                "Tabla vacía",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 2. Seleccionar dónde guardar
        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Exportar detalle de planilla");

        selector.setFileFilter(
            new FileNameExtensionFilter(
                "Archivos CSV (*.csv)", "csv"
            )
        );

        selector.setSelectedFile(
            new File("DetallePlanilla.csv")
        );

        int resultado = selector.showSaveDialog(this);

        if (resultado != JFileChooser.APPROVE_OPTION) {
            return;
        }

        // 3. Obtener archivo seleccionado
        File archivo = selector.getSelectedFile();

        if (!archivo.getName()
                .toLowerCase(Locale.ROOT)
                .endsWith(".csv")) {

            archivo = new File(
                archivo.getAbsolutePath() + ".csv"
            );
        }

        // 4. Verificar si existe
        if (archivo.exists()) {

            int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "El archivo ya existe.\n"
                + "¿Desea reemplazarlo?",
                "Confirmar sobrescritura",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }
        }

        // 5. Exportar
        try {

            exportarTablaCSV(tabladetalle, archivo);

            JOptionPane.showMessageDialog(
                this,
                "Archivo CSV exportado correctamente.\n\n"
                + archivo.getAbsolutePath(),
                "Exportación exitosa",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al exportar el archivo:\n"
                + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_exportarbtnActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmDetallePlanillaList().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel botonespnl;
    private javax.swing.JButton buscarbtn;
    private javax.swing.JLabel descripcionlbl;
    private javax.swing.JPanel encabezadopnl;
    private javax.swing.JLabel estadolb;
    private javax.swing.JTextField estadotxt;
    private javax.swing.JButton exportarbtn;
    private javax.swing.JLabel ffinlbl;
    private javax.swing.JTextField ffintxt;
    private javax.swing.JLabel finiciolbl;
    private javax.swing.JTextField finiciotxt;
    private javax.swing.JPanel formulariopnl;
    private javax.swing.JLabel fpagolbl;
    private javax.swing.JTextField fpagotxt;
    private javax.swing.JLabel idlbl;
    private javax.swing.JTextField idplanillatxt;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton limpiarformbtn;
    private javax.swing.JLabel periodolbl;
    private javax.swing.JTextField periodotxt;
    private javax.swing.JLabel planillatitulolbl;
    private javax.swing.JTable tabladetalle;
    private javax.swing.JLabel templeadoslbl;
    private javax.swing.JTextField templeadostxt;
    private javax.swing.JLabel titulolistalbl;
    private javax.swing.JLabel tplanillalbl;
    private javax.swing.JTextField tplanillatxt;
    // End of variables declaration//GEN-END:variables
}
