package LoanDatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseHelper {
    
    public static Connection conn;
    
    public static void getConnection(){
        
        String url = "jdbc:mysql://localhost:3306/db_loan_system";
        String user = "root";
        String pass = "admin123";
        
        try {
            conn = DriverManager.getConnection(url,user,pass);
            
            if(conn != null){
                System.out.println("DATABASE CONNECTED");
            }
        } catch (SQLException ex) {
            System.getLogger(DatabaseHelper.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    } 

    public static ResultSet executeQuery(String select__from_borrower) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
