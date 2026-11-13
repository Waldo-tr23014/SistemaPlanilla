/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package views;
import DAO.CapacitacionDAO;
import DAO.EmpleadoCapacitacionDAO;
import java.awt.Dimension;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import models.EmpleadoCapacitacion;
import models.Item;
/**
 *
 * @author hecto
 */
public class FrmAsignacionCapacitaciones extends javax.swing.JFrame {
    private final CapacitacionDAO capDao = new CapacitacionDAO();
    private final EmpleadoCapacitacionDAO dao = new EmpleadoCapacitacionDAO();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmAsignacionCapacitaciones.class.getName());

    /**
     * Creates new form FrmAsignacionCapacitaciones
     */
    public FrmAsignacionCapacitaciones() {
    initComponents();
    setLocationRelativeTo(null);
    tblEmpleados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    tblParticipantes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    cmbResultado.setModel(new DefaultComboBoxModel<>(new String[]{"En curso", "Aprobado", "Reprobado"}));

    cargarCapacitaciones();
    cmbCapacitacion.addActionListener(e -> cargarParticipantes());   // después de llenar el combo
    buscarEmpleados();
    cargarParticipantes();

    // Al elegir un participante, sus datos pasan al formulario para registrar resultados
    tblParticipantes.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) cargarFormularioDesdeParticipante();
    });
    }
    
   private void cargarCapacitaciones() {
    try {
        cmbCapacitacion.removeAllItems();
        ResultSet rs = capDao.listarCombo();
        while (rs != null && rs.next())
            cmbCapacitacion.addItem(new Item(rs.getString("id_capacitacion"),
                                             rs.getString("nombre_capacitacion")));
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage());
    }
    }
   
    private void buscarEmpleados() {
    try {
        ResultSet rs = dao.buscarEmpleados(txtBuscarEmpleado.getText().trim());
        tblEmpleados.setModel(Tablas.armar(rs,
            new String[]{"ID", "EMPLEADO"}, new String[]{"id_empleado", "nombre"}));
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage());
    }
}

private void cargarParticipantes() {
    Item cap = (Item) cmbCapacitacion.getSelectedItem();
    try {
        ResultSet rs = (cap == null) ? null : dao.listarPorCapacitacion(cap.id);
        tblParticipantes.setModel(Tablas.armar(rs,
            new String[]{"ID", "ID EMPLEADO", "EMPLEADO", "COMIENZO", "FINALIZACIÓN",
                         "CALIFICACIÓN", "RESULTADO", "OBSERVACIONES"},
            new String[]{"id_empleado_capacitacion", "id_empleado", "empleado", "fecha_comienzo",
                         "fecha_finalizacion", "calificacion", "resultado", "observaciones"}));
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage());
    }
}

private void cargarFormularioDesdeParticipante() {
    int f = tblParticipantes.getSelectedRow();
    if (f < 0) return;
    txtFechaComienzo.setText(texto(tblParticipantes.getValueAt(f, 3)));
    txtFechaFin.setText(texto(tblParticipantes.getValueAt(f, 4)));
    txtCalificacion.setText(texto(tblParticipantes.getValueAt(f, 5)));
    Object res = tblParticipantes.getValueAt(f, 6);
    if (res != null) cmbResultado.setSelectedItem(res.toString());
    txtObservaciones.setText(texto(tblParticipantes.getValueAt(f, 7)));
}

private String texto(Object o) { return o == null ? "" : o.toString(); }

private LocalDate parseFecha(String t) {
    t = t.trim();
    return t.isEmpty() ? null : LocalDate.parse(t);
}

