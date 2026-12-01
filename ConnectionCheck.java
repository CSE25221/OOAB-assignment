import java.sql.Connection;
import java.sql.SQLException;
import com.bank.db.DatabaseConnection;

public class ConnectionCheck {
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("Connected to BankSystemDB: " + !conn.isClosed());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}