
package LoanFrames;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import LoanDatabase.DatabaseHelper;
import LoanEntity.LoanEntity;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import LoanEntity.LoanEntity;


public class BorrowerFrame extends javax.swing.JFrame {

    
    public BorrowerFrame() {
        initComponents();
        DatabaseHelper.getConnection();
        
  
    }
    
    

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblContact = new javax.swing.JLabel();
        txtContact = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        lblAddress = new javax.swing.JLabel();
        btnAddBorrower = new javax.swing.JButton();
        btnEditBorrower = new javax.swing.JButton();
        btnDeleteBorrower = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBorrowers = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblName.setText("Name:");

        lblContact.setText("Contact:");

        txtAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAddressActionPerformed(evt);
            }
        });

        lblAddress.setText("Address:");

        btnAddBorrower.setText("Add Borrower");
        btnAddBorrower.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddBorrowerActionPerformed(evt);
            }
        });

        btnEditBorrower.setText("Edit Borrower");
        btnEditBorrower.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditBorrowerActionPerformed(evt);
            }
        });

        btnDeleteBorrower.setText("Delete Borrower");
        btnDeleteBorrower.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteBorrowerActionPerformed(evt);
            }
        });

        tblBorrowers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Contact", "Address"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblBorrowers);

        jButton1.setText("Back to Dashboard");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName)
                            .addComponent(txtContact)
                            .addComponent(lblName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblContact, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblAddress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDeleteBorrower, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnEditBorrower, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAddBorrower, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtAddress))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblContact)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblAddress)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAddBorrower)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditBorrower)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDeleteBorrower)))
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAddressActionPerformed

    private void btnAddBorrowerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddBorrowerActionPerformed
   
    
     
     String name = txtName.getText();
     String address = txtAddress.getText();
     String contact = txtContact.getText();
    
    try {
        // 1. Insert into database
        String sql = "INSERT INTO borrower(Name,Address,Contact) VALUES(?,?,?)";    
        PreparedStatement pst = DatabaseHelper.conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        pst.setString(1, name);
        pst.setString(2, address);
        pst.setString(3, contact);
        pst.executeUpdate();
        
        // 2. Get the auto-generated ID
        ResultSet generatedKeys = pst.getGeneratedKeys();
        int newId = -1;
        if (generatedKeys.next()) {
            newId = generatedKeys.getInt(1);
        }
        
        // 3. Add directly to table
        DefaultTableModel model = (DefaultTableModel) tblBorrowers.getModel();
        model.addRow(new Object[]{newId, name, contact, address});
        
        // 4. Clear fields
        txtName.setText("");
        txtContact.setText("");
        txtAddress.setText("");
        
        JOptionPane.showMessageDialog(this, "Borrower added successfully!");
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error adding borrower: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }
    

    }//GEN-LAST:event_btnAddBorrowerActionPerformed

    private void btnEditBorrowerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditBorrowerActionPerformed
        
    // 1. Check if a row is selected
    int selectedRow = tblBorrowers.getSelectedRow();
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Please select a borrower to update");
        return;
    }

    // 2. Get the selected borrower's ID
    int borrowerId = (int) tblBorrowers.getValueAt(selectedRow, 0);
    
    // 3. Get the updated values from text fields
    String updatedName = txtName.getText();
    String updatedAddress = txtAddress.getText();
    String updatedContact = txtContact.getText();

    // 4. Validate inputs
    if (updatedName.isEmpty() || updatedAddress.isEmpty() || updatedContact.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all fields");
        return;
    }

    // 5. Execute the update
    try {
        String sql = "UPDATE borrower SET Name=?, Address=?, Contact=? WHERE ID=?";
        PreparedStatement pst = DatabaseHelper.conn.prepareStatement(sql);
        pst.setString(1, updatedName);
        pst.setString(2, updatedAddress);
        pst.setString(3, updatedContact);
        pst.setInt(4, borrowerId);
        
        int rowsAffected = pst.executeUpdate();
        
        if (rowsAffected > 0) {
            // Update the table row directly
            tblBorrowers.setValueAt(updatedName, selectedRow, 1);
            tblBorrowers.setValueAt(updatedContact, selectedRow, 2);
            tblBorrowers.setValueAt(updatedAddress, selectedRow, 3);
            
            JOptionPane.showMessageDialog(this, "Borrower updated successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "No borrower was updated");
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error updating borrower: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_btnEditBorrowerActionPerformed

    private void btnDeleteBorrowerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteBorrowerActionPerformed
        
    int selectedRow = tblBorrowers.getSelectedRow();
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Please select a borrower to delete");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete this borrower?", 
        "Confirm Delete", JOptionPane.YES_NO_OPTION);
    
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            int id = (int) tblBorrowers.getValueAt(selectedRow, 0);
            String sql = "DELETE FROM borrower WHERE ID=?";
            PreparedStatement pst = DatabaseHelper.conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
            
            loadBorrowers();
            JOptionPane.showMessageDialog(this, "Borrower deleted successfully!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting borrower: " + ex.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    }//GEN-LAST:event_btnDeleteBorrowerActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        DashboardFrame dbf = new DashboardFrame();
        dbf.setLocationRelativeTo(null);
        dbf.setVisible(true);
        this.setVisible(false);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(BorrowerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BorrowerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BorrowerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BorrowerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BorrowerFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddBorrower;
    private javax.swing.JButton btnDeleteBorrower;
    private javax.swing.JButton btnEditBorrower;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblContact;
    private javax.swing.JLabel lblName;
    private javax.swing.JTable tblBorrowers;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtName;
    // End of variables declaration//GEN-END:variables

    private void loadBorrowers() {
    DefaultTableModel model = (DefaultTableModel) tblBorrowers.getModel();
    model.setRowCount(0); // Clear existing data
    
    try {
        // Use the same connection approach as your add method
        String sql = "SELECT * FROM borrower";
        PreparedStatement pst = DatabaseHelper.conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("ID"),
                rs.getString("Name"),
                rs.getString("Contact"),
                rs.getString("Address")
            });
        }
        rs.close();
        pst.close();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error loading borrowers: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}

    

    
}
