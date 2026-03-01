package dao;
import java.sql.*;
import util.DBConnection;

public class EmployeeDAO 
{
    
    public static boolean login(String login, String password) 
    {

        String sql = "SELECT * FROM Employee WHERE login = ? AND password = ?";  //скюл запрос

        try (Connection conn = DBConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, login);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            return rs.next();
        } 
        catch (SQLException e) 
        {
            System.out.println("Ошибка авторизации: " + e.getMessage());
            return false;
        }
    }
}

//частичный доступ к информации клиенты, администратирования клиента (заблокировать карту)
// у клиента только доступ к его карте, просмотр данных карты
