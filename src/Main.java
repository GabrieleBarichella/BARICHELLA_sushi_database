import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    static Database db = null;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        GetDatabase();
        StartUserInterface();
    }

    public static void StartUserInterface() {
        boolean next = true;
        int choice;
        while(next){
            PrintUserMenu();
            choice = GetInteger();
            switch(choice){
                case 1: System.out.println(db.selectAll()); break;
                case 2: InsertItem(); break;
                case 3: EditItem(); break;
                case 4: DeleteItem(); break;
                case 5: next = false; break;
                default: System.out.println("Invalid Action."); break;
            }
        }
    }

    public static void PrintUserMenu() {
        System.out.println("Actions:");
        System.out.println("1. Print Database");
        System.out.println("2. Insert Item");
        System.out.println("3. Edit Item");
        System.out.println("4. Delete Item");
        System.out.println("5. Quit");
    }

    public static int GetInteger() {
        int i = sc.nextInt();
        sc.nextLine();
        return i;
    }

    public static void InsertItem() {
        Dish params = GetParameters();
        if(db.insert(params.name, params.price, params.quantity))
            System.out.println("Dish inserted successfully");
    }

    public static void EditItem() {
        System.out.println("Insert dish id:");
        int id = GetInteger();
        Dish params = GetParameters();
        if(db.update(id, params.name, params.price, params.quantity))
            System.out.println("Dish updated successfully");
    }

    public static void DeleteItem() {
        System.out.println("Insert dish id:");
        int id = GetInteger();
        if(db.delete(id))
            System.out.println("Dish deleted successfully");
    }

    public static Dish GetParameters(){
        System.out.println("Insert dish name");
        String name = sc.nextLine();
        System.out.println("Insert dish price");
        float price = sc.nextFloat();
        sc.nextLine();
        System.out.println("Insert quantity");
        int quantity = sc.nextInt();
        sc.nextLine();

        return new Dish(name, price, quantity);
    }

    public static void GetDatabase() {
        try {
            db = Database.getInstance();
        }
        catch (SQLException e) {
            System.err.println("Database connection Error: " + e.getMessage());
            System.exit(-1);
        }
    }
}
