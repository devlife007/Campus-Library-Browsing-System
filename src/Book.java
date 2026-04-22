public class Book {
    private String title;
    private String author;
    private boolean available;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }   // ADDED for completeness
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void borrow() {
        if (!available) {
            throw new BookNotAvailableException("Book is not available!");
        }
        available = false;
    }

    public void display() {
        System.out.println(title + " by " + author + " - " +
                (available ? "Available" : "Borrowed"));
    }
}