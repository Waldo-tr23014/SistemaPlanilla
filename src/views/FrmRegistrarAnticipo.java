package views;
import controllers.AnticipoController;
import java.math.BigDecimal;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class FrmRegistrarAnticipo extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmRegistrarAnticipo.class.getName());
    private final AnticipoController anticipoController = new AnticipoController();

    public FrmRegistrarAnticipo() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelRegistroAnticipo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        PanelDatosRegistroAnticipo = new javax.swing.JPanel();
        lblmonto = new javax.swing.JLabel();
        lblEmpleadoNombre = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        txtNombreEmpleado = new javax.swing.JTextField();
        lblDui = new javax.swing.JLabel();
        txtlDUi = new javax.swing.JTextField();
        btnSolicitud = new javax.swing.JButton();
        btnRegresarAmenu = new javax.swing.JButton();
        btnConsultarAnticipo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        panelRegistroAnticipo.setBackground(new java.awt.Color(23, 43, 69));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Registro de anticipos");

        lblDescripcion.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        lblDescripcion.setText("Registro de anticipos para empleados");

        javax.swing.GroupLayout panelRegistroAnticipoLayout = new javax.swing.GroupLayout(panelRegistroAnticipo);
        panelRegistroAnticipo.setLayout(panelRegistroAnticipoLayout);
        panelRegistroAnticipoLayout.setHorizontalGroup(
            panelRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRegistroAnticipoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescripcion))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelRegistroAnticipoLayout.setVerticalGroup(
            panelRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRegistroAnticipoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripcion)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        lblmonto.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblmonto.setForeground(new java.awt.Color(51, 65, 85));
        lblmonto.setText("Monto anticipo:");

        lblEmpleadoNombre.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblEmpleadoNombre.setForeground(new java.awt.Color(51, 65, 85));
        lblEmpleadoNombre.setText("Nombre del empleado: ");

        lblDui.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDui.setForeground(new java.awt.Color(51, 65, 85));
        lblDui.setText("Dui:");

        btnSolicitud.setBackground(new java.awt.Color(36, 77, 112));
        btnSolicitud.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSolicitud.setForeground(new java.awt.Color(255, 255, 255));
        btnSolicitud.setText("Enviar solicitud");
        btnSolicitud.setToolTipText("");
        btnSolicitud.addActionListener(this::btnSolicitudActionPerformed);

        btnRegresarAmenu.setBackground(new java.awt.Color(36, 77, 112));
        btnRegresarAmenu.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegresarAmenu.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarAmenu.setText("Regresar al menu");
        btnRegresarAmenu.addActionListener(this::btnRegresarAmenuActionPerformed);

        btnConsultarAnticipo.setBackground(new java.awt.Color(36, 77, 112));
        btnConsultarAnticipo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnConsultarAnticipo.setForeground(new java.awt.Color(255, 255, 255));
        btnConsultarAnticipo.setText("Consultar anticipos");
        btnConsultarAnticipo.addActionListener(this::btnConsultarAnticipoActionPerformed);

        javax.swing.GroupLayout PanelDatosRegistroAnticipoLayout = new javax.swing.GroupLayout(PanelDatosRegistroAnticipo);
        PanelDatosRegistroAnticipo.setLayout(PanelDatosRegistroAnticipoLayout);
        PanelDatosRegistroAnticipoLayout.setHorizontalGroup(
            PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDatosRegistroAnticipoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelDatosRegistroAnticipoLayout.createSequentialGroup()
                        .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblmonto, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMonto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblEmpleadoNombre))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtlDUi, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblDui))
                        .addGap(119, 119, 119))
                    .addGroup(PanelDatosRegistroAnticipoLayout.createSequentialGroup()
                        .addComponent(btnSolicitud)
                        .addGap(18, 18, 18)
                        .addComponent(btnConsultarAnticipo)
                        .addGap(18, 18, 18)
                        .addComponent(btnRegresarAmenu)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        PanelDatosRegistroAnticipoLayout.setVerticalGroup(
            PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelDatosRegistroAnticipoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblmonto)
                    .addComponent(lblEmpleadoNombre)
                    .addComponent(lblDui))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtlDUi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PanelDatosRegistroAnticipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSolicitud)
                    .addComponent(btnConsultarAnticipo)
                    .addComponent(btnRegresarAmenu))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelRegistroAnticipo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(PanelDatosRegistroAnticipo, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelRegistroAnticipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PanelDatosRegistroAnticipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarAnticipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarAnticipoActionPerformed
        FrmConsultoriadeAnticipos consultarAnticipos = new FrmConsultoriadeAnticipos();
        consultarAnticipos.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnConsultarAnticipoActionPerformed

    private void btnRegresarAmenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarAmenuActionPerformed
        FrmPrincipal principal = new FrmPrincipal();
        principal.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarAmenuActionPerformed

    private void btnSolicitudActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSolicitudActionPerformed
        try {
            String dui = txtlDUi.getText().trim();
            String nombre = txtNombreEmpleado.getText().trim();
            String montoTexto = txtMonto.getText().trim();

            if (montoTexto.isEmpty()) {
                throw new IllegalArgumentException("El monto es obligatorio.");
            }

            BigDecimal monto = new BigDecimal(montoTexto);

            anticipoController.registrarAnticipo(dui, nombre, monto);

            JOptionPane.showMessageDialog(this, "La solicitud de anticipo se registró correctamente.");

            txtMonto.setText("");
            txtNombreEmpleado.setText("");
            txtlDUi.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un monto válido.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException | IllegalArgumentException | SecurityException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSolicitudActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new FrmRegistrarAnticipo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelDatosRegistroAnticipo;
    private javax.swing.JButton btnConsultarAnticipo;
    private javax.swing.JButton btnRegresarAmenu;
    private javax.swing.JButton btnSolicitud;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDui;
    private javax.swing.JLabel lblEmpleadoNombre;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblmonto;
    private javax.swing.JPanel panelRegistroAnticipo;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtNombreEmpleado;
    private javax.swing.JTextField txtlDUi;
    // End of variables declaration//GEN-END:variables
}
