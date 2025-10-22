import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        Database db = null;

        try {
            db = new Database();
        }
        catch (SQLException e) {
            System.err.println("Database connection Error: " + e.getMessage());
            System.exit(-1);
        }

        System.out.println(db.selectAll());
    }
}
