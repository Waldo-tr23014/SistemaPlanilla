package views;
import controllers.AnticipoController;
import java.sql.SQLException;
import java.util.List;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmConsultoriadeAnticipos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmConsultoriadeAnticipos.class.getName());
    
    private final AnticipoController anticipoController = new AnticipoController();
 
    public FrmConsultoriadeAnticipos() {
        initComponents();
        configurarTabla();
    }
    
    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Monto anticipo", "Fecha de solicitud", "Estado"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3;
            }
        };

        tableConsultoriaAnticipos.setModel(modelo);

        JComboBox<String> estados = new JComboBox<>(
            new String[]{"Aprobado", "Denegado", "Rechazado"}
        );

        tableConsultoriaAnticipos.getColumnModel()
            .getColumn(3)
            .setCellEditor(new DefaultCellEditor(estados));
    }
    
    private void cargarAnticipos() {
        String dui = txtDuiEmpleado.getText().trim();
        String nombre = txtNombreEmpleado.getText().trim();

        try {
            List<Object[]> anticipos = anticipoController.consultarAnticipos(dui, nombre);

            DefaultTableModel modelo = (DefaultTableModel) tableConsultoriaAnticipos.getModel();
            modelo.setRowCount(0);

            for (Object[] anticipo : anticipos) {
                modelo.addRow(anticipo);
            }

            if (anticipos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El empleado no tiene anticipos registrados.");
            }

        } catch (SQLException | IllegalArgumentException | SecurityException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelConsultoríaAnticipo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripciónAnticipo = new javax.swing.JLabel();
        panelDatosAnticipos = new javax.swing.JPanel();
        lblEmpleadoAnticipo = new javax.swing.JLabel();
        lblDui = new javax.swing.JLabel();
        txtNombreEmpleado = new javax.swing.JTextField();
        txtDuiEmpleado = new javax.swing.JTextField();
        btnBuscarAnticipo = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableConsultoriaAnticipos = new javax.swing.JTable();
        btnGuardarCambioAnticipo = new javax.swing.JButton();
        btnRegresarMenuAnticipo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        PanelConsultoríaAnticipo.setBackground(new java.awt.Color(23, 43, 69));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Consultoría y revisión de anticipos");

        lblDescripciónAnticipo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescripciónAnticipo.setForeground(new java.awt.Color(255, 255, 255));
        lblDescripciónAnticipo.setText("Revisión de anticipos por empleado");

        javax.swing.GroupLayout PanelConsultoríaAnticipoLayout = new javax.swing.GroupLayout(PanelConsultoríaAnticipo);
        PanelConsultoríaAnticipo.setLayout(PanelConsultoríaAnticipoLayout);
        PanelConsultoríaAnticipoLayout.setHorizontalGroup(
            PanelConsultoríaAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelConsultoríaAnticipoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelConsultoríaAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescripciónAnticipo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelConsultoríaAnticipoLayout.setVerticalGroup(
            PanelConsultoríaAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelConsultoríaAnticipoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripciónAnticipo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblEmpleadoAnticipo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblEmpleadoAnticipo.setForeground(new java.awt.Color(51, 65, 85));
        lblEmpleadoAnticipo.setText("Nombre del empleado:");

        lblDui.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDui.setForeground(new java.awt.Color(51, 65, 85));
        lblDui.setText("Dui:");

        btnBuscarAnticipo.setBackground(new java.awt.Color(36, 77, 112));
        btnBuscarAnticipo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBuscarAnticipo.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarAnticipo.setText("Buscar");
        btnBuscarAnticipo.addActionListener(this::btnBuscarAnticipoActionPerformed);

        tableConsultoriaAnticipos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Monto anticipo", "Fecha de solicitud", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tableConsultoriaAnticipos);

        btnGuardarCambioAnticipo.setBackground(new java.awt.Color(36, 77, 112));
        btnGuardarCambioAnticipo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGuardarCambioAnticipo.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCambioAnticipo.setText("Guardar cambios");
        btnGuardarCambioAnticipo.setToolTipText("");
        btnGuardarCambioAnticipo.addActionListener(this::btnGuardarCambioAnticipoActionPerformed);

        btnRegresarMenuAnticipo.setBackground(new java.awt.Color(36, 77, 112));
        btnRegresarMenuAnticipo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegresarMenuAnticipo.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarMenuAnticipo.setText("Regresar al menu");
        btnRegresarMenuAnticipo.addActionListener(this::btnRegresarMenuAnticipoActionPerformed);

        javax.swing.GroupLayout panelDatosAnticiposLayout = new javax.swing.GroupLayout(panelDatosAnticipos);
        panelDatosAnticipos.setLayout(panelDatosAnticiposLayout);
        panelDatosAnticiposLayout.setHorizontalGroup(
            panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDatosAnticiposLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDatosAnticiposLayout.createSequentialGroup()
                        .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEmpleadoAnticipo)
                            .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDui)
                            .addComponent(txtDuiEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelDatosAnticiposLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnBuscarAnticipo)
                            .addComponent(btnGuardarCambioAnticipo)
                            .addComponent(btnRegresarMenuAnticipo))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelDatosAnticiposLayout.setVerticalGroup(
            panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDatosAnticiposLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmpleadoAnticipo)
                    .addComponent(lblDui))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDuiEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelDatosAnticiposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDatosAnticiposLayout.createSequentialGroup()
                        .addComponent(btnBuscarAnticipo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnGuardarCambioAnticipo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRegresarMenuAnticipo))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelConsultoríaAnticipo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelDatosAnticipos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PanelConsultoríaAnticipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDatosAnticipos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegresarMenuAnticipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarMenuAnticipoActionPerformed
        FrmRegistrarAnticipo regresar = new FrmRegistrarAnticipo();
        regresar.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarMenuAnticipoActionPerformed

    private void btnBuscarAnticipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarAnticipoActionPerformed
        cargarAnticipos();
    }//GEN-LAST:event_btnBuscarAnticipoActionPerformed

    private void btnGuardarCambioAnticipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCambioAnticipoActionPerformed
        int filaSeleccionada = tableConsultoriaAnticipos.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un anticipo de la tabla.");
            return;
        }

        if (tableConsultoriaAnticipos.isEditing()) {
            tableConsultoriaAnticipos.getCellEditor().stopCellEditing();
        }

        int filaModelo = tableConsultoriaAnticipos.convertRowIndexToModel(filaSeleccionada);
        DefaultTableModel modelo = (DefaultTableModel) tableConsultoriaAnticipos.getModel();

        String idAnticipo = modelo.getValueAt(filaModelo, 0).toString();
        String estado = modelo.getValueAt(filaModelo, 3).toString();

        try {
            anticipoController.modificarAnticipo(idAnticipo, estado);
            JOptionPane.showMessageDialog(this, "El estado del anticipo se actualizó correctamente.");
            cargarAnticipos();
        } catch (SQLException | IllegalArgumentException | SecurityException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarCambioAnticipoActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new FrmConsultoriadeAnticipos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelConsultoríaAnticipo;
    private javax.swing.JButton btnBuscarAnticipo;
    private javax.swing.JButton btnGuardarCambioAnticipo;
    private javax.swing.JButton btnRegresarMenuAnticipo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescripciónAnticipo;
    private javax.swing.JLabel lblDui;
    private javax.swing.JLabel lblEmpleadoAnticipo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelDatosAnticipos;
    private javax.swing.JTable tableConsultoriaAnticipos;
    private javax.swing.JTextField txtDuiEmpleado;
    private javax.swing.JTextField txtNombreEmpleado;
    // End of variables declaration//GEN-END:variables
}
