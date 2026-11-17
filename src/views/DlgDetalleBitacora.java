/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package views;

/**
 *
 * @author ander
 */
public class DlgDetalleBitacora extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DlgDetalleBitacora.class.getName());

    /**
     * Creates new form DlgDetalleBitacora
     */
    public DlgDetalleBitacora(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }
    
private String valor(String texto) {
    return texto == null || texto.isBlank()
            ? "Sin datos"
            : texto;
}

private void mostrarDatos(
        javax.swing.JPanel panel,
        javax.swing.JLabel titulo,
        String contenido) {

    javax.swing.JTextArea area =
            new javax.swing.JTextArea(contenido);

    area.setEditable(false);
    area.setLineWrap(true);
    area.setWrapStyleWord(true);
    area.setFont(new java.awt.Font("Arial", 0, 12));

    panel.removeAll();
    panel.setLayout(
            new java.awt.BorderLayout(8, 8)
    );

    panel.add(
            titulo,
            java.awt.BorderLayout.NORTH
    );

    panel.add(
            new javax.swing.JScrollPane(area),
            java.awt.BorderLayout.CENTER
    );

    panel.revalidate();
    panel.repaint();
}

    
public DlgDetalleBitacora(
        java.awt.Frame parent,
        boolean modal,
        String[] registro) {

    this(parent, modal);

    if (registro == null || registro.length < 10) {
        throw new IllegalArgumentException(
                "Los datos de la bitácora están incompletos."
        );
    }

    // Información de la operación
    lblUsuarioValor.setText(valor(registro[1]));
    lblAccionValor.setText(valor(registro[2]));
    lblFechaValor.setText(valor(registro[5]));
    lblResultadoValor.setText(valor(registro[6]));

   
    
    // Descripción de la operación
    String descripcion = valor(registro[7]);

    // Organizar la descripción en varias líneas
    String descripcionFormateada = descripcion
            .replace(". Motivo:", ".\nMotivo:")
            .replace(". Fecha efectiva:", "\nFecha efectiva:")
            .replace(". Nuevo estado:", "\nNuevo estado:");

    // Agregar información del registro afectado
    descripcionFormateada +=
            "\n\nObjeto afectado: " + valor(registro[3])
            + "\nRegistro afectado: " + valor(registro[4]);

    // Mostrar la descripción completa
    txtDescripcionValor.setText(descripcionFormateada);

    // Configurar el área de texto
    txtDescripcionValor.setEditable(false);
    txtDescripcionValor.setLineWrap(true);
    txtDescripcionValor.setWrapStyleWord(true);
    txtDescripcionValor.setCaretPosition(0);

    // Mostrar la descripción original al pasar el cursor
    txtDescripcionValor.setToolTipText(descripcion);



   
String anteriores = registro[8];
String nuevos = registro[9];

boolean hayAnteriores = anteriores != null
        && !anteriores.isBlank();

boolean hayNuevos = nuevos != null
        && !nuevos.isBlank();

if (hayAnteriores || hayNuevos) {

    // Mostrar los cuadros solamente si existen datos
    mostrarDatos(
            jPanel1,
            lblTituloAnterior,
            valor(anteriores)
    );

    mostrarDatos(
            jPanel2,
            lblTituloNuevo,
            valor(nuevos)
    );
    
    
    
    // Reorganizar la sección de cambios
    pnlCambios.removeAll();

    pnlCambios.setLayout(
            new java.awt.BorderLayout(0, 12)
    );

    pnlCambios.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    10, 25, 10, 25
            )
    );

    // Panel contenedor con dos columnas iguales
    javax.swing.JPanel panelComparacion =
            new javax.swing.JPanel(
                    new java.awt.GridLayout(1, 2, 20, 0)
            );

    panelComparacion.setOpaque(false);

    panelComparacion.add(jPanel1);
    panelComparacion.add(jPanel2);

    // Panel para el botón Cerrar
    javax.swing.JPanel panelBoton =
            new javax.swing.JPanel(
                    new java.awt.FlowLayout(
                            java.awt.FlowLayout.RIGHT, 0, 0
                    )
            );

    panelBoton.setOpaque(false);
    panelBoton.add(btnCerrar);

    // Incorporar los componentes
    pnlCambios.add(
            panelComparacion,
            java.awt.BorderLayout.CENTER
    );

    pnlCambios.add(
            panelBoton,
            java.awt.BorderLayout.SOUTH
    );

    // Ubicar la sección debajo de la descripción
    pnlCambios.setBounds(0, 315, 750, 195);

    pnlCambios.revalidate();
    pnlCambios.repaint();


} else {

    // Eliminar visualmente los cuadros vacíos
    pnlCambios.removeAll();

    // Conservar únicamente el botón Cerrar
    pnlCambios.setLayout(
            new java.awt.FlowLayout(
                    java.awt.FlowLayout.RIGHT, 25, 12
            )
    );

    pnlCambios.add(btnCerrar);

    // Reducir el espacio inferior
    pnlCambios.setBounds(0, 285, 750, 65);

    // Reducir la altura de la ventana
    setSize(getWidth(), 400);

    pnlCambios.revalidate();
    pnlCambios.repaint();
}

