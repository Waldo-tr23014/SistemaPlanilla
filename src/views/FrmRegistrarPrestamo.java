package views;
import controllers.PrestamoController;
import java.math.BigDecimal;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class FrmRegistrarPrestamo extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmRegistrarPrestamo.class.getName());
    private final PrestamoController prestamoController = new PrestamoController();
    public FrmRegistrarPrestamo() {

        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        panelDatos = new javax.swing.JPanel();
        lblMontoPrestamo = new javax.swing.JLabel();
        lblFechadesolicitud = new javax.swing.JLabel();
        lblNombreEmpleado = new javax.swing.JLabel();
        lblFechaDesembolso = new javax.swing.JLabel();
        lblTasaInteres = new javax.swing.JLabel();
        txtNombreEmpleado = new javax.swing.JTextField();
        txtInteres = new javax.swing.JTextField();
        txtMonto = new javax.swing.JTextField();
        btnAprobar = new javax.swing.JButton();
        btnRegresaramenu = new javax.swing.JButton();
        btnConsultarPrestamos = new javax.swing.JButton();
        dcFechaSolicitud = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        lblDui = new javax.swing.JLabel();
        txtDui = new javax.swing.JTextField();
        cuotaslbl = new javax.swing.JLabel();
        cuotastxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(23, 43, 69));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Registrar prestamos");

        lblDescripcion.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        lblDescripcion.setText("Registro de prestamos a empleados");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescripcion))
                .addContainerGap(446, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripcion)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblMontoPrestamo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblMontoPrestamo.setForeground(new java.awt.Color(51, 65, 85));
        lblMontoPrestamo.setText("Monto prestado:");

        lblFechadesolicitud.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblFechadesolicitud.setForeground(new java.awt.Color(51, 65, 85));
        lblFechadesolicitud.setText("Fecha de solicitud:");

        lblNombreEmpleado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNombreEmpleado.setForeground(new java.awt.Color(51, 65, 85));
        lblNombreEmpleado.setText("Nombre solicitante:");

        lblFechaDesembolso.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblFechaDesembolso.setForeground(new java.awt.Color(51, 65, 85));
        lblFechaDesembolso.setText("Fecha de desembolso:");

        lblTasaInteres.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTasaInteres.setForeground(new java.awt.Color(51, 65, 85));
        lblTasaInteres.setText("Tasa de interés:");

        txtNombreEmpleado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombreEmpleadoKeyTyped(evt);
            }
        });

        btnAprobar.setBackground(new java.awt.Color(36, 77, 112));
        btnAprobar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAprobar.setForeground(new java.awt.Color(255, 255, 255));
        btnAprobar.setText("Aprobar prestamo");
        btnAprobar.addActionListener(this::btnAprobarActionPerformed);

        btnRegresaramenu.setBackground(new java.awt.Color(36, 77, 112));
        btnRegresaramenu.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegresaramenu.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresaramenu.setText("Regresar a menu");
        btnRegresaramenu.addActionListener(this::btnRegresaramenuActionPerformed);

        btnConsultarPrestamos.setBackground(new java.awt.Color(36, 77, 112));
        btnConsultarPrestamos.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnConsultarPrestamos.setForeground(new java.awt.Color(255, 255, 255));
        btnConsultarPrestamos.setText("Consultar prestamos");
        btnConsultarPrestamos.addActionListener(this::btnConsultarPrestamosActionPerformed);

        lblDui.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDui.setForeground(new java.awt.Color(51, 65, 85));
        lblDui.setText("Dui:");

        cuotaslbl.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        cuotaslbl.setForeground(new java.awt.Color(51, 65, 85));
        cuotaslbl.setText("Cuotas");

        javax.swing.GroupLayout panelDatosLayout = new javax.swing.GroupLayout(panelDatos);
        panelDatos.setLayout(panelDatosLayout);
        panelDatosLayout.setHorizontalGroup(
            panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDatosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelDatosLayout.createSequentialGroup()
                        .addComponent(txtDui)
                        .addGap(162, 162, 162))
                    .addGroup(panelDatosLayout.createSequentialGroup()
                        .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(panelDatosLayout.createSequentialGroup()
                                    .addComponent(lblMontoPrestamo)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblTasaInteres))
                                .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNombreEmpleado)
                                    .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblDui)))
                            .addGroup(panelDatosLayout.createSequentialGroup()
                                .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(43, 43, 43)
                                .addComponent(txtInteres, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cuotaslbl)
                    .addGroup(panelDatosLayout.createSequentialGroup()
                        .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lblFechaDesembolso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(dcFechaSolicitud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(lblFechadesolicitud))
                        .addGap(36, 36, 36)
                        .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnConsultarPrestamos)
                            .addComponent(btnRegresaramenu)
                            .addComponent(btnAprobar)))
                    .addGroup(panelDatosLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(cuotastxt, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelDatosLayout.setVerticalGroup(
            panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelDatosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelDatosLayout.createSequentialGroup()
                        .addComponent(btnAprobar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRegresaramenu)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnConsultarPrestamos)
                        .addGap(27, 27, 27))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelDatosLayout.createSequentialGroup()
                        .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelDatosLayout.createSequentialGroup()
                                .addComponent(lblFechadesolicitud)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dcFechaSolicitud, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelDatosLayout.createSequentialGroup()
                                .addComponent(lblNombreEmpleado)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblFechaDesembolso)
                            .addComponent(lblDui))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDui, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMontoPrestamo)
                    .addComponent(lblTasaInteres)
                    .addComponent(cuotaslbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtInteres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cuotastxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(panelDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelDatos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarPrestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarPrestamosActionPerformed
        FrmConsultarprestamo consultarPrestamo = new FrmConsultarprestamo();
        consultarPrestamo.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnConsultarPrestamosActionPerformed

    private void txtNombreEmpleadoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreEmpleadoKeyTyped
        char c = evt.getKeyChar();
        if(!Character.isLetter(c) && !Character.isWhitespace(c)){
            evt.consume();
        }
    }//GEN-LAST:event_txtNombreEmpleadoKeyTyped

    private void btnRegresaramenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresaramenuActionPerformed
        FrmPrincipal principal = new FrmPrincipal();
        principal.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresaramenuActionPerformed

    private void btnAprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprobarActionPerformed
        try {
            BigDecimal monto = new BigDecimal(
                    txtMonto.getText().trim()
            );

            BigDecimal tasa = new BigDecimal(
                    txtInteres.getText().trim()
            );

            // Obtener cantidad de cuotas
            int numeroCuotas;

            try {
                numeroCuotas = Integer.parseInt(
                        cuotastxt.getText().trim()
                );
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "La cantidad de cuotas debe ser un número entero válido."
                );
            }

            if (numeroCuotas <= 0) {
                throw new IllegalArgumentException(
                        "La cantidad de cuotas debe ser mayor que cero."
                );
            }

            if (dcFechaSolicitud.getDate() == null
                    || jDateChooser2.getDate() == null) {
                throw new IllegalArgumentException(
                        "Debes seleccionar las fechas."
                );
            }

            java.sql.Date fechaSolicitud = new java.sql.Date(
                    dcFechaSolicitud.getDate().getTime()
            );

            java.sql.Date fechaDesembolso = new java.sql.Date(
                    jDateChooser2.getDate().getTime()
            );

            // Registrar préstamo y generar sus cuotas
            prestamoController.registrarPrestamo(
                    txtNombreEmpleado.getText(),
                    txtDui.getText(),
                    monto,
                    tasa,
                    numeroCuotas,
                    fechaSolicitud,
                    fechaDesembolso
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Préstamo aprobado y sus "
                            + numeroCuotas
                            + " cuotas registradas correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Limpiar campos
            txtNombreEmpleado.setText("");
            txtDui.setText("");
            txtMonto.setText("");
            txtInteres.setText("");
            cuotastxt.setText("");
            dcFechaSolicitud.setDate(null);
            jDateChooser2.setDate(null);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "El monto y la tasa deben ser valores numéricos.",
                    "Datos inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (SQLException | IllegalArgumentException | SecurityException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnAprobarActionPerformed


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new FrmRegistrarPrestamo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAprobar;
    private javax.swing.JButton btnConsultarPrestamos;
    private javax.swing.JButton btnRegresaramenu;
    private javax.swing.JLabel cuotaslbl;
    private javax.swing.JTextField cuotastxt;
    private com.toedter.calendar.JDateChooser dcFechaSolicitud;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDui;
    private javax.swing.JLabel lblFechaDesembolso;
    private javax.swing.JLabel lblFechadesolicitud;
    private javax.swing.JLabel lblMontoPrestamo;
    private javax.swing.JLabel lblNombreEmpleado;
    private javax.swing.JLabel lblTasaInteres;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelDatos;
    private javax.swing.JTextField txtDui;
    private javax.swing.JTextField txtInteres;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtNombreEmpleado;
    // End of variables declaration//GEN-END:variables
}
