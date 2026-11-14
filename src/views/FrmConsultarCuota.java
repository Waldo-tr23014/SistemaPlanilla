package views;
import controllers.PrestamoController;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmConsultarCuota extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmConsultarCuota.class.getName());
    private final PrestamoController prestamoController = new PrestamoController();
    
    public FrmConsultarCuota() {
    this(null);
}

    public FrmConsultarCuota(String idPrestamo) {
        initComponents();

        if (idPrestamo != null && !idPrestamo.trim().isEmpty()) {
            cargarCuotas(idPrestamo);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        PanelDescripción = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripción = new javax.swing.JLabel();
        PanelDatosCuotas = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableCuotas = new javax.swing.JTable();
        btnRegresarMenu = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PanelDescripción.setBackground(new java.awt.Color(23, 43, 69));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Consultar cuota");

        lblDescripción.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescripción.setForeground(new java.awt.Color(255, 255, 255));
        lblDescripción.setText("Consultoría de las cuotas y sus estados");

        javax.swing.GroupLayout PanelDescripciónLayout = new javax.swing.GroupLayout(PanelDescripción);
        PanelDescripción.setLayout(PanelDescripciónLayout);
        PanelDescripciónLayout.setHorizontalGroup(
            PanelDescripciónLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDescripciónLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelDescripciónLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescripción))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelDescripciónLayout.setVerticalGroup(
            PanelDescripciónLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDescripciónLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripción))
        );

        TableCuotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Número cuota", "Monto minimo", "Fecha de vencimiento", "Estado cuota"
            }
        ));
        jScrollPane1.setViewportView(TableCuotas);

        btnRegresarMenu.setBackground(new java.awt.Color(36, 77, 112));
        btnRegresarMenu.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegresarMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarMenu.setText("Regresar a menu");
        btnRegresarMenu.addActionListener(this::btnRegresarMenuActionPerformed);

        javax.swing.GroupLayout PanelDatosCuotasLayout = new javax.swing.GroupLayout(PanelDatosCuotas);
        PanelDatosCuotas.setLayout(PanelDatosCuotasLayout);
        PanelDatosCuotasLayout.setHorizontalGroup(
            PanelDatosCuotasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 972, Short.MAX_VALUE)
            .addGroup(PanelDatosCuotasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnRegresarMenu)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelDatosCuotasLayout.setVerticalGroup(
            PanelDatosCuotasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDatosCuotasLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRegresarMenu)
                .addContainerGap(66, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelDescripción, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(PanelDatosCuotas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PanelDescripción, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PanelDatosCuotas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegresarMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarMenuActionPerformed
        FrmConsultarprestamo regresar = new FrmConsultarprestamo();
        regresar.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarMenuActionPerformed

    private void cargarCuotas(String idPrestamo) {
    try {
        List<Object[]> cuotas = prestamoController.listarCuotas(idPrestamo);

        DefaultTableModel modelo = (DefaultTableModel) TableCuotas.getModel();
        modelo.setRowCount(0);

        for (Object[] cuota : cuotas) {
            modelo.addRow(cuota);
        }

        if (cuotas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Este préstamo no tiene cuotas registradas.");
        }

    } catch (SQLException | IllegalArgumentException | SecurityException e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new FrmConsultarCuota().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelDatosCuotas;
    private javax.swing.JPanel PanelDescripción;
    private javax.swing.JTable TableCuotas;
    private javax.swing.JButton btnRegresarMenu;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescripción;
    private javax.swing.JLabel lblTitulo;
    // End of variables declaration//GEN-END:variables
}
