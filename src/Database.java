import java.rmi.ServerError;
import java.sql.*;

public class Database {

    private Connection connection;

    public Database() throws SQLException {
        String url = "jdbc:sqlite:database/sushi.db";
        connection = DriverManager.getConnection(url);
        System.out.println("Database connection established");
    }

    public String selectAll() {
        String result = "";

        try {
            if(connection == null || !connection.isValid(5)) {
                System.err.println("Connection error");
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Connection error");
            return null;
        }

        String query = "SELECT * FROM menu";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet dishes = statement.getResultSet();
            while(dishes.next()) {
                result += dishes.getString("id") + "\t";
                result += dishes.getString("dish") + "\t";
                result += dishes.getString("price") + "\t";
                result += dishes.getString("quantity") + "\t";
            }
        } catch (SQLException e) {
            System.err.println("Query error");
            return null;
        }

        return result;
    }
}
