/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.DaoPersonaDueno;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Dueno;
import modelo.EnumComunaDueno;


/**
 *
 * @author Sebastian
 */
public class JFrmDueño extends javax.swing.JFrame {

   
    
    /**
     * Creates new form JFrmDueño
     */
    public JFrmDueño() {
        initComponents();
        
        cboComuna.setModel(new DefaultComboBoxModel(EnumComunaDueno.values()));
        
        this.setLocationRelativeTo(null);
        Listar();
    }

     public void Limpiar() {       
        spnIdDueno.setValue(1);
        txtRut.setText("");
        txtNombreCompleto.setText("");
        txtTelefono.setText("");
        cboComuna.setSelectedIndex(0);
    }
    
    
     
     
     
     public void Listar() {
        DefaultTableModel modelo = new DefaultTableModel();
        JTbLista.setModel(modelo);
        modelo.addColumn("id_persona");
        modelo.addColumn("Rut");
        modelo.addColumn("Nombre completo");
        modelo.addColumn("Telefono");
        modelo.addColumn("Comuna");
       
        ArrayList<Dueno> listado = new DaoPersonaDueno().Listar();
        for (Dueno dueno : listado) {
            Object[] fila = new Object[5];
            fila[0] = dueno.getId_dueno();
            fila[1] = dueno.getRut();
            fila[2] = dueno.getNombre_completo();
            fila[3] = dueno.getTelefono();
            fila[4] = dueno.getComunaDueno();
            
            modelo.addRow(fila);
        }

    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnGrabar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        cboComuna = new javax.swing.JComboBox<>();
        txtRut = new javax.swing.JTextField();
        txtNombreCompleto = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        spnIdDueno = new javax.swing.JSpinner();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTbLista = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Dueño"));
        jPanel1.setForeground(java.awt.Color.white);
        jPanel1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Id Dueño:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 37, -1, -1));

        jLabel2.setText("Nombre Completo:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(524, 37, -1, -1));

        jLabel3.setText("Telefono:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 93, -1, -1));

        jLabel4.setText("Rut:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 37, -1, -1));

        jLabel5.setText("Comuna:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 93, -1, -1));

        btnGrabar.setText("Grabar");
        btnGrabar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGrabarActionPerformed(evt);
            }
        });
        jPanel1.add(btnGrabar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(167, 170, -1, -1));

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanel1.add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(342, 170, -1, -1));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(515, 170, -1, -1));

        cboComuna.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel1.add(cboComuna, new org.netbeans.lib.awtextra.AbsoluteConstraints(349, 90, 140, -1));

        txtRut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRutActionPerformed(evt);
            }
        });
        jPanel1.add(txtRut, new org.netbeans.lib.awtextra.AbsoluteConstraints(309, 34, 128, -1));
        jPanel1.add(txtNombreCompleto, new org.netbeans.lib.awtextra.AbsoluteConstraints(662, 34, 148, -1));
        jPanel1.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(97, 90, 135, -1));

        spnIdDueno.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        jPanel1.add(spnIdDueno, new org.netbeans.lib.awtextra.AbsoluteConstraints(99, 34, 132, -1));

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        jPanel1.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 170, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 959, 210));

        JTbLista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(JTbLista);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(49, 252, 868, 288));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/pexels-francesco-ungaro-281260.jpg"))); // NOI18N
        jLabel6.setText("jLabel6");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 970, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtRutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRutActionPerformed

    private void btnGrabarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGrabarActionPerformed
        // TODO add your handling code here:
        int id_dueno= Integer.parseInt(spnIdDueno.getValue().toString());
        
        int rut = Integer.parseInt(txtRut.getText());  
        
        String Nombre_completo = txtNombreCompleto.getText();
        
        int telefono = Integer.parseInt(txtTelefono.getText());
         
        String ComunaDueno = cboComuna.getSelectedItem().toString();
        
        try {
            ////////////////////////////////////////////////////////
            Dueno dn = new Dueno(id_dueno, ComunaDueno, rut, Nombre_completo, telefono);
            ////////////////////////////////////////////////////////

            DaoPersonaDueno dao = new DaoPersonaDueno();
            boolean resp = dao.Grabar(dn);
            if (resp == true) {
                JOptionPane.showMessageDialog(null, "Grabo");
                Listar();
                Limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "No Grabo");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        
        
        
        
        
    }//GEN-LAST:event_btnGrabarActionPerformed

    
    
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        int id_dueno = Integer.parseInt(spnIdDueno.getValue().toString());
        
        DaoPersonaDueno dao = new DaoPersonaDueno();
        boolean resp = dao.Eliminar(id_dueno);
        if (resp == true) {
            JOptionPane.showMessageDialog(null, "Elimino");
            Listar();
            Limpiar();
        } else {
            JOptionPane.showMessageDialog(null, "No Elimino");
        }
        
        
        
        
        
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
              
        int id_dueno = Integer.parseInt(spnIdDueno.getValue().toString());
            
        Dueno dn = new DaoPersonaDueno().Buscar(id_dueno);
        if (dn != null) {
            JOptionPane.showMessageDialog(null, "Existe Dueño");          
            txtRut.setText("" + dn.getRut());          
            txtNombreCompleto.setText("" + dn.getNombre_completo());
            txtTelefono.setText("" + dn.getTelefono());
            cboComuna.setSelectedItem(dn.getComunaDueno());
        } else {
            JOptionPane.showMessageDialog(null, "No Existe Dueño");
        }
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        
        int id_dueno = Integer.parseInt(spnIdDueno.getValue().toString());
        int rut = Integer.parseInt(txtRut.getText());  
        String Nombre_completo =txtNombreCompleto.getText();
        int telefono = Integer.parseInt(txtTelefono.getText());
        String ComunaDueno = cboComuna.getSelectedItem().toString();
        try {
            ////////////////////////////////////////////////////////
            Dueno dn = new Dueno(id_dueno, ComunaDueno, rut, Nombre_completo, telefono);
            ////////////////////////////////////////////////////////
            DaoPersonaDueno dao = new DaoPersonaDueno();
            boolean resp = dao.Modificar(dn);
            if (resp == true) {
                JOptionPane.showMessageDialog(null, "MODIFICO");
                Listar();
                Limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "NO MODIFICO");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
        
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:

        spnIdDueno.setValue(1);
        txtRut.setText(""); 
        txtNombreCompleto.setText("");         
        txtTelefono.setText(""); 
        cboComuna.setSelectedIndex(0);        
        
       
        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    
    
    
    
    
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(JFrmDueño.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFrmDueño.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFrmDueño.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrmDueño.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFrmDueño().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTbLista;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGrabar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JComboBox<String> cboComuna;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner spnIdDueno;
    private javax.swing.JTextField txtNombreCompleto;
    private javax.swing.JTextField txtRut;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
