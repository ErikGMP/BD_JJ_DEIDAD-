package abarrotes;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.DefaultComboBoxModel;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;

public class FrmProveedor extends javax.swing.JInternalFrame {

    Connection con;
    Statement stmt;
    ResultSet res;

    DefaultComboBoxModel modelocmbIDEmpresa = new DefaultComboBoxModel();

    ButtonGroup grupoSexo = new ButtonGroup();

    public FrmProveedor() {
        initComponents();
        grupoSexo.add(rbtHombre);
        grupoSexo.add(rbtMujer);
        grupoSexo.add(rbtOtros);
        MostrarIDEmpresa();
    }

    public void ConectarBD() {
        try {
            con = conexion.abrir_conexion();
            stmt = con.createStatement();

        } catch (Exception ex) {
            System.out.println("Error en la conexion " + ex.getMessage());
        }
    }

    public void DesconectarBD() {
        try {
            con.close();
        } catch (Exception ex) {
        }
    }

    public void MostrarIDEmpresa() {

        try {

            cmbIDEmpresa.removeAllItems();

            ConectarBD();

            String ConsultaIDEmpresa = "SELECT idEmpresa FROM abarrotes.empprov;";
            res = stmt.executeQuery(ConsultaIDEmpresa);

            while (res.next()) {
                modelocmbIDEmpresa.addElement(res.getString("idEmpresa"));
            }

            DesconectarBD();

        } catch (Exception ex) {
        }

    }

