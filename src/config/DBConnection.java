package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
public class DBConnection {
    private static DBConnection insatnce;
    private static final String URL ="jdbc:mysql://localhost:3306/library_system";
    
//        private static final String URL ="jdbc:mysql://localhost:3306/dbname?useSSL=false&serverTimezone=UTC";

    private static final String USER ="root";
    private static final String PASSWORD = "";
    private Connection conn;
    
    private DBConnection(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
//            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, (String) null, ex);

        }
        
    }
    
    public static DBConnection getInstance(){
        if(insatnce ==null)
            insatnce = new DBConnection();
        return insatnce;
        
    }
    
    public synchronized Connection getConnection() throws SQLException {
        if(conn == null ||conn.isClosed()){
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return conn;
    }
    
    public synchronized void closeConnection() throws SQLException{
        if(conn !=null){
            if(!conn.isClosed()){
                conn.close();
            }
        }
    }
    
    
}
