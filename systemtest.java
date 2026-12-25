import model.Book;
import model.InventoryItem;

public class SystemTest {
    public static void main(String[] args) {
        testBookBorrowAndReturn();
        testInventoryQuantityValidation();
        System.out.println("ALL STRUCTURED TESTS PASSED.");
    }

    private static void testBookBorrowAndReturn() {
        Book book = new Book(1, "978-0134685991", "Effective Java", "Joshua Bloch", "CS", 2, 2);
        book.borrowCopy();
        assertEqual(1, book.getAvailableCopies(), "Available copies after borrow");
        book.borrowCopy();
        assertEqual(0, book.getAvailableCopies(), "Available copies when empty");

        boolean threw = false;
        try {
            book.borrowCopy();
        } catch (IllegalStateException ex) {
            threw = true;
        }
        if (!threw) throw new AssertionError("Expected exception when borrowing unavailable book");

        book.returnCopy();
        assertEqual(1, book.getAvailableCopies(), "Available copies after return");
    }

    private static void testInventoryQuantityValidation() {
        InventoryItem chair = new InventoryItem(1, "MOLSA-FUR-010", "Office Chair", "HR", 10, "NEW");
        chair.updateQuantity(-4);
        assertEqual(6, chair.getQuantity(), "Quantity after issuing 4 items");

        boolean threw = false;
        try {
            chair.updateQuantity(-10);
        } catch (IllegalArgumentException ex) {
            threw = true;
        }
        if (!threw) throw new AssertionError("Expected exception for negative inventory quantity");
    }

    private static void assertEqual(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + " | Expected: " + expected + ", Got: " + actual);
        }
    }
}
