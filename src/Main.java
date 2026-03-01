import util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class Main 
{
    public static void main(String[] args) 
    {
        try {
            Connection conn = DBConnection.connect();
            
            if (conn != null) {
                System.out.println("Successed");
                conn.close(); 
            } else {
                System.out.println("Error");
            }
            
        } catch (SQLException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
            e.printStackTrace();
        }
    }
}