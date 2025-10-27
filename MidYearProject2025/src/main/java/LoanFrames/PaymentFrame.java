
package LoanFrames;

import LoanDatabase.DatabaseHelper;
import static LoanDatabase.DatabaseHelper.conn;
import java.awt.Component;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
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
public class PaymentFrame extends javax.swing.JFrame {

    /**
     * Creates new form PaymentFrame
     */
    public PaymentFrame() {
        initComponents();
        initializeTableModel(); 
        loadBorrowersToComboBox();
        DatabaseHelper.getConnection();
        refreshLoansTable(); // Load initial data
    }
    
   
     private void initializeTableModel() {
    // 1. Set up the table model with column headers
    tblPayments.setModel(new DefaultTableModel(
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
    TableColumnModel columnModel = tblPayments.getColumnModel();
    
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
    tblPayments.setRowHeight(25); // Slightly taller rows
    tblPayments.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
}
  
     // Helper class for loan information
private class LoanInfo {
    String status;
    double remainingBalance;
    
    public LoanInfo(String status, double remainingBalance) {
        this.status = status;
        this.remainingBalance = remainingBalance;
    }
}

// Get loan information
private LoanInfo getLoanInfo(Connection conn, int loanId) throws SQLException {
    String sql = "SELECT status, amount - COALESCE(" +
                 "(SELECT SUM(amount) FROM payments WHERE loan_id = ?), 0) AS balance " +
                 "FROM loans WHERE id = ?";
    
    try (PreparedStatement pst = conn.prepareStatement(sql)) {
        pst.setInt(1, loanId);
        pst.setInt(2, loanId);
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            return new LoanInfo(
                rs.getString("status"),
                rs.getDouble("balance")
            );
        }
        return null;
    }
}
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbLoans = new javax.swing.JComboBox<>();
        lblAmount = new javax.swing.JLabel();
        txtAmount = new javax.swing.JTextField();
        lblPaymentDate = new javax.swing.JLabel();
        btnAddPayment = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPayments = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbLoans.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbLoans.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbLoansActionPerformed(evt);
            }
        });

        lblAmount.setText("Amount:");

        lblPaymentDate.setText("Payment Date:");

        btnAddPayment.setText("PAYMENT");
        btnAddPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddPaymentActionPerformed(evt);
            }
        });

        tblPayments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Borrower", "Amount", "Interest", "Term", "Start Date", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPayments);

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAddPayment, javax.swing.GroupLayout.DEFAULT_SIZE, 128, Short.MAX_VALUE)
                    .addComponent(lblPaymentDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblAmount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbLoans, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtAmount))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cbLoans, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblAmount)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblPaymentDate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAddPayment))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddPaymentActionPerformed
                                               
    
    // 1. Validate selection and input
    int selectedRow = tblPayments.getSelectedRow();
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Please select a loan to pay");
        return;
    }
    
    int loanId = (int) tblPayments.getValueAt(selectedRow, 0);
    double paymentAmount;
    
    try {
        paymentAmount = Double.parseDouble(txtAmount.getText());
        if (paymentAmount <= 0) {
            throw new NumberFormatException();
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Please enter a valid positive amount");
        return;
    }

    // 2. Process payment
    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/db_loan_system",
            "root",
            "admin123")) {
        
        conn.setAutoCommit(false); // Start transaction
        
        // Check loan status and amount
        LoanInfo loanInfo = getLoanInfo(conn, loanId);
        if (loanInfo == null) {
            JOptionPane.showMessageDialog(this, "Loan not found");
            return;
        }
        
        if (!"Active".equals(loanInfo.status)) {
            JOptionPane.showMessageDialog(this, "Only Active loans can be paid");
            return;
        }
        
        // Calculate remaining balance after this payment
        double newBalance = loanInfo.remainingBalance - paymentAmount;
        
        if (newBalance < -0.01) { // Allow small rounding differences
            JOptionPane.showMessageDialog(this, 
                "Payment exceeds loan balance by ₱" + String.format("%,.2f", -newBalance));
            return;
        }
        
        // 3. Record payment
        try (PreparedStatement pst = conn.prepareStatement(
                "INSERT INTO payments (loan_id, amount, payment_date) " +
                "VALUES (?, ?, CURRENT_DATE())")) {
            pst.setInt(1, loanId);
            pst.setDouble(2, paymentAmount);
            pst.executeUpdate();
        }
        
        // 4. Update status if fully paid
        if (newBalance <= 0.01) { // Considered paid if balance <= 1 cent
            try (PreparedStatement pst = conn.prepareStatement(
                    "UPDATE loans SET status = 'Paid' WHERE id = ?")) {
                pst.setInt(1, loanId);
                pst.executeUpdate();
            }
        }
        
        conn.commit();
        JOptionPane.showMessageDialog(this, "Payment processed successfully!");
        
        // Refresh data
        refreshLoansTable();
        txtAmount.setText("");
        
    } catch (SQLException ex) {
        try {
            conn.rollback();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        JOptionPane.showMessageDialog(this, 
            "Error processing payment: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }


    }//GEN-LAST:event_btnAddPaymentActionPerformed

    private void cbLoansActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbLoansActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbLoansActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        DashboardFrame dbf = new DashboardFrame();
        dbf.setLocationRelativeTo(null);
        dbf.setVisible(true);
        this.setVisible(false);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PaymentFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddPayment;
    private javax.swing.JComboBox<String> cbLoans;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAmount;
    private javax.swing.JLabel lblPaymentDate;
    private javax.swing.JTable tblPayments;
    private javax.swing.JTextField txtAmount;
    // End of variables declaration//GEN-END:variables

    
    
    
    private void loadBorrowersToComboBox() {
    cbLoans.removeAllItems(); // Clear existing items
    cbLoans.addItem("-- Select Borrower --"); // Default option
    
    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/db_loan_system",
            "root",
            "admin123");
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT ID, Name FROM borrower ORDER BY Name")) {
        
        while (rs.next()) {
            // Add each borrower in "ID - Name" format
            cbLoans.addItem(rs.getInt("ID") + " - " + rs.getString("Name"));
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, 
            "Error loading borrowers: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
    private void refreshLoansTable() {
    DefaultTableModel model = (DefaultTableModel) tblPayments.getModel();
    model.setRowCount(0);
    
    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/db_loan_system",
            "root",
            "admin123");
         PreparedStatement pst = conn.prepareStatement(
             "SELECT l.id, b.Name, l.amount, l.interest_rate, l.term, " +
             "l.start_date, l.status " +
             "FROM loans l JOIN borrower b ON l.borrower_id = b.id " +
             "WHERE l.status = 'Active'")) {
        
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("Name"),
                "₱" + String.format("%,.2f", rs.getDouble("amount")),
                rs.getDouble("interest_rate") + "%",
                rs.getInt("term") + " months",
                rs.getDate("start_date"),
                rs.getString("status") // Just shows "Active"
            });
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
            "Error loading loans: " + ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
}
