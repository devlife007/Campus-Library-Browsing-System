import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Integer, Book> books = new HashMap<>();

        books.put(1, new Book("Pride and Prejudice", "Jane Austen"));
        books.put(2, new Book("War and Peace", "Leo Tolstoy"));
        books.put(3, new Book("Available", "George Orwell"));

        // Using Set to store unique member IDs (no duplicates allowed)
        Set<String> memberIds = new HashSet<>();

        Member member = new Member("Gisele", "001", "M001");
        memberIds.add("M001");

        int choice;

        do {
            System.out.println("MENU :");
            System.out.println("1. Show all books");
            System.out.println("2. Borrow a book");
            System.out.println("3. Return a book");
            System.out.println("4. View my info");
            System.out.println("5. Pay fine");
            System.out.println("6. Remove a book (Map remove demo)");
            System.out.println("7. Remove a member ID (Set remove demo)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(" Library Books:");
                    for (Map.Entry<Integer, Book> entry : books.entrySet()) {
                        System.out.print(entry.getKey() + ". ");
                        entry.getValue().display();
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter book ID to borrow: ");
                        int id = scanner.nextInt();

                        Book book = books.get(id);

                        if (book == null) {
                            System.out.println("Invalid book ID");
                            break;
                        }

                        member.borrowBook(book);
                        System.out.println("Borrowed successfully!");

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter book ID to return: ");
                    int idReturn = scanner.nextInt();
                    Book bookReturn = books.get(idReturn);
                    if (bookReturn == null) {
                        System.out.println("Invalid book ID");
                        break;
                    }
                    System.out.print("Late? 1=Yes 0=No: ");
                    boolean isLate = scanner.nextInt() == 1;
                    member.returnBook(bookReturn, isLate);
                    break;

                case 4:
                    member.displayInfo();
                    break;

                case 5:
                    try {
                        System.out.print("Enter amount to pay: ");
                        double amount = scanner.nextDouble();
                        member.payFine(amount);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    // DEMONSTRATES REMOVE OPERATION ON MAP
                    System.out.print("Enter book ID to remove from library: ");
                    int removeId = scanner.nextInt();
                    Book removedBook = books.remove(removeId);
                    if (removedBook != null) {
                        System.out.println("Removed book: " + removedBook.getTitle());
                    } else {
                        System.out.println("Book ID not found.");
                    }
                    break;

                case 7:
                    // DEMONSTRATES REMOVE OPERATION ON SET
                    System.out.print("Enter member ID to remove from set: ");
                    String removeMemberId = scanner.next();
                    if (memberIds.remove(removeMemberId)) {
                        System.out.println("Member ID " + removeMemberId + " removed from set.");
                    } else {
                        System.out.println("Member ID not found in set.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}