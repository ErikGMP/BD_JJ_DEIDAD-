package abarrotes;

import java.awt.Font;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

public class FrmConsProov extends javax.swing.JInternalFrame {

    Connection con;
    Statement stmt;
    ResultSet res;

    DefaultTableModel modeloTabla = new DefaultTableModel();
    DefaultComboBoxModel modeloComboEstado = new DefaultComboBoxModel();

    String Acion = "General";

    public FrmConsProov() {
        initComponents();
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
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (Exception ex) {
        }
    }

    String columnasGeneral[] = {"idProveedor", "Nombre", "Edad", "Sexo", "FchNac", "Telefono", "Correo", "Ciudad", "FchRegistro", "idEmpresa"};

    public void DiseñoTabla() {
        modeloTabla = new DefaultTableModel();
        for (int c = 0; c < columnasGeneral.length; c++) {
            modeloTabla.addColumn("" + columnasGeneral[c]);
        }
        Tabla = new JTable(modeloTabla) {
            public boolean isCellEditable(int rowIndex, int vColIndex) {
                return false;
            }
        };
        Scroll.getViewport().add(Tabla);
        Tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        Tabla.getTableHeader().setReorderingAllowed(false);

        TableCellRenderer rendererFromHeader = Tabla.getTableHeader().getDefaultRenderer();
        JLabel headerLabel = (JLabel) rendererFromHeader;
        headerLabel.setHorizontalAlignment(JLabel.CENTER);

        DefaultTableCellRenderer RenderCentrado = new DefaultTableCellRenderer();
        RenderCentrado.setHorizontalAlignment(SwingConstants.CENTER);

        int[] anchos = {100, 220, 70, 100, 120, 130, 230, 160, 120, 100};
        for (int i = 0; i < anchos.length; i++) {
            Tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
            Tabla.getColumnModel().getColumn(i).setCellRenderer(RenderCentrado);
        }
        Tabla.setRowHeight(25);
        Tabla.setFont(new java.awt.Font("Tahoma", 0, 14));
    }

    private void llenarFila(ResultSet rs, Object[] fila) throws Exception {
        fila[0] = rs.getString("idProveedor");
        fila[1] = rs.getString("Nombre");
        fila[2] = rs.getString("Edad");
        fila[3] = rs.getString("Sexo");
        fila[4] = rs.getString("FchNac");
        fila[5] = rs.getString("Telefono");
        fila[6] = rs.getString("Correo");
        fila[7] = rs.getString("Ciudad");
        fila[8] = rs.getString("FchRegistro");
        fila[9] = rs.getString("idEmpresa");
        modeloTabla.addRow(fila);
    }

    public void ConsultaGeneral(String Order) {
        Object[] DatosPorGeneral = new Object[10];
        this.ConectarBD();
        try {
            String ConsultaGral = "SELECT * FROM abarrotes.proveedor;";
            if (Order != null && !Order.equals("null") && !Order.isEmpty()) {
                ConsultaGral = "SELECT * FROM abarrotes.proveedor ORDER BY " + Order + ";";
            }
            res = stmt.executeQuery(ConsultaGral);
            while (res.next()) {
                llenarFila(res, DatosPorGeneral);
            }
        } catch (Exception ex) {
            System.out.println("Error en ConsultaGeneral: " + ex.getMessage());
        }
        this.DesconectarBD();
        Acion = "General";
    }

    public void MostrarEstados() {
        modeloComboEstado.removeAllElements();
        cmbCiudad.removeAllItems();
        this.ConectarBD();
        try {
            res = stmt.executeQuery("SELECT DISTINCT Sexo FROM abarrotes.proveedor WHERE Sexo IS NOT NULL;");
            while (res.next()) {
                modeloComboEstado.addElement(res.getString("Sexo"));
            }
            res = stmt.executeQuery("SELECT DISTINCT Ciudad FROM abarrotes.proveedor WHERE Ciudad IS NOT NULL;");
            while (res.next()) {
                cmbCiudad.addItem(res.getString("Ciudad"));
            }
        } catch (Exception ex) {
            System.out.println("Error al cargar combos: " + ex.getMessage());
        }
        this.DesconectarBD();
    }

    public void FuncionReleased(String Campo, String Texto) {
        DiseñoTabla();
        Object[] DatosPorGeneral = new Object[10];
        this.ConectarBD();
        try {
            String ConsultaGral = "SELECT * FROM abarrotes.proveedor WHERE " + Campo + " LIKE '%" + Texto + "%';";
            res = stmt.executeQuery(ConsultaGral);
            while (res.next()) {
                llenarFila(res, DatosPorGeneral);
            }
        } catch (Exception ex) {
            System.out.println("Error en búsqueda: " + ex.getMessage());
        }
        this.DesconectarBD();
        Acion = "Like";
    }