setLocationRelativeTo(getParent());


    lblFechaValor.setToolTipText(valor(registro[5]));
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
        pnlInformacion = new javax.swing.JPanel();
        lblUsuarioTitulo = new javax.swing.JLabel();
        lblUsuarioValor = new javax.swing.JLabel();
        lblAccionTitulo = new javax.swing.JLabel();
        lblAccionValor = new javax.swing.JLabel();
        lblFechaTitulo = new javax.swing.JLabel();
        lblFechaValor = new javax.swing.JLabel();
        lblResultadoTitulo = new javax.swing.JLabel();
        lblResultadoValor = new javax.swing.JLabel();
        lblDescripcionTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcionValor = new javax.swing.JTextArea();
        pnlCambios = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblTituloAnterior = new javax.swing.JLabel();
        lblSalarioAnterior = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblTituloNuevo = new javax.swing.JLabel();
        lblSalarioNuevo = new javax.swing.JLabel();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalle de operación");
        setPreferredSize(new java.awt.Dimension(750, 550));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlEncabezado.setBackground(new java.awt.Color(23, 43, 69));
        pnlEncabezado.setPreferredSize(new java.awt.Dimension(750, 75));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("DETALLE DE OPERACIÓN");

        lblDescripcion.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(217, 225, 234));
        lblDescripcion.setText("Información detallada del registro seleccionado.");

        javax.swing.GroupLayout pnlEncabezadoLayout = new javax.swing.GroupLayout(pnlEncabezado);
        pnlEncabezado.setLayout(pnlEncabezadoLayout);
        pnlEncabezadoLayout.setHorizontalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescripcion)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(482, Short.MAX_VALUE))
        );
        pnlEncabezadoLayout.setVerticalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripcion)
                .addGap(0, 31, Short.MAX_VALUE))
        );

        getContentPane().add(pnlEncabezado, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pnlInformacion.setBackground(new java.awt.Color(242, 245, 249));
        pnlInformacion.setPreferredSize(new java.awt.Dimension(750, 150));

        lblUsuarioTitulo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblUsuarioTitulo.setForeground(new java.awt.Color(51, 65, 85));
        lblUsuarioTitulo.setText("Usuario:");

        lblUsuarioValor.setText("usuario01");

        lblAccionTitulo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblAccionTitulo.setForeground(new java.awt.Color(51, 65, 85));
        lblAccionTitulo.setText("Accion:");

        lblAccionValor.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblAccionValor.setForeground(new java.awt.Color(100, 116, 139));
        lblAccionValor.setText("Modificar salario");

        lblFechaTitulo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblFechaTitulo.setForeground(new java.awt.Color(51, 65, 85));
        lblFechaTitulo.setText("Fecha y hora:");

        lblFechaValor.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblFechaValor.setForeground(new java.awt.Color(100, 116, 139));
        lblFechaValor.setText("04/11/2026 10:30");

        lblResultadoTitulo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblResultadoTitulo.setForeground(new java.awt.Color(51, 65, 85));
        lblResultadoTitulo.setText("Resultado:");

        lblResultadoValor.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblResultadoValor.setText("Exitosa");

        lblDescripcionTitulo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDescripcionTitulo.setForeground(new java.awt.Color(51, 65, 85));
        lblDescripcionTitulo.setText("Descripción de la Operación");

        txtDescripcionValor.setEditable(false);
        txtDescripcionValor.setColumns(20);
        txtDescripcionValor.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        txtDescripcionValor.setForeground(new java.awt.Color(100, 116, 139));
        txtDescripcionValor.setLineWrap(true);
        txtDescripcionValor.setRows(5);
        txtDescripcionValor.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtDescripcionValor);

        javax.swing.GroupLayout pnlInformacionLayout = new javax.swing.GroupLayout(pnlInformacion);
        pnlInformacion.setLayout(pnlInformacionLayout);
        pnlInformacionLayout.setHorizontalGroup(
            pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInformacionLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlInformacionLayout.createSequentialGroup()
                        .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUsuarioTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUsuarioValor, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFechaTitulo)
                            .addComponent(lblFechaValor, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(175, 175, 175)
                        .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAccionValor, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblResultadoTitulo)
                            .addComponent(lblResultadoValor, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAccionTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblDescripcionTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 693, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        pnlInformacionLayout.setVerticalGroup(
            pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInformacionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsuarioTitulo)
                    .addComponent(lblAccionTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsuarioValor)
                    .addComponent(lblAccionValor))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFechaTitulo)
                    .addComponent(lblResultadoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFechaValor)
                    .addComponent(lblResultadoValor))
                .addGap(18, 18, 18)
                .addComponent(lblDescripcionTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(pnlInformacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 75, -1, 240));

        pnlCambios.setBackground(new java.awt.Color(242, 245, 249));
        pnlCambios.setPreferredSize(new java.awt.Dimension(750, 260));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setForeground(new java.awt.Color(217, 225, 234));

        lblTituloAnterior.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTituloAnterior.setForeground(new java.awt.Color(51, 65, 85));
        lblTituloAnterior.setText("Datos Anteriores");

        lblSalarioAnterior.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblSalarioAnterior.setForeground(new java.awt.Color(100, 116, 139));
        lblSalarioAnterior.setText("Salario: $450.00");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSalarioAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTituloAnterior))
                .addContainerGap(105, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTituloAnterior)
                .addGap(37, 37, 37)
                .addComponent(lblSalarioAnterior)
                .addContainerGap(76, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(217, 225, 234));
        jPanel2.setPreferredSize(new java.awt.Dimension(330, 170));

        lblTituloNuevo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTituloNuevo.setText("Datos Nuevos");

        lblSalarioNuevo.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        lblSalarioNuevo.setForeground(new java.awt.Color(100, 116, 139));
        lblSalarioNuevo.setText("Salario: $500.00");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(110, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSalarioNuevo)
                    .addComponent(lblTituloNuevo))
                .addGap(110, 110, 110))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblTituloNuevo)
                .addGap(29, 29, 29)
                .addComponent(lblSalarioNuevo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnCerrar.setBackground(new java.awt.Color(36, 77, 112));
        btnCerrar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrar.setText("CERRAR");
        btnCerrar.setBorderPainted(false);
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCerrar.setFocusable(false);
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);

        javax.swing.GroupLayout pnlCambiosLayout = new javax.swing.GroupLayout(pnlCambios);
        pnlCambios.setLayout(pnlCambiosLayout);
        pnlCambiosLayout.setHorizontalGroup(
            pnlCambiosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCambiosLayout.createSequentialGroup()
                .addContainerGap(50, Short.MAX_VALUE)
                .addGroup(pnlCambiosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCambiosLayout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnCerrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );
        pnlCambiosLayout.setVerticalGroup(
            pnlCambiosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCambiosLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(pnlCambiosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        getContentPane().add(pnlCambios, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 305, -1, 200));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DlgDetalleBitacora dialog = new DlgDetalleBitacora(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAccionTitulo;
    private javax.swing.JLabel lblAccionValor;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDescripcionTitulo;
    private javax.swing.JLabel lblFechaTitulo;
    private javax.swing.JLabel lblFechaValor;
    private javax.swing.JLabel lblResultadoTitulo;
    private javax.swing.JLabel lblResultadoValor;
    private javax.swing.JLabel lblSalarioAnterior;
    private javax.swing.JLabel lblSalarioNuevo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloAnterior;
    private javax.swing.JLabel lblTituloNuevo;
    private javax.swing.JLabel lblUsuarioTitulo;
    private javax.swing.JLabel lblUsuarioValor;
    private javax.swing.JPanel pnlCambios;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JPanel pnlInformacion;
    private javax.swing.JTextArea txtDescripcionValor;
    // End of variables declaration//GEN-END:variables
}