private EmpleadoCapacitacion leerFormulario(String idAsignacion) {
    EmpleadoCapacitacion ec = new EmpleadoCapacitacion();
    ec.setIdEmpleadoCapacitacion(idAsignacion);
    ec.setFechaComienzo(parseFecha(txtFechaComienzo.getText()));
    ec.setFechaFinalizacion(parseFecha(txtFechaFin.getText()));
    String cal = txtCalificacion.getText().trim();
    ec.setCalificacion(cal.isEmpty() ? null : new BigDecimal(cal));
    ec.setResultado((String) cmbResultado.getSelectedItem());
    ec.setObservaciones(txtObservaciones.getText().trim());
    return ec;
}

    private void limpiarFormulario() {
    txtFechaComienzo.setText("");
    txtFechaFin.setText("");
    txtCalificacion.setText("");
    txtObservaciones.setText("");
    cmbResultado.setSelectedIndex(0);
    tblParticipantes.clearSelection();
    }
   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlAcciones1 = new javax.swing.JPanel();
        btnAsignar = new javax.swing.JButton();
        btnGuardarResultados = new javax.swing.JButton();
        btnHistorial = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        lblObs = new javax.swing.JLabel();
        txtObservaciones = new javax.swing.JTextField();
        btnVolver = new javax.swing.JButton();
        pnlTabla1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblParticipantes = new javax.swing.JTable();
        tblEmpleados = new javax.swing.JTable();
        lblComienzo = new javax.swing.JLabel();
        lblCalificacion = new javax.swing.JLabel();
        lblFin = new javax.swing.JLabel();
        lblResultado = new javax.swing.JLabel();
        txtFechaComienzo = new javax.swing.JTextField();
        txtCalificacion = new javax.swing.JTextField();
        txtFechaFin = new javax.swing.JTextField();
        cmbResultado = new javax.swing.JComboBox<>();
        pnlBusqueda1 = new javax.swing.JPanel();
        lblBuscar1 = new javax.swing.JLabel();
        cmbCapacitacion = new javax.swing.JComboBox<>();
        pnlEncabezado1 = new javax.swing.JPanel();
        lblTitulo1 = new javax.swing.JLabel();
        lblDescripcion1 = new javax.swing.JLabel();
        btnBuscarEmpleado = new javax.swing.JButton();
        txtBuscarEmpleado = new javax.swing.JTextField();
        lblCapacitacion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        pnlAcciones1.setBackground(new java.awt.Color(242, 245, 249));
        pnlAcciones1.setPreferredSize(new java.awt.Dimension(1000, 100));

        btnAsignar.setBackground(new java.awt.Color(36, 77, 112));
        btnAsignar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAsignar.setForeground(new java.awt.Color(255, 255, 255));
        btnAsignar.setText("ASIGNAR EMPLEADO");
        btnAsignar.setBorderPainted(false);
        btnAsignar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAsignar.setFocusable(false);
        btnAsignar.addActionListener(this::btnAsignarActionPerformed);

        btnGuardarResultados.setBackground(new java.awt.Color(36, 77, 112));
        btnGuardarResultados.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGuardarResultados.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarResultados.setText("GUARDAR RESULTADOS");
        btnGuardarResultados.setBorderPainted(false);
        btnGuardarResultados.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnGuardarResultados.setFocusPainted(false);
        btnGuardarResultados.addActionListener(this::btnGuardarResultadosActionPerformed);

        btnHistorial.setBackground(new java.awt.Color(36, 77, 112));
        btnHistorial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnHistorial.setForeground(new java.awt.Color(255, 255, 255));
        btnHistorial.setText("HISTORIAL DEL EMPLEADO");
        btnHistorial.setBorderPainted(false);
        btnHistorial.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnHistorial.setFocusPainted(false);
        btnHistorial.addActionListener(this::btnHistorialActionPerformed);

        btnLimpiar.setBackground(new java.awt.Color(36, 77, 112));
        btnLimpiar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.setBorderPainted(false);
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        lblObs.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblObs.setForeground(new java.awt.Color(51, 65, 85));
        lblObs.setText("Observaciones");

        txtObservaciones.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        btnVolver.setBackground(new java.awt.Color(36, 77, 112));
        btnVolver.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("VOLVER");
        btnVolver.setBorderPainted(false);
        btnVolver.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnVolver.setFocusPainted(false);
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout pnlAcciones1Layout = new javax.swing.GroupLayout(pnlAcciones1);
        pnlAcciones1.setLayout(pnlAcciones1Layout);
        pnlAcciones1Layout.setHorizontalGroup(
            pnlAcciones1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAcciones1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(pnlAcciones1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtObservaciones, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlAcciones1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblObs)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlAcciones1Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(btnAsignar)
                .addGap(46, 46, 46)
                .addComponent(btnGuardarResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(btnHistorial)
                .addGap(32, 32, 32)
                .addComponent(btnLimpiar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 161, Short.MAX_VALUE)
                .addComponent(btnVolver)
                .addGap(15, 15, 15))
        );
        pnlAcciones1Layout.setVerticalGroup(
            pnlAcciones1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAcciones1Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(lblObs)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtObservaciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlAcciones1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAsignar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardarResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAcciones1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pnlTabla1.setBackground(new java.awt.Color(242, 245, 249));
        pnlTabla1.setPreferredSize(new java.awt.Dimension(1000, 350));

        tblParticipantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID CONTRATO", "EMPLEADO", "TIPO DE CONTRATO", "FECHA INICIO", "FECHA FINALIZACION", "ESTADO"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblParticipantes);

        tblEmpleados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID CONTRATO", "EMPLEADO", "TIPO DE CONTRATO", "FECHA INICIO", "FECHA FINALIZACION", "ESTADO"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });

        lblComienzo.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblComienzo.setForeground(new java.awt.Color(51, 65, 85));
        lblComienzo.setText("Comienzo * (aaaa-MM-dd)");

        lblCalificacion.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblCalificacion.setForeground(new java.awt.Color(51, 65, 85));
        lblCalificacion.setText("Calificación (0 a 10)");

        lblFin.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblFin.setForeground(new java.awt.Color(51, 65, 85));
        lblFin.setText("Finalización (aaaa-MM-dd)");

        lblResultado.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblResultado.setForeground(new java.awt.Color(51, 65, 85));
        lblResultado.setText("Resultado");

        txtFechaComienzo.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        txtCalificacion.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        txtFechaFin.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        javax.swing.GroupLayout pnlTabla1Layout = new javax.swing.GroupLayout(pnlTabla1);
        pnlTabla1.setLayout(pnlTabla1Layout);
        pnlTabla1Layout.setHorizontalGroup(
            pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabla1Layout.createSequentialGroup()
                .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTabla1Layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(tblEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 762, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlTabla1Layout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblComienzo)
                            .addComponent(lblCalificacion)
                            .addComponent(txtFechaComienzo, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCalificacion, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlTabla1Layout.createSequentialGroup()
                                .addGap(377, 377, 377)
                                .addComponent(lblResultado))
                            .addGroup(pnlTabla1Layout.createSequentialGroup()
                                .addGap(329, 329, 329)
                                .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbResultado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblFin))))))
                .addContainerGap(138, Short.MAX_VALUE))
        );
        pnlTabla1Layout.setVerticalGroup(
            pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTabla1Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(tblEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblComienzo)
                    .addComponent(lblFin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtFechaComienzo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCalificacion)
                    .addComponent(lblResultado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlTabla1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCalificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbResultado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pnlBusqueda1.setBackground(new java.awt.Color(242, 245, 249));
        pnlBusqueda1.setPreferredSize(new java.awt.Dimension(1000, 75));

        lblBuscar1.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblBuscar1.setForeground(new java.awt.Color(51, 65, 85));
        lblBuscar1.setText("Buscar Empleado");

        javax.swing.GroupLayout pnlBusqueda1Layout = new javax.swing.GroupLayout(pnlBusqueda1);
        pnlBusqueda1.setLayout(pnlBusqueda1Layout);
        pnlBusqueda1Layout.setHorizontalGroup(
            pnlBusqueda1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBusqueda1Layout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(cmbCapacitacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 293, Short.MAX_VALUE)
                .addComponent(lblBuscar1)
                .addGap(419, 419, 419))
        );
        pnlBusqueda1Layout.setVerticalGroup(
            pnlBusqueda1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBusqueda1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnlBusqueda1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(cmbCapacitacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBuscar1))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        pnlEncabezado1.setBackground(new java.awt.Color(23, 43, 69));
        pnlEncabezado1.setPreferredSize(new java.awt.Dimension(1000, 85));

        lblTitulo1.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo1.setText("Asignación de capacitaciones");

        lblDescripcion1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblDescripcion1.setForeground(new java.awt.Color(217, 225, 234));
        lblDescripcion1.setText("Asigna empleados a una capacitación y registra sus resultados.");

        javax.swing.GroupLayout pnlEncabezado1Layout = new javax.swing.GroupLayout(pnlEncabezado1);
        pnlEncabezado1.setLayout(pnlEncabezado1Layout);
        pnlEncabezado1Layout.setHorizontalGroup(
            pnlEncabezado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezado1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlEncabezado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblDescripcion1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTitulo1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(663, Short.MAX_VALUE))
        );
        pnlEncabezado1Layout.setVerticalGroup(
            pnlEncabezado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezado1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDescripcion1)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        btnBuscarEmpleado.setBackground(new java.awt.Color(36, 77, 112));
        btnBuscarEmpleado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscarEmpleado.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarEmpleado.setText("BUSCAR");
        btnBuscarEmpleado.setBorderPainted(false);
        btnBuscarEmpleado.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnBuscarEmpleado.setFocusable(false);
        btnBuscarEmpleado.addActionListener(this::btnBuscarEmpleadoActionPerformed);

        txtBuscarEmpleado.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        txtBuscarEmpleado.addActionListener(this::txtBuscarEmpleadoActionPerformed);

        lblCapacitacion.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblCapacitacion.setForeground(new java.awt.Color(51, 65, 85));
        lblCapacitacion.setText("Capacitación:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblCapacitacion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtBuscarEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBuscarEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(124, 124, 124))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlAcciones1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlTabla1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 12, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(pnlEncabezado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pnlBusqueda1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscarEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBuscarEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCapacitacion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlTabla1, javax.swing.GroupLayout.PREFERRED_SIZE, 413, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlAcciones1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 12, Short.MAX_VALUE)
                    .addComponent(pnlEncabezado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(pnlBusqueda1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 496, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAsignarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarActionPerformed
        Item cap = (Item) cmbCapacitacion.getSelectedItem();
int fila = tblEmpleados.getSelectedRow();
if (cap == null || fila < 0) {
    JOptionPane.showMessageDialog(this, "Seleccione una capacitación y un empleado.");
    return;
}
try {
    EmpleadoCapacitacion ec = leerFormulario(null);
    ec.setIdCapacitacion(cap.id);
    ec.setIdEmpleado(tblEmpleados.getValueAt(fila, 0).toString());

    if (dao.asignar(ec)) {
        limpiarFormulario();
        cargarParticipantes();
    } else {
        JOptionPane.showMessageDialog(this, dao.getUltimoError());
    }
} catch (DateTimeParseException | NumberFormatException ex) {
    JOptionPane.showMessageDialog(this,
        "Revise los datos: fechas en formato aaaa-MM-dd y calificación numérica.");
}
    }//GEN-LAST:event_btnAsignarActionPerformed

    private void btnGuardarResultadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarResultadosActionPerformed
        int fila = tblParticipantes.getSelectedRow();
if (fila < 0) {
    JOptionPane.showMessageDialog(this, "Seleccione un participante de la tabla derecha.");
    return;
}
try {
    String idAsignacion = tblParticipantes.getValueAt(fila, 0).toString();
    if (dao.actualizar(leerFormulario(idAsignacion))) {
        limpiarFormulario();
        cargarParticipantes();
    } else {
        JOptionPane.showMessageDialog(this, dao.getUltimoError());
    }
} catch (DateTimeParseException | NumberFormatException ex) {
    JOptionPane.showMessageDialog(this,
        "Revise los datos: fechas en formato aaaa-MM-dd y calificación numérica.");
}
    }//GEN-LAST:event_btnGuardarResultadosActionPerformed

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
String idEmpleado = null;
int f = tblEmpleados.getSelectedRow();
if (f >= 0) idEmpleado = tblEmpleados.getValueAt(f, 0).toString();
else {
    f = tblParticipantes.getSelectedRow();
    if (f >= 0) idEmpleado = tblParticipantes.getValueAt(f, 1).toString();
}
if (idEmpleado == null) {
    JOptionPane.showMessageDialog(this, "Seleccione un empleado o un participante.");
    return;
}
try {
    ResultSet rs = dao.historial(idEmpleado);
    JTable t = new JTable(Tablas.armar(rs,
        new String[]{"CAPACITACIÓN", "INSTITUCIÓN", "DURACIÓN (MESES)", "COMIENZO",
                     "FINALIZACIÓN", "CALIFICACIÓN", "RESULTADO"},
        new String[]{"nombre_capacitacion", "institucion", "duracion", "fecha_comienzo",
                     "fecha_finalizacion", "calificacion", "resultado"}));
    JScrollPane sp = new JScrollPane(t);
    sp.setPreferredSize(new Dimension(750, 220));
    JOptionPane.showMessageDialog(this, sp, "Historial de capacitaciones del empleado",
        JOptionPane.PLAIN_MESSAGE);
} catch (Exception ex) {
    JOptionPane.showMessageDialog(this, ex.getMessage());
}
        
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnBuscarEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarEmpleadoActionPerformed
        buscarEmpleados();

    }//GEN-LAST:event_btnBuscarEmpleadoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void txtBuscarEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarEmpleadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarEmpleadoActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        FrmCapacitaciones frm = new FrmCapacitaciones();
        frm.setLocationRelativeTo(null);   
        frm.setVisible(true);
        this.dispose(); 
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> new FrmAsignacionCapacitaciones().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAsignar;
    private javax.swing.JButton btnBuscarEmpleado;
    private javax.swing.JButton btnGuardarResultados;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<models.Item> cmbCapacitacion;
    private javax.swing.JComboBox<String> cmbResultado;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBuscar1;
    private javax.swing.JLabel lblCalificacion;
    private javax.swing.JLabel lblCapacitacion;
    private javax.swing.JLabel lblComienzo;
    private javax.swing.JLabel lblDescripcion1;
    private javax.swing.JLabel lblFin;
    private javax.swing.JLabel lblObs;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JLabel lblTitulo1;
    private javax.swing.JPanel pnlAcciones1;
    private javax.swing.JPanel pnlBusqueda1;
    private javax.swing.JPanel pnlEncabezado1;
    private javax.swing.JPanel pnlTabla1;
    private javax.swing.JTable tblEmpleados;
    private javax.swing.JTable tblParticipantes;
    private javax.swing.JTextField txtBuscarEmpleado;
    private javax.swing.JTextField txtCalificacion;
    private javax.swing.JTextField txtFechaComienzo;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JTextField txtObservaciones;
    // End of variables declaration//GEN-END:variables
}
