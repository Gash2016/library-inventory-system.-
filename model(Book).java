package model;

public class Book {
    private int bookId;
    private String isbn;
    private String title;
    private String author;
    private String category;
    private int totalCopies;
    private int availableCopies;

    public Book(int bookId, String isbn, String title, String author, String category, int totalCopies, int availableCopies) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public boolean canBorrow() {
        return availableCopies > 0;
    }

    public void borrowCopy() {
        if (!canBorrow()) {
            throw new IllegalStateException("No copies available for: " + title);
        }
        availableCopies--;
    }

    public void returnCopy() {
        if (availableCopies >= totalCopies) {
            throw new IllegalStateException("All copies already returned for: " + title);
        }
        availableCopies++;
    }

    public int getBookId() { return bookId; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public int getAvailableCopies() { return availableCopies; }
    public int getTotalCopies() { return totalCopies; }

    @Override
    public String toString() {
        return String.format("[%d] %s by %s (Available: %d/%d)", bookId, title, author, availableCopies, totalCopies);
    }
}
