/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package LoanFrames;

import LoanDatabase.DatabaseHelper;
import java.awt.Component;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author issei
 */
public class LoanFrame extends javax.swing.JFrame {

    /**
     * Creates new form LoanFrame
     */
    public LoanFrame() {
        initComponents();
        initializeTableModel(); 
        loadBorrowersToComboBox();
        DatabaseHelper.getConnection();
        refreshLoansTable(); // Load initial data
    }
    
    private void initializeTableModel() {
    // 1. Set up the table model with column headers
    tblLoans.setModel(new DefaultTableModel(
        new Object[][]{}, 
        new String[]{"ID", "Borrower", "Amount", "Interest", "Term", "Start Date", "Status"}
    ) {
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            // Proper typing for columns
            return switch (columnIndex) {
                case 0 -> Integer.class; // ID
                case 2 -> Double.class; // Amount
                case 3 -> Double.class; // Interest
                case 4 -> Integer.class; // Term
                default -> String.class;
            };
        }
        
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Make table non-editable
        }
    });

    // 2. Configure column renderers and widths
    TableColumnModel columnModel = tblLoans.getColumnModel();
    
    // ID Column
    columnModel.getColumn(0).setPreferredWidth(40);  // Narrow for IDs
    
    // Borrower Column
    columnModel.getColumn(1).setPreferredWidth(150); // Wider for names
    
    // Amount Column
    columnModel.getColumn(2).setPreferredWidth(100);
    columnModel.getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof Double) {
                value = String.format("₱%,.2f", (Double)value);
            }
            return super.getTableCellRendererComponent(table, value, isSelected, 
                hasFocus, row, column);
        }
    });
    
    // Interest Column
    columnModel.getColumn(3).setPreferredWidth(60);
    columnModel.getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof Double) {
                value = String.format("%.1f%%", (Double)value);
            }
            return super.getTableCellRendererComponent(table, value, isSelected, 
                hasFocus, row, column);
        }
    });
    
    // Term Column
    columnModel.getColumn(4).setPreferredWidth(80);
    columnModel.getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof Integer) {
                value = value + " months";
            }
            return super.getTableCellRendererComponent(table, value, isSelected, 
                hasFocus, row, column);
        }
    });
    
    // Start Date Column
    columnModel.getColumn(5).setPreferredWidth(90);
    columnModel.getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof Date) {
                value = new SimpleDateFormat("yyyy-MM-dd").format(value);
            }
            return super.getTableCellRendererComponent(table, value, isSelected, 
                hasFocus, row, column);
        }
    });
    
    // Status Column
    columnModel.getColumn(6).setPreferredWidth(70);
    
    // 3. Additional table settings
    tblLoans.setRowHeight(25); // Slightly taller rows
    tblLoans.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbBorrowers = new javax.swing.JComboBox<>();
        lblLoanAmount = new javax.swing.JLabel();
        txtLoanAmount = new javax.swing.JTextField();
        lblInterest = new javax.swing.JLabel();
        txtInterest = new javax.swing.JTextField();
        lblTerm = new javax.swing.JLabel();
        txtTerm = new javax.swing.JTextField();
        btnAddLoan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLoans = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbBorrowers.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbBorrowers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbBorrowersActionPerformed(evt);
            }
        });

        lblLoanAmount.setText("Loan Amount");

        lblInterest.setText("Interest %");

        lblTerm.setText("Term (Months)");

        txtTerm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTermActionPerformed(evt);
            }
        });

        btnAddLoan.setText("Add Loan");
        btnAddLoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddLoanActionPerformed(evt);
            }
        });

        tblLoans.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Borrower", "Amount", "Interest %", "Term", "Start Date", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblLoans);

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblLoanAmount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbBorrowers, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtLoanAmount)
                            .addComponent(lblInterest, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtInterest)
                            .addComponent(txtTerm)
                            .addComponent(lblTerm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAddLoan, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 613, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cbBorrowers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblLoanAmount)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtLoanAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblInterest)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtInterest, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTerm)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTerm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAddLoan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTermActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTermActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTermActionPerformed

    private void cbBorrowersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbBorrowersActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbBorrowersActionPerformed

    private void btnAddLoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddLoanActionPerformed
   
    String selected = (String) cbBorrowers.getSelectedItem();
    
    if (selected == null || selected.equals("-- Select Borrower --")) {
        JOptionPane.showMessageDialog(this, "Please select a borrower");
        return;
    }
    
    try {
        // 1. Get borrower ID
        int borrowerId = Integer.parseInt(selected.split(" - ")[0]);
        
        // 2. Get loan details
        double amount = Double.parseDouble(txtLoanAmount.getText());
        double interest = Double.parseDouble(txtInterest.getText());
        int term = Integer.parseInt(txtTerm.getText());
        
        // 3. Validate
        if (amount <= 0 || interest <= 0 || term <= 0) {
            throw new NumberFormatException();
        }
        
        // 4. Create connection directly
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db_loan_system",
                "root",
                "admin123");
            
            PreparedStatement pst = conn.prepareStatement(
                "INSERT INTO loans (borrower_id, amount, interest_rate, term, start_date, status) " +
                "VALUES (?, ?, ?, ?, CURDATE(), 'Active')")) {
            
            pst.setInt(1, borrowerId);
            pst.setDouble(2, amount);
            pst.setDouble(3, interest);
            pst.setInt(4, term);
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Loan created successfully!");
            clearForm();
            refreshLoansTable();
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, 
            "Please enter valid positive numbers",
            "Input Error", JOptionPane.ERROR_MESSAGE);
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, 
            "Error creating loan: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    
    
    }//GEN-LAST:event_btnAddLoanActionPerformed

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
            java.util.logging.Logger.getLogger(LoanFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoanFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoanFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoanFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoanFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddLoan;
    private javax.swing.JComboBox<String> cbBorrowers;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblInterest;
    private javax.swing.JLabel lblLoanAmount;
    private javax.swing.JLabel lblTerm;
    private javax.swing.JTable tblLoans;
    private javax.swing.JTextField txtInterest;
    private javax.swing.JTextField txtLoanAmount;
    private javax.swing.JTextField txtTerm;
    // End of variables declaration//GEN-END:variables

    private void clearForm() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    private void loadBorrowersToComboBox() {
    cbBorrowers.removeAllItems(); // Clear existing items
    cbBorrowers.addItem("-- Select Borrower --"); // Default option
    
    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/db_loan_system",
            "root",
            "admin123");
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT ID, Name FROM borrower ORDER BY Name")) {
        
        while (rs.next()) {
            // Add each borrower in "ID - Name" format
            cbBorrowers.addItem(rs.getInt("ID") + " - " + rs.getString("Name"));
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, 
            "Error loading borrowers: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
    private void refreshLoansTable() {
    DefaultTableModel model = (DefaultTableModel) tblLoans.getModel();
    model.setRowCount(0); // Clear existing data
    
    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/db_loan_system",
            "root",
            "admin123");
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(
             "SELECT l.id, b.Name, l.amount, l.interest_rate, l.term, l.start_date, l.status " +
             "FROM loans l JOIN borrower b ON l.borrower_id = b.id ORDER BY l.id DESC")) {
        
        while (rs.next()) {
            // Format each value appropriately before adding to table
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("Name"),
                "₱" + String.format("%,.2f", rs.getDouble("amount")),
                rs.getDouble("interest_rate") + "%",
                rs.getInt("term") + " months",
                rs.getDate("start_date").toString(),
                rs.getString("status")
            });
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
            "Error loading loans: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace(); // For debugging
    }
}
    
}
