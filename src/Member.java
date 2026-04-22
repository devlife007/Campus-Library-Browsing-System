import java.util.ArrayList;
import java.util.List;

public class Member extends Person {

    private String memberId;
    private double fine;

    // Using List because one member can borrow MANY books (One-to-Many relationship)
    private List<Book> borrowedBooks;

    public Member(String name, String id, String memberId) {
        super(name, id);
        this.memberId = memberId;
        this.fine = 0;
        this.borrowedBooks = new ArrayList<>();
    }

    public void borrowBook(Book book) {
        if (borrowedBooks.contains(book)) {
            throw new AlreadyBorrowedException("You already borrowed this book!");
        }

        book.borrow();
        borrowedBooks.add(book);
    }

    public void returnBook(Book book, boolean isLate) {
        if (!borrowedBooks.contains(book)) {
            System.out.println("You did not borrow this book.");
            return;
        }

        borrowedBooks.remove(book);
        book.setAvailable(true);

        if (isLate) {
            fine += 5000;
            System.out.println("Late return! Fine added: 5000 Rwf");
        }
    }

    public void payFine(double amount) {
        if (amount <= 0 || amount > fine) {
            throw new InvalidPaymentException("Invalid payment amount!");
        }

        fine -= amount;
        System.out.println("Remaining fine: " + fine);
    }

    public void displayInfo() {
        System.out.println("Member: " + getName());
        System.out.println("Borrowed Books:");
        for (Book b : borrowedBooks) {
            System.out.println("- " + b.getTitle());
        }
        System.out.println("Fine: " + fine);
    }
}