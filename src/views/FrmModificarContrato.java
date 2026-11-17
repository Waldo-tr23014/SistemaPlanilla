/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package views;
import controllers.ContratoController;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import controllers.BitacoraController;

/**
 *
 * @author ander
 */
public class FrmModificarContrato extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmModificarContrato.class.getName());

    /**
     * Creates new form FrmModificarContrato
     */
    private String idContratoSeleccionado;
    public FrmModificarContrato() {
        initComponents();
        configurarFormulario();
    }
    
    
private void registrarModificacionEnBitacora(String idContrato) {

    try {
        BitacoraController bitacora =
                new BitacoraController();

        bitacora.registrarBitacora(
                "UPDATE",
                "Contrato",
                idContrato,
                "EXITOSO",
                "Se modificó el contrato laboral " + idContrato,
                null,
                null
        );

    } catch (Exception e) {

        java.util.logging.Logger.getLogger(
                FrmModificarContrato.class.getName()
        ).log(
                java.util.logging.Level.WARNING,
                "El contrato se modificó, pero no se pudo registrar "
                        + "la actividad en bitácora.",
                e
        );
    }
}

private void registrarTerminacionEnBitacora(
        String idContrato,
        String motivo,
        LocalDate fechaTerminacion) {

    try {
        BitacoraController bitacora =
                new BitacoraController();

        String estadoNuevo = motivo.equals("Despido")
                ? "Despedido" : "Finalizado";

        bitacora.registrarBitacora(
                "UPDATE",
                "Contrato",
                idContrato,
                "EXITOSO",
                "Terminación del contrato " + idContrato
                + ". Motivo: " + motivo
                + ". Fecha efectiva: " + fechaTerminacion
                + ". Nuevo estado: " + estadoNuevo,
                null,
                null
        );

    } catch (Exception e) {
        java.util.logging.Logger.getLogger(
                FrmModificarContrato.class.getName()
        ).log(
                java.util.logging.Level.WARNING,
                "El contrato se terminó, pero no se pudo "
                + "registrar la actividad en Bitácora.",
                e
        );
    }
}


    
private void actualizarCampoFechaFin() {

    String tipoContrato =
            (String) cmbTipoContrato.getSelectedItem();

    boolean esTemporal = "Temporal".equals(tipoContrato);

    txtFechaFin.setEnabled(esTemporal);

    if (!esTemporal) {
        txtFechaFin.setText("");
    }
}

    
public FrmModificarContrato(String[] contrato) {

    this();

    if (contrato == null || contrato.length < 8) {
        throw new IllegalArgumentException(
                "Los datos del contrato seleccionado no son válidos."
        );
    }

    // Guardar el identificador del contrato
    idContratoSeleccionado = contrato[0];

    // Mostrar identificador
    txtIdContrato.setText(idContratoSeleccionado);

    // Mostrar empleado
    cmbEmpleado.addItem(
            contrato[1] + " - " + contrato[2]
    );
    cmbEmpleado.setSelectedIndex(0);
    cmbEmpleado.setEnabled(false);

    // Seleccionar tipo de contrato
    cmbTipoContrato.setSelectedItem(contrato[3]);

    // Mostrar fecha de inicio
    txtFechaInicio.setText(
            contrato[4].substring(0, 10)
    );

    // Mostrar fecha de finalización, si existe
    txtFechaFin.setText(
            contrato[5] == null
                    ? ""
                    : contrato[5].substring(0, 10)
    );

    // Seleccionar estado actual
    cmbEstado.setSelectedItem(contrato[6]);
    cmbEstado.setEnabled(false);
    
    actualizarCampoFechaFin();

    // Centrar ventana
    setLocationRelativeTo(null);
}

    
private void configurarFormulario() {

    // El identificador del contrato no se puede modificar
    txtIdContrato.setEditable(false);

    // Tipos de contrato permitidos
    cmbTipoContrato.removeAllItems();
    cmbTipoContrato.addItem("Temporal");
    cmbTipoContrato.addItem("Permanente");
    cmbTipoContrato.setSelectedIndex(-1);

    // Estados permitidos por SQL Server
    cmbEstado.removeAllItems();
    cmbEstado.addItem("Activo");
    cmbEstado.addItem("Suspendido");
    cmbEstado.addItem("Finalizado");
    cmbEstado.addItem("Despedido");
    cmbEstado.setSelectedIndex(-1);

    // Preparar los campos de fechas
    txtFechaInicio.setText("");
    txtFechaFin.setText("");

    txtFechaInicio.setToolTipText("Formato: AAAA-MM-DD");
    txtFechaFin.setToolTipText("Formato: AAAA-MM-DD");

    // Los empleados se cargarán posteriormente
    cmbEmpleado.removeAllItems();
    cmbEmpleado.setEnabled(false);
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        pnlFormulario = new javax.swing.JPanel();
        lblIdContrato = new javax.swing.JLabel();
        txtIdContrato = new javax.swing.JTextField();
        lblEmpleado = new javax.swing.JLabel();
        cmbEmpleado = new javax.swing.JComboBox<>();
        lblTipoContrato = new javax.swing.JLabel();
        cmbTipoContrato = new javax.swing.JComboBox<>();
        lblFechaInicio = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblFechaFin = new javax.swing.JLabel();
        txtFechaFin = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        pnlAcciones = new javax.swing.JPanel();
        btnGuardarCambios = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnTerminarContrato = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Modificar Contrato");
        setAlwaysOnTop(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlEncabezado.setBackground(new java.awt.Color(23, 43, 69));
        pnlEncabezado.setPreferredSize(new java.awt.Dimension(750, 80));

        lblTitulo.setBackground(new java.awt.Color(255, 255, 255));
        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Modificar contrato");

        lblDescripcion.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(217, 225, 234));
        lblDescripcion.setText("Actualiza la información del contrato seleccionado.");

        javax.swing.GroupLayout pnlEncabezadoLayout = new javax.swing.GroupLayout(pnlEncabezado);
        pnlEncabezado.setLayout(pnlEncabezadoLayout);
        pnlEncabezadoLayout.setHorizontalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(470, Short.MAX_VALUE))
        );
        pnlEncabezadoLayout.setVerticalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 20, Short.MAX_VALUE))
        );

        getContentPane().add(pnlEncabezado, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pnlFormulario.setBackground(new java.awt.Color(242, 245, 249));
        pnlFormulario.setPreferredSize(new java.awt.Dimension(750, 420));

        lblIdContrato.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblIdContrato.setForeground(new java.awt.Color(51, 65, 85));
        lblIdContrato.setText("ID del contrato:");

        txtIdContrato.setEditable(false);
        txtIdContrato.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        lblEmpleado.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblEmpleado.setForeground(new java.awt.Color(51, 65, 85));
        lblEmpleado.setText("Empleado:");

        cmbEmpleado.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        cmbEmpleado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblTipoContrato.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblTipoContrato.setForeground(new java.awt.Color(51, 65, 85));
        lblTipoContrato.setText("Tipo de contrato:");

        cmbTipoContrato.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        cmbTipoContrato.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbTipoContrato.addActionListener(this::cmbTipoContratoActionPerformed);

        lblFechaInicio.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblFechaInicio.setForeground(new java.awt.Color(51, 65, 85));
        lblFechaInicio.setText("Fecha de inicio:");

        txtFechaInicio.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N

        lblFechaFin.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblFechaFin.setForeground(new java.awt.Color(51, 65, 85));
        lblFechaFin.setText("Fecha Finlaización:");

        txtFechaFin.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        txtFechaFin.setText("jTextField1");

        lblEstado.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        lblEstado.setForeground(new java.awt.Color(51, 65, 85));
        lblEstado.setText("Estado del contrato:");

        cmbEstado.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout pnlFormularioLayout = new javax.swing.GroupLayout(pnlFormulario);
        pnlFormulario.setLayout(pnlFormularioLayout);
        pnlFormularioLayout.setHorizontalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIdContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIdContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(99, 99, 99)
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTipoContrato)
                            .addComponent(cmbTipoContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFechaFin)
                            .addComponent(txtFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(99, 99, 99)
                        .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFechaInicio)
                            .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbEstado, 0, 261, Short.MAX_VALUE))))
                .addContainerGap(76, Short.MAX_VALUE))
        );
        pnlFormularioLayout.setVerticalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblEmpleado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblIdContrato))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtIdContrato)
                    .addComponent(cmbEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipoContrato)
                    .addComponent(lblFechaInicio))
                .addGap(18, 18, 18)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbTipoContrato)
                    .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblEstado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblFechaFin))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtFechaFin)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(91, Short.MAX_VALUE))
        );

        getContentPane().add(pnlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, -1, -1));

        pnlAcciones.setBackground(new java.awt.Color(242, 245, 249));
        pnlAcciones.setPreferredSize(new java.awt.Dimension(750, 100));

        btnGuardarCambios.setBackground(new java.awt.Color(36, 77, 112));
        btnGuardarCambios.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGuardarCambios.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCambios.setText("GUARDAR CAMBIOS");
        btnGuardarCambios.setBorderPainted(false);
        btnGuardarCambios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardarCambios.setFocusable(false);
        btnGuardarCambios.addActionListener(this::btnGuardarCambiosActionPerformed);

        btnCancelar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(51, 65, 85));
        btnCancelar.setText("CANCELAR");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        btnTerminarContrato.setBackground(new java.awt.Color(36, 77, 112));
        btnTerminarContrato.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnTerminarContrato.setForeground(new java.awt.Color(255, 255, 255));
        btnTerminarContrato.setText("FINALIZAR CONTRATO");
        btnTerminarContrato.addActionListener(this::btnTerminarContratoActionPerformed);

        javax.swing.GroupLayout pnlAccionesLayout = new javax.swing.GroupLayout(pnlAcciones);
        pnlAcciones.setLayout(pnlAccionesLayout);
        pnlAccionesLayout.setHorizontalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAccionesLayout.createSequentialGroup()
                .addContainerGap(149, Short.MAX_VALUE)
                .addComponent(btnTerminarContrato, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58)
                .addComponent(btnGuardarCambios, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        pnlAccionesLayout.setVerticalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnTerminarContrato, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
                    .addGroup(pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnGuardarCambios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        getContentPane().add(pnlAcciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 500, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTipoContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoContratoActionPerformed
        // TODO add your handling code here:
        actualizarCampoFechaFin();
    }//GEN-LAST:event_cmbTipoContratoActionPerformed

    private void btnGuardarCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCambiosActionPerformed
        // TODO add your handling code here:
        
try {
    // Verificar que exista un contrato seleccionado
    if (idContratoSeleccionado == null
            || idContratoSeleccionado.trim().isEmpty()) {

        throw new IllegalArgumentException(
                "No se ha seleccionado un contrato válido."
        );
    }

    // Obtener el tipo de contrato
    String tipoContrato =
            (String) cmbTipoContrato.getSelectedItem();

    // Obtener las fechas
    String textoInicio = txtFechaInicio.getText().trim();
    String textoFin = txtFechaFin.getText().trim();

    if (textoInicio.isEmpty()) {
        throw new IllegalArgumentException(
                "Debe ingresar la fecha de inicio."
        );
    }

    // Convertir la fecha de inicio
    LocalDate fechaInicio = LocalDate.parse(textoInicio);

    // Convertir fecha de finalización si es temporal
    LocalDate fechaFin = null;

    if ("Temporal".equals(tipoContrato)) {

        if (textoFin.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar la fecha de finalización."
            );
        }

        fechaFin = LocalDate.parse(textoFin);
    }

    // Confirmar la modificación
    int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Desea guardar los cambios del contrato "
            + idContratoSeleccionado + "?",
            "Confirmar modificación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );

    if (confirmacion != JOptionPane.YES_OPTION) {
        return;
    }

    // Ejecutar modificación mediante el controlador
    ContratoController controller = new ContratoController();

    controller.modificarContrato(
            idContratoSeleccionado,
            tipoContrato,
            fechaInicio,
            fechaFin
    );
    registrarModificacionEnBitacora(idContratoSeleccionado);

    JOptionPane.showMessageDialog(
            this,
            "Contrato modificado correctamente.",
            "Operación exitosa",
            JOptionPane.INFORMATION_MESSAGE
    );

    // Cerrar el formulario
    dispose();

} catch (DateTimeParseException e) {

    JOptionPane.showMessageDialog(
            this,
            "El formato de fecha no es válido.\n"
            + "Utilice AAAA-MM-DD.\n"
            + "Ejemplo: 2026-11-10",
            "Fecha inválida",
            JOptionPane.WARNING_MESSAGE
    );

} catch (IllegalArgumentException | SecurityException e) {

    JOptionPane.showMessageDialog(
            this,
            e.getMessage(),
            "Validación",
            JOptionPane.WARNING_MESSAGE
    );

} catch (SQLException e) {

    JOptionPane.showMessageDialog(
            this,
            "No fue posible modificar el contrato:\n"
            + e.getMessage(),
            "Error de base de datos",
            JOptionPane.ERROR_MESSAGE
    );
}
    

    }//GEN-LAST:event_btnGuardarCambiosActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnTerminarContratoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTerminarContratoActionPerformed
        // TODO add your handling code here:
        // 1. Validar que exista un contrato seleccionado
    if (idContratoSeleccionado == null
            || idContratoSeleccionado.trim().isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "No hay un contrato seleccionado.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // 2. Solicitar el motivo de terminación
    String[] motivos = {
        "Vencimiento",
        "Renuncia",
        "Mutuo acuerdo",
        "Despido"
    };

    String motivo = (String) JOptionPane.showInputDialog(
            this,
            "Seleccione el motivo de terminación:",
            "Terminar contrato",
            JOptionPane.QUESTION_MESSAGE,
            null,
            motivos,
            motivos[0]
    );

    // El usuario canceló
    if (motivo == null) {
        return;
    }

    // 3. Solicitar la fecha efectiva
    String fechaTexto = JOptionPane.showInputDialog(
            this,
            "Ingrese la fecha efectiva (AAAA-MM-DD):",
            LocalDate.now().toString()
    );

    // El usuario canceló
    if (fechaTexto == null) {
        return;
    }

    LocalDate fechaTerminacion;

    // 4. Validar el formato de la fecha
    try {
        fechaTerminacion = LocalDate.parse(
                fechaTexto.trim()
        );

    } catch (java.time.format.DateTimeParseException ex) {

        JOptionPane.showMessageDialog(
                this,
                "La fecha debe tener el formato AAAA-MM-DD.",
                "Fecha inválida",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // 5. Impedir fechas futuras
    if (fechaTerminacion.isAfter(LocalDate.now())) {

        JOptionPane.showMessageDialog(
                this,
                "La fecha de terminación no puede ser futura.",
                "Fecha inválida",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    // 6. Confirmar la terminación del contrato
    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Contrato: " + idContratoSeleccionado
            + "\nMotivo: " + motivo
            + "\nFecha efectiva: " + fechaTerminacion
            + "\n\n¿Está seguro de terminar este contrato?",
            "Confirmar terminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (respuesta != JOptionPane.YES_OPTION) {
        return;
    }

    // 7. Ejecutar la operación
    try {

        // Crear el controlador
        ContratoController controller =
                new ContratoController();

        // Terminar el contrato mediante el controlador
        controller.terminarContrato(
                idContratoSeleccionado,
                motivo,
                fechaTerminacion
        );

        // Registrar la terminación en Bitácora
        registrarTerminacionEnBitacora(
                idContratoSeleccionado,
                motivo,
                fechaTerminacion
        );

        // Mostrar confirmación
        JOptionPane.showMessageDialog(
                this,
                "El contrato se terminó correctamente."
                + "\n\nContrato: " + idContratoSeleccionado
                + "\nMotivo: " + motivo
                + "\nFecha efectiva: " + fechaTerminacion,
                "Operación exitosa",
                JOptionPane.INFORMATION_MESSAGE
        );

        // Cerrar únicamente este formulario
        dispose();

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                this,
                "No se pudo terminar el contrato:\n"
                + ex.getMessage(),
                "Error de base de datos",
                JOptionPane.ERROR_MESSAGE
        );

    } catch (SecurityException | IllegalArgumentException ex) {

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Operación no permitida",
                JOptionPane.WARNING_MESSAGE
        );
    }

    }//GEN-LAST:event_btnTerminarContratoActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrmModificarContrato().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardarCambios;
    private javax.swing.JButton btnTerminarContrato;
    private javax.swing.JComboBox<String> cmbEmpleado;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbTipoContrato;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblEmpleado;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaFin;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblIdContrato;
    private javax.swing.JLabel lblTipoContrato;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JTextField txtFechaFin;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JTextField txtIdContrato;
    // End of variables declaration//GEN-END:variables
}