    public void ConsultaPorFiltro(String Campo, Object Valor) {
        if (Valor == null) {
            return;
        }
        DiseñoTabla();
        Acion = Campo;
        Object[] DatosPorGeneral = new Object[10];
        this.ConectarBD();
        try {
            String ConsultaGral = "SELECT * FROM abarrotes.proveedor WHERE " + Campo + " = '" + Valor.toString() + "';";
            res = stmt.executeQuery(ConsultaGral);
            while (res.next()) {
                llenarFila(res, DatosPorGeneral);
            }
        } catch (Exception ex) {
            System.out.println("Error al filtrar por " + Campo + ": " + ex.getMessage());
        }
        this.DesconectarBD();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        gpoFiltros = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        rdbIDEmpresa = new javax.swing.JRadioButton();
        rdbNombre = new javax.swing.JRadioButton();
        cmbEstado = new javax.swing.JComboBox<>();
        cmbCiudad = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        Scroll = new javax.swing.JScrollPane();
        Tabla = new javax.swing.JTable();
        btnRestablecer = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        rdbEstado = new javax.swing.JRadioButton();
        jRadioButton4 = new javax.swing.JRadioButton();
        txtReleased = new javax.swing.JTextField();

        setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        setClosable(true);
        setIconifiable(true);
        setTitle("Consulta Empresas");
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameOpened(evt);
            }
        });

        jLabel1.setText("Buscar por:");

        gpoFiltros.add(rdbIDEmpresa);
        rdbIDEmpresa.setText("ID Empresa");
        rdbIDEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbIDEmpresaActionPerformed(evt);
            }
        });

        gpoFiltros.add(rdbNombre);
        rdbNombre.setText("Nombre");
        rdbNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbNombreActionPerformed(evt);
            }
        });

        cmbEstado.setModel(modeloComboEstado);
        cmbEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbEstadoActionPerformed(evt);
            }
        });

        cmbCiudad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel4.setText("Tabla de consultas");

        Tabla.setModel(modeloTabla);
        Scroll.setViewportView(Tabla);

        btnRestablecer.setText("Restablecer");
        btnRestablecer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestablecerActionPerformed(evt);
            }
        });

        jButton2.setText("Reporte");

        gpoFiltros.add(rdbEstado);
        rdbEstado.setText("Estado");
        rdbEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbEstadoActionPerformed(evt);
            }
        });

        gpoFiltros.add(jRadioButton4);
        jRadioButton4.setText("Ciudad");

        txtReleased.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtReleasedKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Scroll)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnRestablecer, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(235, 235, 235)
                                .addComponent(jButton2))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(rdbIDEmpresa)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(rdbNombre))
                                    .addComponent(txtReleased))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(rdbEstado))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jRadioButton4)
                                    .addComponent(cmbCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 323, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(rdbIDEmpresa)
                        .addComponent(rdbNombre))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(rdbEstado)
                        .addComponent(jRadioButton4)))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtReleased, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRestablecer)
                    .addComponent(jButton2))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void formInternalFrameOpened(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameOpened
        rdbIDEmpresa.setText("ID Proveedor");
        rdbEstado.setText("Sexo");
        jRadioButton4.setText("Ciudad");
        this.setTitle("Consulta Proveedores");

        MostrarEstados();
        DiseñoTabla();
        Acion = "General";
        ConsultaGeneral("null");
    }//GEN-LAST:event_formInternalFrameOpened

    private void txtReleasedKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtReleasedKeyReleased
        String Texto = txtReleased.getText();

        if (rdbIDEmpresa.isSelected()) {
            FuncionReleased("idProveedor", Texto);
        }

        if (rdbNombre.isSelected()) {
            FuncionReleased("Nombre", Texto);
        }

    }//GEN-LAST:event_txtReleasedKeyReleased


    private void rdbIDEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbIDEmpresaActionPerformed
        txtReleased.setText("");
        txtReleased.requestFocus();
        DiseñoTabla();
        Acion = "General";
        ConsultaGeneral("null");
    }//GEN-LAST:event_rdbIDEmpresaActionPerformed

    private void rdbNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbNombreActionPerformed
        txtReleased.setText("");
        txtReleased.requestFocus();
        DiseñoTabla();
        Acion = "General";
        ConsultaGeneral("null");
    }//GEN-LAST:event_rdbNombreActionPerformed

    private void btnRestablecerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestablecerActionPerformed
        txtReleased.setText("");
        gpoFiltros.clearSelection();
        txtReleased.requestFocus();

        DiseñoTabla();
        Acion = "General";
        ConsultaGeneral("null");
    }//GEN-LAST:event_btnRestablecerActionPerformed

    private void rdbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbEstadoActionPerformed
        ConsultaPorFiltro("Sexo", cmbEstado.getSelectedItem());
    }//GEN-LAST:event_rdbEstadoActionPerformed

    private void cmbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEstadoActionPerformed
        if (rdbEstado.isSelected()) {
            ConsultaPorFiltro("Sexo", cmbEstado.getSelectedItem());
        }
    }//GEN-LAST:event_cmbEstadoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane Scroll;
    private javax.swing.JTable Tabla;
    private javax.swing.JButton btnRestablecer;
    private javax.swing.JComboBox<String> cmbCiudad;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.ButtonGroup gpoFiltros;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JRadioButton rdbEstado;
    private javax.swing.JRadioButton rdbIDEmpresa;
    private javax.swing.JRadioButton rdbNombre;
    private javax.swing.JTextField txtReleased;
    // End of variables declaration//GEN-END:variables
}
