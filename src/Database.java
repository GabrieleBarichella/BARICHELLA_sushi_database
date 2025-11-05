import java.sql.*;

public class Database {

    private Connection connection;
    private static Database instance = null;

    private Database() throws SQLException {
        String url = "jdbc:sqlite:database/sushi.db";
        connection = DriverManager.getConnection(url);
        System.out.println("Database connection established");
    }

    public static Database getInstance() throws SQLException {
        if(instance == null)
            instance = new Database();
        return instance;
    }

    public String selectAll() {

        checkConnection();
        String result = "";
        String query = "SELECT * FROM menu";

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet dishes = statement.executeQuery();
            while(dishes.next()) {
                result += dishes.getString("id") + "\t";
                result += dishes.getString("dish") + "\t";
                result += dishes.getString("price") + "\t";
                result += dishes.getString("quantity") + "\t\n";
            }
        } catch (SQLException e) {
            System.err.println("Query error");
            return null;
        }

        return result;
    }

    public String selectById(int id) {

        checkConnection();
        String query = "SELECT * FROM menu WHERE id = ?";
        String result = "";

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet dish = statement.executeQuery();
            result += dish.getString("id") + "\t";
            result += dish.getString("dish") + "\t";
            result += dish.getString("price") + "\t";
            result += dish.getString("quantity") + "\t\n";
        }
        catch (SQLException e) {
            System.err.println("Query error");
            return null;
        }

        return result;
    }

    public boolean insert(String dish, float price, int quantity) {

        checkConnection();
        String query = "INSERT INTO menu(dish, price, quantity) VALUES (?, ?, ?)";

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, dish);
            statement.setFloat(2, price);
            statement.setInt(3, quantity);
            statement.executeUpdate();
        }
        catch (SQLException e) {
            System.err.println("Query error");
            return false;
        }

        return true;
    }

    public boolean update(int id, String dish, float price, int quantity) {

        checkConnection();
        String query = "UPDATE menu SET dish = ?, price = ?, quantity = ? WHERE id = ?";

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, dish);
            statement.setFloat(2, price);
            statement.setInt(3, quantity);
            statement.setInt(4, id);
            statement.executeUpdate();
        }
        catch (SQLException e) {
            System.err.println("Query error");
            return false;
        }

        return true;
    }

    public boolean delete(int id) {

        checkConnection();
        String query = "DELETE FROM menu WHERE id = ?";

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
        }
        catch (SQLException e) {
            System.err.println("Query error");
            return false;
        }

        return true;
    }

    public boolean checkConnection(){
        try {
            if(connection == null || !connection.isValid(5)) {
                System.err.println("Connection error");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Connection error");
            return false;
        }
        return true;
    }
}
