package views;
import controllers.PrestamoController;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
public class FrmConsultarprestamo extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmConsultarprestamo.class.getName());
    private final PrestamoController prestamoController = new PrestamoController();
    public FrmConsultarprestamo() {
        initComponents();
        tablaPrestamos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        actualizarTablaPrestamos();
    }
    
    //listar
    public void cargarPrestamos(
            JTable tabla,
            String dui,
            String nombre,
            String estado
    ) throws SQLException {
        PrestamoController prestacont = new PrestamoController();
        // 1. Consultar préstamos
        List<Object[]> lista = prestacont.listarPrestamos(dui, nombre, estado);

        // 2. Obtener el modelo existente
        DefaultTableModel modelo =
            (DefaultTableModel) tabla.getModel();

        // 3. Validar las columnas
        if (modelo.getColumnCount() != 9) {
            throw new IllegalStateException(
                "La tabla de préstamos debe tener 9 columnas."
            );
        }

        // 4. Limpiar registros anteriores
        modelo.setRowCount(0);

        // 5. Agregar los préstamos
        for (Object[] prestamo : lista) {
            modelo.addRow(prestamo);
        }
    }
    
    
    private void actualizarTablaPrestamos() {

        try {

            String nombre =
                txtNombreEmpleado.getText().trim();

            String dui =
                duitxt.getText().trim();

            Object seleccion =
                cbbEstados.getSelectedItem();

            String estado = seleccion == null
                    ? "Todos"
                    : seleccion.toString();

            prestamoController.cargarPrestamos(
                tablaPrestamos,
                dui,
                nombre,
                estado
            );

        } catch (SecurityException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Acceso denegado",
                JOptionPane.WARNING_MESSAGE
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al consultar los préstamos:\n"
                    + e.getMessage(),
                "Error SQL Server",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        PanelTitulo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripción = new javax.swing.JLabel();
        PanelDatos = new javax.swing.JPanel();
        lblNombreEmpleado = new javax.swing.JLabel();
        txtNombreEmpleado = new javax.swing.JTextField();
        lblEstadoPrestamo = new javax.swing.JLabel();
        cbbEstados = new javax.swing.JComboBox<>();
        btnBuscarPrestamo = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPrestamos = new javax.swing.JTable();
        btnRegresar = new javax.swing.JButton();
        btnVercuotas = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        duitxt = new javax.swing.JTextField();

        jLabel3.setText("jLabel3");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 139, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        PanelTitulo.setBackground(new java.awt.Color(23, 43, 69));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Consultar prestamos");

        lblDescripción.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescripción.setForeground(new java.awt.Color(255, 255, 255));
        lblDescripción.setText("Consultoría de prestamos");

        javax.swing.GroupLayout PanelTituloLayout = new javax.swing.GroupLayout(PanelTitulo);
        PanelTitulo.setLayout(PanelTituloLayout);
        PanelTituloLayout.setHorizontalGroup(
            PanelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescripción))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelTituloLayout.setVerticalGroup(
            PanelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripción)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblNombreEmpleado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNombreEmpleado.setForeground(new java.awt.Color(51, 65, 85));
        lblNombreEmpleado.setText("Nombre del empleado:");

        lblEstadoPrestamo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblEstadoPrestamo.setForeground(new java.awt.Color(51, 65, 85));
        lblEstadoPrestamo.setText("Estado del prestamo");

        cbbEstados.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Pendiente", "Aprobado", "Rechazado", "Pagado" }));

        btnBuscarPrestamo.setBackground(new java.awt.Color(36, 77, 112));
        btnBuscarPrestamo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscarPrestamo.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarPrestamo.setText("Buscar prestamo");
        btnBuscarPrestamo.addActionListener(this::btnBuscarPrestamoActionPerformed);

        tablaPrestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Prestamo", "ID empleado", "Monto Prestado", "Numero de Cuotas", "Fecha Solicitud", "Estado", "Fecha aprobación", "Fecha desembolso", "Tasa de Interes"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablaPrestamos);

        btnRegresar.setBackground(new java.awt.Color(36, 77, 112));
        btnRegresar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setText("Regresar a menu");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        btnVercuotas.setBackground(new java.awt.Color(36, 77, 112));
        btnVercuotas.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVercuotas.setForeground(new java.awt.Color(255, 255, 255));
        btnVercuotas.setText("Ver cuotas");
        btnVercuotas.addActionListener(this::btnVercuotasActionPerformed);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 65, 85));
        jLabel2.setText("Dui:");

        javax.swing.GroupLayout PanelDatosLayout = new javax.swing.GroupLayout(PanelDatos);
        PanelDatos.setLayout(PanelDatosLayout);
        PanelDatosLayout.setHorizontalGroup(
            PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDatosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1080, Short.MAX_VALUE)
                    .addGroup(PanelDatosLayout.createSequentialGroup()
                        .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelDatosLayout.createSequentialGroup()
                                .addComponent(btnBuscarPrestamo)
                                .addGap(18, 18, 18)
                                .addComponent(btnRegresar)
                                .addGap(18, 18, 18)
                                .addComponent(btnVercuotas))
                            .addGroup(PanelDatosLayout.createSequentialGroup()
                                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNombreEmpleado)
                                    .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(29, 29, 29)
                                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(duitxt, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2))
                                .addGap(18, 18, 18)
                                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblEstadoPrestamo)
                                    .addComponent(cbbEstados, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        PanelDatosLayout.setVerticalGroup(
            PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDatosLayout.createSequentialGroup()
                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreEmpleado)
                    .addComponent(lblEstadoPrestamo)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbbEstados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(duitxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscarPrestamo)
                    .addComponent(btnRegresar)
                    .addComponent(btnVercuotas))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(PanelDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PanelTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PanelDatos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        FrmRegistrarPrestamo ventana = new FrmRegistrarPrestamo();
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(
            javax.swing.WindowConstants.DISPOSE_ON_CLOSE
        );
        ventana.setVisible(true);
        // Cierra la ventana actual
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnVercuotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVercuotasActionPerformed
        int filaSeleccionada = tablaPrestamos.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un préstamo de la tabla.");
            return;
        }

        int filaModelo = tablaPrestamos.convertRowIndexToModel(filaSeleccionada);
        String idPrestamo = tablaPrestamos.getValueAt(filaModelo, 0).toString();

        FrmConsultarCuota cuota = new FrmConsultarCuota(idPrestamo);
        cuota.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnVercuotasActionPerformed

    private void btnBuscarPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPrestamoActionPerformed
        try {
            String nombre = txtNombreEmpleado.getText().trim();
            String dui = duitxt.getText().trim();
            String estado = cbbEstados.getSelectedItem().toString();

            List<Object[]> prestamos = prestamoController.listarPrestamos(
                    dui,
                    nombre,
                    estado
            );

            DefaultTableModel modelo = (DefaultTableModel) tablaPrestamos.getModel();
            modelo.setRowCount(0);

            for (Object[] prestamo : prestamos) {
                modelo.addRow(prestamo);
            }

            if (prestamos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron préstamos.");
            }

        } catch (SQLException | IllegalArgumentException | SecurityException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarPrestamoActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new FrmConsultarprestamo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelDatos;
    private javax.swing.JPanel PanelTitulo;
    private javax.swing.JButton btnBuscarPrestamo;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnVercuotas;
    private javax.swing.JComboBox<String> cbbEstados;
    private javax.swing.JTextField duitxt;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescripción;
    private javax.swing.JLabel lblEstadoPrestamo;
    private javax.swing.JLabel lblNombreEmpleado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tablaPrestamos;
    private javax.swing.JTextField txtNombreEmpleado;
    // End of variables declaration//GEN-END:variables
}
