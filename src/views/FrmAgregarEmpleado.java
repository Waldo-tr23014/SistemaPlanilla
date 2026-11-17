
package views;

import controllers.CargoController;
import controllers.DepartamentoController;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.JTextField;
import controllers.EmpleadoController;
import java.math.BigDecimal;
import java.sql.Date;
import javax.swing.JOptionPane;
import java.util.List;
import java.util.ArrayList;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;

public class FrmAgregarEmpleado extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmAgregarEmpleado.class.getName());
    private final EmpleadoController empleadoController = new EmpleadoController();
    private List<Object[]> listaCargos = new ArrayList<>();
    private List<Object[]> listaDepartamentos = new ArrayList<>();

    
    public FrmAgregarEmpleado() {
        initComponents();
        OcultarComponentes();
        aplicarFiltroSoloLetras(txtNombreEmpleado);
        aplicarFiltroSoloLetras(txtMunicipio);
        try {
            cargarCargos();
            cargarDepartamentos();

        } catch (SQLException | SecurityException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al cargar cargos o departamentos:\n"
                    + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    
    // Cargar cargos
    private void cargarCargos() throws SQLException {

        CargoController controller = new CargoController();

        listaCargos = controller.listarCargos();

        DefaultComboBoxModel<String> modelo =
                new DefaultComboBoxModel<>();

        modelo.addElement("Seleccione un cargo");

        for (Object[] cargo : listaCargos) {
            modelo.addElement((String) cargo[1]);
        }

        cargocmb.setModel(modelo);
    }

    // Cargar departamentos
    private void cargarDepartamentos() throws SQLException {

        DepartamentoController controller = new DepartamentoController();

        listaDepartamentos = controller.listarDepartamentos();

        DefaultComboBoxModel<String> modelo =
                new DefaultComboBoxModel<>();

        modelo.addElement("Seleccione un departamento");

        for (Object[] departamento : listaDepartamentos) {
            modelo.addElement((String) departamento[1]);
        }

        departcmb.setModel(modelo);
    }
    
    private String obtenerIdCargo() {

        int indice = cargocmb.getSelectedIndex();

        if (indice <= 0) {
            return null;
        }

        return (String) listaCargos.get(indice - 1)[0];
    }

    private String obtenerIdDepartamento() {

        int indice = departcmb.getSelectedIndex();

        if (indice <= 0) {
            return null;
        }

        return (String) listaDepartamentos.get(indice - 1)[0];
    }

    
    private void OcultarComponentes(){

    }
    
    private void aplicarFiltroSoloLetras(JTextField campo) {
    ((AbstractDocument) campo.getDocument()).setDocumentFilter(new DocumentFilter() {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string != null && string.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (text != null && text.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    });
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel16 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        panelTitulo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblNombreEmpleado = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        lblDui = new javax.swing.JLabel();
        lblMunicipio = new javax.swing.JLabel();
        lblFechaNacimiento = new javax.swing.JLabel();
        lblSalarioBase = new javax.swing.JLabel();
        lblDept = new javax.swing.JLabel();
        lblCargo = new javax.swing.JLabel();
        txtNombreEmpleado = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtMunicipio = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnRegresarMenuPrincipal = new javax.swing.JButton();
        lblTeléfonoPrincipal = new javax.swing.JLabel();
        lblTeléfonoEmergencia = new javax.swing.JLabel();
        cargocmb = new javax.swing.JComboBox<>();
        btnSaltarventanaBuscarEmpleado = new javax.swing.JButton();
        departcmb = new javax.swing.JComboBox<>();
        dcFechaNacimiento = new com.toedter.calendar.JDateChooser();
        txtDui = new javax.swing.JTextField();
        txtSalarioBase = new javax.swing.JTextField();
        txtTel1 = new javax.swing.JTextField();
        txtTel2 = new javax.swing.JTextField();
        nitlbl = new javax.swing.JLabel();
        afplbl = new javax.swing.JLabel();
        nittxt = new javax.swing.JTextField();
        afptxt = new javax.swing.JTextField();
        issslbl = new javax.swing.JLabel();
        issstxt = new javax.swing.JTextField();

        jLabel16.setText("Teléfono extra");

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        panelTitulo.setBackground(new java.awt.Color(23, 43, 69));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Registro de empleados");

        lblDescripcion.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        lblDescripcion.setText("Asignación de datos al empleado");

        javax.swing.GroupLayout panelTituloLayout = new javax.swing.GroupLayout(panelTitulo);
        panelTitulo.setLayout(panelTituloLayout);
        panelTituloLayout.setHorizontalGroup(
            panelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescripcion)
                    .addComponent(lblTitulo))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelTituloLayout.setVerticalGroup(
            panelTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTituloLayout.createSequentialGroup()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripcion)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        lblNombreEmpleado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNombreEmpleado.setForeground(new java.awt.Color(51, 65, 85));
        lblNombreEmpleado.setText("Nombre:");

        lblDireccion.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDireccion.setForeground(new java.awt.Color(51, 65, 85));
        lblDireccion.setText("Dirección:");

        lblDui.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDui.setForeground(new java.awt.Color(51, 65, 85));
        lblDui.setText("Dui:");

        lblMunicipio.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblMunicipio.setForeground(new java.awt.Color(51, 65, 85));
        lblMunicipio.setText("Municipio:");

        lblFechaNacimiento.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblFechaNacimiento.setForeground(new java.awt.Color(51, 65, 85));
        lblFechaNacimiento.setText("Fecha de nacimiento:");

        lblSalarioBase.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblSalarioBase.setForeground(new java.awt.Color(51, 65, 85));
        lblSalarioBase.setText("Salario base:");

        lblDept.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblDept.setForeground(new java.awt.Color(51, 65, 85));
        lblDept.setText("Departamento:");

        lblCargo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblCargo.setForeground(new java.awt.Color(51, 65, 85));
        lblCargo.setText("Cargo:");

        txtNombreEmpleado.setMaximumSize(new java.awt.Dimension(32767, 32767));
        txtNombreEmpleado.setMinimumSize(new java.awt.Dimension(77, 22));

        btnGuardar.setBackground(new java.awt.Color(36, 77, 112));
        btnGuardar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnRegresarMenuPrincipal.setBackground(new java.awt.Color(36, 77, 112));
        btnRegresarMenuPrincipal.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegresarMenuPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarMenuPrincipal.setText("Regresar al menu");
        btnRegresarMenuPrincipal.addActionListener(this::btnRegresarMenuPrincipalActionPerformed);

        lblTeléfonoPrincipal.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTeléfonoPrincipal.setForeground(new java.awt.Color(51, 65, 85));
        lblTeléfonoPrincipal.setText("Teléfono principal:");

        lblTeléfonoEmergencia.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblTeléfonoEmergencia.setForeground(new java.awt.Color(51, 65, 85));
        lblTeléfonoEmergencia.setText("Teléfono de emergencia:");

        btnSaltarventanaBuscarEmpleado.setBackground(new java.awt.Color(36, 77, 112));
        btnSaltarventanaBuscarEmpleado.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnSaltarventanaBuscarEmpleado.setForeground(new java.awt.Color(255, 255, 255));
        btnSaltarventanaBuscarEmpleado.setText("Buscar empleado");
        btnSaltarventanaBuscarEmpleado.addActionListener(this::btnSaltarventanaBuscarEmpleadoActionPerformed);

        nitlbl.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        nitlbl.setForeground(new java.awt.Color(51, 65, 85));
        nitlbl.setText("NIT:");

        afplbl.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        afplbl.setForeground(new java.awt.Color(51, 65, 85));
        afplbl.setText("AFP:");

        issslbl.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        issslbl.setForeground(new java.awt.Color(51, 65, 85));
        issslbl.setText("ISSS:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(lblNombreEmpleado)
                        .addComponent(lblDireccion)
                        .addComponent(lblMunicipio)
                        .addComponent(lblFechaNacimiento)
                        .addComponent(txtDireccion, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                        .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtMunicipio))
                    .addComponent(dcFechaNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblDui)
                    .addComponent(txtDui, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                    .addComponent(nitlbl)
                    .addComponent(afplbl)
                    .addComponent(nittxt)
                    .addComponent(afptxt)
                    .addComponent(issslbl)
                    .addComponent(issstxt))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(lblTeléfonoEmergencia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(181, 181, 181))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtSalarioBase, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                                .addComponent(txtTel1)
                                .addComponent(lblTeléfonoPrincipal)
                                .addComponent(txtTel2, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)
                                .addComponent(lblSalarioBase)
                                .addComponent(lblCargo)
                                .addComponent(lblDept))
                            .addComponent(departcmb, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cargocmb, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnRegresarMenuPrincipal)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnGuardar)
                                    .addComponent(btnSaltarventanaBuscarEmpleado))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreEmpleado)
                    .addComponent(lblDui)
                    .addComponent(lblDept))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnGuardar)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNombreEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDui, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(departcmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDireccion)
                            .addComponent(lblCargo)
                            .addComponent(btnSaltarventanaBuscarEmpleado)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(nitlbl)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRegresarMenuPrincipal)
                            .addComponent(cargocmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(5, 5, 5)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblSalarioBase)
                            .addComponent(afplbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtMunicipio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(afptxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtSalarioBase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nittxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblMunicipio)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFechaNacimiento)
                            .addComponent(lblTeléfonoPrincipal))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dcFechaNacimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtTel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lblTeléfonoEmergencia))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(issslbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(issstxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaltarventanaBuscarEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaltarventanaBuscarEmpleadoActionPerformed
        FrmBuscar_EditarEmpleados ventanaEmergente = new FrmBuscar_EditarEmpleados();
        ventanaEmergente.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSaltarventanaBuscarEmpleadoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {

            // 1. Validar fecha de nacimiento
            if (dcFechaNacimiento.getDate() == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Selecciona la fecha de nacimiento."
                );
                return;
            }

            // 2. Obtener IDs de los ComboBox
            String idDepartamento = obtenerIdDepartamento();
            String idCargo = obtenerIdCargo();

            if (idDepartamento == null || idCargo == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un departamento y un cargo."
                );
                return;
            }

            // 3. Obtener salario base
            BigDecimal salario = new BigDecimal(
                txtSalarioBase.getText().trim()
            );

            // 4. Validar salario según el cargo
            int indiceCargo = cargocmb.getSelectedIndex() - 1;

            if (indiceCargo < 0 ||
                indiceCargo >= listaCargos.size()) {

                throw new IllegalArgumentException(
                    "Selecciona un cargo válido."
                );
            }

            Object[] cargo = listaCargos.get(indiceCargo);

            BigDecimal salarioMinimo = (BigDecimal) cargo[2];
            BigDecimal salarioMaximo = (BigDecimal) cargo[3];

            if (salario.compareTo(salarioMinimo) < 0 ||
                salario.compareTo(salarioMaximo) > 0) {

                throw new IllegalArgumentException(
                    "El salario debe estar entre $"
                    + salarioMinimo + " y $" + salarioMaximo
                );
            }

            // 5. Fecha de nacimiento
            Date fechaNacimiento = new Date(
                dcFechaNacimiento.getDate().getTime()
            );

            // 6. Registrar empleado
            empleadoController.registrarEmpleado(
                txtNombreEmpleado.getText(),
                txtDireccion.getText(),
                txtMunicipio.getText(),
                fechaNacimiento,
                txtDui.getText(),
                nittxt.getText(),
                issstxt.getText(),
                afptxt.getText(),
                idDepartamento,
                idCargo,
                salario,
                txtTel1.getText(),
                txtTel2.getText()
            );

            JOptionPane.showMessageDialog(
                this,
                "Empleado registrado correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
            );

            // 7. Limpiar formulario
            txtNombreEmpleado.setText("");
            txtDireccion.setText("");
            txtMunicipio.setText("");
            txtDui.setText("");

            nittxt.setText("");
            issstxt.setText("");
            afptxt.setText("");

            txtSalarioBase.setText("");
            txtTel1.setText("");
            txtTel2.setText("");

            dcFechaNacimiento.setDate(null);

            cargocmb.setSelectedIndex(0);
            departcmb.setSelectedIndex(0);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Ingresa un salario válido.",
                "Salario incorrecto",
                JOptionPane.WARNING_MESSAGE
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Datos incorrectos",
                JOptionPane.WARNING_MESSAGE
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
                "Error al registrar empleado:\n"
                    + e.getMessage(),
                "Error de SQL Server",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnRegresarMenuPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarMenuPrincipalActionPerformed
        FrmPrincipal principal = new FrmPrincipal();
        principal.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarMenuPrincipalActionPerformed


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new FrmAgregarEmpleado().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel afplbl;
    private javax.swing.JTextField afptxt;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnRegresarMenuPrincipal;
    private javax.swing.JButton btnSaltarventanaBuscarEmpleado;
    private javax.swing.JComboBox<String> cargocmb;
    private com.toedter.calendar.JDateChooser dcFechaNacimiento;
    private javax.swing.JComboBox<String> departcmb;
    private javax.swing.JLabel issslbl;
    private javax.swing.JTextField issstxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblCargo;
    private javax.swing.JLabel lblDept;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblDui;
    private javax.swing.JLabel lblFechaNacimiento;
    private javax.swing.JLabel lblMunicipio;
    private javax.swing.JLabel lblNombreEmpleado;
    private javax.swing.JLabel lblSalarioBase;
    private javax.swing.JLabel lblTeléfonoEmergencia;
    private javax.swing.JLabel lblTeléfonoPrincipal;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel nitlbl;
    private javax.swing.JTextField nittxt;
    private javax.swing.JPanel panelTitulo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDui;
    private javax.swing.JTextField txtMunicipio;
    private javax.swing.JTextField txtNombreEmpleado;
    private javax.swing.JTextField txtSalarioBase;
    private javax.swing.JTextField txtTel1;
    private javax.swing.JTextField txtTel2;
    // End of variables declaration//GEN-END:variables
}
