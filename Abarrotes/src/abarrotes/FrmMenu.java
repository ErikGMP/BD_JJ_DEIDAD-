package abarrotes;

import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FrmMenu extends javax.swing.JFrame {

    Connection con;
    Statement stmt;
    ResultSet res;

    public FrmMenu() {
        initComponents();

        ConectarBD();
    }

    public void ConectarBD() {
        try {
            con = conexion.abrir_conexion();
            stmt = con.createStatement();

        } catch (Exception ex) {
            System.out.println("Error en la conexion " + ex.getMessage());
            System.out.println(String.valueOf(ex.getStackTrace()));
        }
    }

    public void DesconectarBD() {
        try {
            con.close();
        } catch (Exception ex) {
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Escritorio = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        MenuEmpresa = new javax.swing.JMenu();
        ItmRegEmp = new javax.swing.JMenuItem();
        MenuProveedor = new javax.swing.JMenu();
        itmRegProv = new javax.swing.JMenuItem();
        MenuConsultas = new javax.swing.JMenu();
        itmConsEmpresa = new javax.swing.JMenuItem();
        itmConsProveedor = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout EscritorioLayout = new javax.swing.GroupLayout(Escritorio);
        Escritorio.setLayout(EscritorioLayout);
        EscritorioLayout.setHorizontalGroup(
            EscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 823, Short.MAX_VALUE)
        );
        EscritorioLayout.setVerticalGroup(
            EscritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 552, Short.MAX_VALUE)
        );

        MenuEmpresa.setText("Empresa");

        ItmRegEmp.setText("Registrar Empresa");
        ItmRegEmp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ItmRegEmpActionPerformed(evt);
            }
        });
        MenuEmpresa.add(ItmRegEmp);

        jMenuBar1.add(MenuEmpresa);

        MenuProveedor.setText("Proveedor");

        itmRegProv.setText("Registro Proveedor");
        itmRegProv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmRegProvActionPerformed(evt);
            }
        });
        MenuProveedor.add(itmRegProv);

        jMenuBar1.add(MenuProveedor);

        MenuConsultas.setText("Consultas");

        itmConsEmpresa.setText("Consulta Empresa");
        itmConsEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmConsEmpresaActionPerformed(evt);
            }
        });
        MenuConsultas.add(itmConsEmpresa);

        itmConsProveedor.setText("Consulta Proveedor");
        itmConsProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itmConsProveedorActionPerformed(evt);
            }
        });
        MenuConsultas.add(itmConsProveedor);

        jMenuBar1.add(MenuConsultas);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Escritorio)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Escritorio, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public FrmEmpProv FEmpProv = new FrmEmpProv();
    private void ItmRegEmpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItmRegEmpActionPerformed

        if (FEmpProv.isVisible()) {

            try {
                FEmpProv.setIcon(false);
            } catch (PropertyVetoException ex) {
            }

            FEmpProv.moveToFront();

            try {
                FEmpProv.setSelected(true);
            } catch (Exception ex) {
            }

        } else {
            FEmpProv = new FrmEmpProv();
            Escritorio.add(FEmpProv);
            FEmpProv.setVisible(true);
            FEmpProv.moveToFront();
        }

    }//GEN-LAST:event_ItmRegEmpActionPerformed

    public FrmProveedor FProveedor = new FrmProveedor();
    private void itmRegProvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmRegProvActionPerformed

        if (FProveedor.isVisible()) {

            try {
                FProveedor.setIcon(false);
            } catch (PropertyVetoException ex) {
            }

            FProveedor.moveToFront();

            try {
                FProveedor.setSelected(true);
            } catch (Exception ex) {
            }

        } else {
            FProveedor = new FrmProveedor();
            Escritorio.add(FProveedor);
            FProveedor.setVisible(true);
            FProveedor.moveToFront();
        }

    }//GEN-LAST:event_itmRegProvActionPerformed

    FrmConsEmpresa FrmCEmpresa = new FrmConsEmpresa();
    private void itmConsEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmConsEmpresaActionPerformed

        if (FrmCEmpresa.isVisible()) {

            try {
                FrmCEmpresa.setIcon(false);
            } catch (PropertyVetoException ex) {
            }

            FrmCEmpresa.moveToFront();

            try {
                FrmCEmpresa.setSelected(true);
            } catch (Exception ex) {
            }

        } else {
            FrmCEmpresa = new FrmConsEmpresa();
            Escritorio.add(FrmCEmpresa);
            FrmCEmpresa.setVisible(true);
            FrmCEmpresa.moveToFront();
        }

    }//GEN-LAST:event_itmConsEmpresaActionPerformed

    FrmConsProov FrmCPROV = new FrmConsProov();
    private void itmConsProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itmConsProveedorActionPerformed
        if (FrmCPROV.isVisible()) {

            try {
                FrmCPROV.setIcon(false);
            } catch (PropertyVetoException ex) {
            }

            FrmCPROV.moveToFront();

            try {
                FrmCPROV.setSelected(true);
            } catch (Exception ex) {
            }

        } else {
            FrmCPROV = new FrmConsProov();
            Escritorio.add(FrmCPROV);
            FrmCPROV.setVisible(true);
            FrmCPROV.moveToFront();
        }
    }//GEN-LAST:event_itmConsProveedorActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmMenu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmMenu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane Escritorio;
    private javax.swing.JMenuItem ItmRegEmp;
    private javax.swing.JMenu MenuConsultas;
    private javax.swing.JMenu MenuEmpresa;
    private javax.swing.JMenu MenuProveedor;
    private javax.swing.JMenuItem itmConsEmpresa;
    private javax.swing.JMenuItem itmConsProveedor;
    private javax.swing.JMenuItem itmRegProv;
    private javax.swing.JMenuBar jMenuBar1;
    // End of variables declaration//GEN-END:variables
}
