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

public class FrmConsEmpresa extends javax.swing.JInternalFrame {

    Connection con;
    Statement stmt;
    ResultSet res;
    
    DefaultTableModel modeloTabla = new DefaultTableModel();
    DefaultComboBoxModel modeloComboEstado = new DefaultComboBoxModel();
    
    String Acion = "General";
    
    public FrmConsEmpresa() {
        initComponents();
    }
    
    public void ConectarBD(){
        try{
        con = conexion.abrir_conexion();
        stmt = con.createStatement();
        
        }catch (Exception ex){
          System.out.println("Error en la conexion "+ex.getMessage()); 
        }
    }
    
    public void DesconectarBD(){
        try{
          con.close();
        }catch(Exception ex){
        }
    }

    String columnasGeneral [] = {"idEmpresa","Nombre","Telefono","Correo","RFC","CP","Estado","Ciudad","Colonia","Calle","Numero","TipoEmpresa"};
    public void DiseñoTabla(){
    modeloTabla = new DefaultTableModel();
    Tabla = new JTable(modeloTabla);
     
    try{    
     int size = modeloTabla.getRowCount() - 1;
     for (int recorre = size; recorre >= 0; recorre--){
       modeloTabla.removeRow(recorre);
     }
    
      Tabla.removeAll();
      for(int c=0; c<columnasGeneral.length; c++){
       modeloTabla.addColumn(""+columnasGeneral[c]);
      }
    
    Tabla = new JTable(modeloTabla){
      public boolean isCellEditable(int rowIndex, int vColIndex) {
            return false;
      }
    };
    
    Scroll.getViewport().add(Tabla);
    Tabla.setFont(new java.awt.Font("Dialog", Font.BOLD, 10));
    Tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    Tabla.getTableHeader().setReorderingAllowed(false);
    
    TableCellRenderer rendererFromHeader = Tabla.getTableHeader().getDefaultRenderer();
    JLabel headerLabel = (JLabel) rendererFromHeader;
    headerLabel.setHorizontalAlignment(JLabel.CENTER);
    
    DefaultTableCellRenderer RenderCentrado = new DefaultTableCellRenderer();
    RenderCentrado.setHorizontalAlignment(SwingConstants.CENTER);
    
     Tabla.getColumnModel().getColumn(0).setPreferredWidth(100);
     Tabla.getColumnModel().getColumn(0).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(1).setPreferredWidth(250);
     Tabla.getColumnModel().getColumn(1).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(2).setPreferredWidth(150);
     Tabla.getColumnModel().getColumn(2).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(3).setPreferredWidth(300);
     Tabla.getColumnModel().getColumn(3).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(4).setPreferredWidth(150);
     Tabla.getColumnModel().getColumn(4).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(5).setPreferredWidth(100);
     Tabla.getColumnModel().getColumn(5).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(6).setPreferredWidth(200);
     Tabla.getColumnModel().getColumn(6).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(7).setPreferredWidth(300);
     Tabla.getColumnModel().getColumn(7).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(8).setPreferredWidth(350);
     Tabla.getColumnModel().getColumn(8).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(9).setPreferredWidth(300);
     Tabla.getColumnModel().getColumn(9).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(10).setPreferredWidth(350);
     Tabla.getColumnModel().getColumn(10).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(11).setPreferredWidth(150);
     Tabla.getColumnModel().getColumn(11).setCellRenderer(RenderCentrado);
     Tabla.getColumnModel().getColumn(12).setPreferredWidth(250);
     Tabla.getColumnModel().getColumn(12).setCellRenderer(RenderCentrado);
     
    Tabla.setRowHeight(25);
    Tabla.setFont(new java.awt.Font("Tahoma", 0, 14)); 
    
    }catch(Exception ex){}
      Tabla.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
          //TablaMouseClicked(evt);
        }
      });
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

    public void ConsultaGeneral(String Order){
        Object[] DatosPorGeneral = new Object[12];
        this.ConectarBD();
        
        try{
          String ConsultaGral = "SELECT * FROM abarrotes.empprov order by '"+Order+"';";
          
          res = stmt.executeQuery(ConsultaGral);
          while(res.next()){
             DatosPorGeneral[0] = res.getString("idEmpresa");
             DatosPorGeneral[1] = res.getString("Nombre");
             DatosPorGeneral[2] = res.getString("Telefono");
             DatosPorGeneral[3] = res.getString("Correo");
             DatosPorGeneral[4] = res.getString("RFC");
             DatosPorGeneral[5] = res.getString("CP"); 
             DatosPorGeneral[6] = res.getString("Estado");
             DatosPorGeneral[7] = res.getString("Ciudad");
             DatosPorGeneral[8] = res.getString("Colonia");
             DatosPorGeneral[9] = res.getString("Calle");
             DatosPorGeneral[10] = res.getString("Numero");
             DatosPorGeneral[11] = res.getString("TipoEmpresa"); 
             modeloTabla.addRow(DatosPorGeneral);
          }
          
        }catch(Exception ex){
        }
        
        this.DesconectarBD();
        
        //Tabla.setDefaultRenderer(Object.class, new CellRender(DiasRestantes));
        Acion = "General";
    }
    
    public void MostrarEstados(){
        //cmbEstado.removeAll();
        //cmbEstado.removeAllItems();
        modeloComboEstado.removeAllElements();
                
        this.ConectarBD();
        
        try{
          String ConsultaGral = "SELECT Estado FROM abarrotes.empprov group by Estado;";
          
          res = stmt.executeQuery(ConsultaGral);
          while(res.next()){
             modeloComboEstado.addElement(res.getString("Estado"));
          }
          
        }catch(Exception ex){
        }
        
        this.DesconectarBD();
    }
    
    private void formInternalFrameOpened(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameOpened
        MostrarEstados();
        
        DiseñoTabla();
        Acion = "General";
        ConsultaGeneral("null");
    }//GEN-LAST:event_formInternalFrameOpened

    private void txtReleasedKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtReleasedKeyReleased
        
        String Texto = txtReleased.getText();
        
        if(rdbIDEmpresa.isSelected()){
            String Campo = "idEmpresa";
            FuncionReleased(Campo, Texto);
        }
        
        if(rdbNombre.isSelected()){
            String Campo = "Nombre";
            FuncionReleased(Campo, Texto);
        }
        
    }//GEN-LAST:event_txtReleasedKeyReleased

    public void FuncionReleased(String Campo, String Texto){
        DiseñoTabla();
        
        Object[] DatosPorGeneral = new Object[12];
        this.ConectarBD();
        
        try{
          String ConsultaGral = "SELECT * FROM abarrotes.empprov where "+Campo+" like '%"+Texto+"%';";
          
          res = stmt.executeQuery(ConsultaGral);
          while(res.next()){
             DatosPorGeneral[0] = res.getString("idEmpresa");
             DatosPorGeneral[1] = res.getString("Nombre");
             DatosPorGeneral[2] = res.getString("Telefono");
             DatosPorGeneral[3] = res.getString("Correo");
             DatosPorGeneral[4] = res.getString("RFC");
             DatosPorGeneral[5] = res.getString("CP"); 
             DatosPorGeneral[6] = res.getString("Estado");
             DatosPorGeneral[7] = res.getString("Ciudad");
             DatosPorGeneral[8] = res.getString("Colonia");
             DatosPorGeneral[9] = res.getString("Calle");
             DatosPorGeneral[10] = res.getString("Numero");
             DatosPorGeneral[11] = res.getString("TipoEmpresa"); 
             modeloTabla.addRow(DatosPorGeneral);
          }
          
        }catch(Exception ex){
        }
        
        this.DesconectarBD();
       
        Acion = "Like";
    }
    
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
        txtReleased.requestFocus();
                
        DiseñoTabla();
        Acion = "General";
        ConsultaGeneral("null");
    }//GEN-LAST:event_btnRestablecerActionPerformed

    private void rdbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbEstadoActionPerformed
        /*DiseñoTabla();
        Acion = "Estado";
        
        String EstadoSeleccionado = cmbEstado.getSelectedItem().toString();
        ConsultaPorEstado(EstadoSeleccionado);*/
    }//GEN-LAST:event_rdbEstadoActionPerformed

    private void cmbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEstadoActionPerformed
        ConsultaPorEstado();
    }//GEN-LAST:event_cmbEstadoActionPerformed
    
    public void ConsultaPorEstado(){
        DiseñoTabla();
        Acion = "Estado";
        
        String EstadoSeleccionado = cmbEstado.getSelectedItem().toString();
        
        Object[] DatosPorGeneral = new Object[12];
        this.ConectarBD();
        
        try{
          String ConsultaGral = "SELECT * FROM abarrotes.empprov where Estado = '"+EstadoSeleccionado+"';";
          
          res = stmt.executeQuery(ConsultaGral);
          while(res.next()){
             DatosPorGeneral[0] = res.getString("idEmpresa");
             DatosPorGeneral[1] = res.getString("Nombre");
             DatosPorGeneral[2] = res.getString("Telefono");
             DatosPorGeneral[3] = res.getString("Correo");
             DatosPorGeneral[4] = res.getString("RFC");
             DatosPorGeneral[5] = res.getString("CP"); 
             DatosPorGeneral[6] = res.getString("Estado");
             DatosPorGeneral[7] = res.getString("Ciudad");
             DatosPorGeneral[8] = res.getString("Colonia");
             DatosPorGeneral[9] = res.getString("Calle");
             DatosPorGeneral[10] = res.getString("Numero");
             DatosPorGeneral[11] = res.getString("TipoEmpresa"); 
             modeloTabla.addRow(DatosPorGeneral);
          }
          
        }catch(Exception ex){
        }
        
        this.DesconectarBD();
        
        //Tabla.setDefaultRenderer(Object.class, new CellRender(DiasRestantes));
        Acion = "Estado";
    }    
    
    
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