    public void LimpiarCampos() {
        txtIDProveedor.setText("");
        txtNombre.setText("");
        txtEdad.setText("");
        grupoSexo.clearSelection();
        dchFNac.setDate(null);
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtCiudad.setText("");
        dchFReg.setDate(null);
        if (cmbIDEmpresa.getItemCount() > 0) {
            cmbIDEmpresa.setSelectedIndex(0);
        }
        txtIDProveedor.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblIDProveedor = new javax.swing.JLabel();
        txtIDProveedor = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblEdad = new javax.swing.JLabel();
        txtEdad = new javax.swing.JTextField();
        lblSexo = new javax.swing.JLabel();
        rbtHombre = new javax.swing.JRadioButton();
        rbtMujer = new javax.swing.JRadioButton();
        rbtOtros = new javax.swing.JRadioButton();
        dchFNac = new com.toedter.calendar.JDateChooser();
        lblFNac = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCiudad = new javax.swing.JLabel();
        txtCiudad = new javax.swing.JTextField();
        lblFReg = new javax.swing.JLabel();
        dchFReg = new com.toedter.calendar.JDateChooser();
        lblIDEmpresa = new javax.swing.JLabel();
        cmbIDEmpresa = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        setClosable(true);
        setIconifiable(true);
        setTitle("Resgistro de Proveedor");

        lblIDProveedor.setText("ID Proveedor");

        lblNombre.setText("Nombre");

        lblEdad.setText("Edad");

        lblSexo.setText("Sexo");

        rbtHombre.setText("Hombre");

        rbtMujer.setText("Mujer");

        rbtOtros.setText("Otros");

        lblFNac.setText("Fecha de nacimiento");

        lblTelefono.setText("Telefono");

        lblCorreo.setText("Correo");

        lblCiudad.setText("Ciudad");

        lblFReg.setText("Fecha de registro");

        lblIDEmpresa.setText("ID Empresa");

        cmbIDEmpresa.setModel(modelocmbIDEmpresa);

        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(lblIDProveedor, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtIDProveedor, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblNombre, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblEdad)
                                .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(34, 34, 34)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(rbtHombre)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(rbtMujer)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(rbtOtros))
                                .addComponent(lblSexo)
                                .addComponent(lblTelefono)
                                .addComponent(txtTelefono)))
                        .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblFNac, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCorreo, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(txtCorreo, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblCiudad)
                                .addComponent(txtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblFReg, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(dchFReg, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(dchFNac, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblIDEmpresa)
                    .addComponent(cmbIDEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTelefono)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblIDProveedor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIDProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblNombre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEdad)
                            .addComponent(lblSexo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbtHombre)
                            .addComponent(rbtMujer)
                            .addComponent(rbtOtros))
                        .addGap(12, 12, 12)
                        .addComponent(lblFNac)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(dchFNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(lblCorreo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCiudad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFReg)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(dchFReg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(lblIDEmpresa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbIDEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(btnRegistrar)
                .addContainerGap(54, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // 1. Obtener y limpiar espacios al inicio/final (.trim())
        String idProveedor = txtIDProveedor.getText().trim();
        String nombre = txtNombre.getText().trim();
        String edadTexto = txtEdad.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String ciudad = txtCiudad.getText().trim();

        // 2. Validar que no haya campos de texto en blanco
        if (idProveedor.isEmpty() || nombre.isEmpty() || edadTexto.isEmpty()
                || telefono.isEmpty() || correo.isEmpty() || ciudad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, llena todos los campos de texto. No se permiten espacios en blanco.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Validar longitud máxima según las columnas de MySQL (varchar(10) y varchar(45))
        if (idProveedor.length() > 10) {
            JOptionPane.showMessageDialog(this, "El ID Proveedor no puede tener más de 10 caracteres.", "Dato demasiado largo", JOptionPane.WARNING_MESSAGE);
            txtIDProveedor.requestFocus();
            return;
        }
        if (nombre.length() > 45 || telefono.length() > 45 || correo.length() > 45 || ciudad.length() > 45) {
            JOptionPane.showMessageDialog(this, "Nombre, Teléfono, Correo y Ciudad no pueden exceder los 45 caracteres.", "Dato demasiado largo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 4. Validar que la edad sea un número entero positivo
        int edad;
        try {
            edad = Integer.parseInt(edadTexto);
            if (edad <= 0 || edad > 120) {
                JOptionPane.showMessageDialog(this, "Ingresa una edad válida (entre 1 y 120).", "Edad inválida", JOptionPane.WARNING_MESSAGE);
                txtEdad.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Formato inválido", JOptionPane.WARNING_MESSAGE);
            txtEdad.requestFocus();
            return;
        }

        // 5. Validar selección de Sexo
        String sexo = "";
        if (rbtHombre.isSelected()) {
            sexo = "Hombre";
        } else if (rbtMujer.isSelected()) {
            sexo = "Mujer";
        } else if (rbtOtros.isSelected()) {
            sexo = "Otros";
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona el sexo del proveedor.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 6. Validar que ambas fechas estén seleccionadas
        if (dchFNac.getDate() == null || dchFReg.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona tanto la fecha de nacimiento como la fecha de registro.", "Fechas requeridas", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 7. Validar selección de ID Empresa
        if (cmbIDEmpresa.getSelectedItem() == null || cmbIDEmpresa.getSelectedItem().toString().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona un ID de Empresa.", "Empresa requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String idEmpresa = cmbIDEmpresa.getSelectedItem().toString().trim();

        // 8. Formatear las fechas al formato estándar de MySQL DATE (yyyy-MM-dd)
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
        String fchNac = formatoFecha.format(dchFNac.getDate());
        String fchRegistro = formatoFecha.format(dchFReg.getDate());

        // 9. Insertar en MySQL usando PreparedStatement
        String sql = "INSERT INTO abarrotes.proveedor (idProveedor, Nombre, Edad, Sexo, FchNac, Telefono, Correo, Ciudad, FchRegistro, idEmpresa) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            ConectarBD();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, idProveedor);
            pst.setString(2, nombre);
            pst.setInt(3, edad);
            pst.setString(4, sexo);
            pst.setString(5, fchNac);
            pst.setString(6, telefono);
            pst.setString(7, correo);
            pst.setString(8, ciudad);
            pst.setString(9, fchRegistro);
            pst.setString(10, idEmpresa);

            int filasAfectadas = pst.executeUpdate();
            pst.close();
            DesconectarBD();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(this, "Proveedor registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                LimpiarCampos();
            }

        } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "Error de integridad: El ID de proveedor ya existe o el ID de empresa no es válido.\nDetalle: " + ex.getMessage(), "Registro duplicado / Llave foránea", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar en la base de datos: " + ex.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
        } finally {
            DesconectarBD();
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cmbIDEmpresa;
    private com.toedter.calendar.JDateChooser dchFNac;
    private com.toedter.calendar.JDateChooser dchFReg;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblFNac;
    private javax.swing.JLabel lblFReg;
    private javax.swing.JLabel lblIDEmpresa;
    private javax.swing.JLabel lblIDProveedor;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JRadioButton rbtHombre;
    private javax.swing.JRadioButton rbtMujer;
    private javax.swing.JRadioButton rbtOtros;
    private javax.swing.JTextField txtCiudad;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtIDProveedor;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
