import model.Book;
import model.InventoryItem;
import service.LibraryInventoryService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/molsa_library_inventory";
        String user = "root";
        String password = "your_password";

        LibraryInventoryService service = new LibraryInventoryService(url, user, password);

        try {
            System.out.println("=== MoLSA Library Books ===");
            List<Book> books = service.listAllBooks();
            for (Book b : books) {
                System.out.println(b);
            }

            System.out.println("\n=== IT Directorate Inventory ===");
            List<InventoryItem> items = service.listInventoryByDepartment("IT Directorate");
            for (InventoryItem item : items) {
                System.out.println(item);
            }
        } catch (Exception e) {
            System.err.println("Database error: " + e.getMessage());
        }
    }
}
