import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book book1 = new Book("1. Pride and Prejudice", "Jane Austen");
        Book book2 = new Book("2. War and Peace", "Leo Tolstoy");
        Member member = new Member("Gisele", "001", "M001");
        Librarian librarian = new Librarian("Mr. Mugisha", "002", "E001");
        librarian.displayInfo();

        int choice;
        do {
            System.out.println(" CAMPUS LIBRARY BROWSING SYSTEM :");
            System.out.println("1. Show all books");
            System.out.println("2. Borrow a book");
            System.out.println("3. Return a book");
            System.out.println("4. View my info");
            System.out.println("5. Pay fine");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Books :");
                    book1.display();
                    book2.display();
                    break;
                case 2:
                    try {
                        System.out.print("Which book? (1 or 2): ");
                        int bookChoice = scanner.nextInt();
                        scanner.nextLine();

                        Book selected = null;

                        if (bookChoice == 1) selected = book1;
                        else if (bookChoice == 2) selected = book2;
                        else {
                            System.out.println("Invalid choice.");
                            break;
                        }
                        selected.borrow();

                        member.borrowBook(selected.getTitle());

                        System.out.println("Borrowed successfully!");

                    } catch (AlreadyBorrowedException e) {
                        System.out.println(e.getMessage());

                    } catch (BookNotAvailableException e) {
                        System.out.println(e.getMessage());

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        scanner.nextLine();
                    }
                    break;
                case 3:
                    if (!member.hasBorrowed()) {
                        System.out.println("You haven't borrowed any book.");
                        break;
                    }
                    System.out.print("Did you return late? (1 for Yes, 0 for No): ");
                    int late = scanner.nextInt();
                    scanner.nextLine();
                    boolean isLate = (late == 1);
                    String borrowedTitle = member.getBorrowedBook();
                    if (borrowedTitle.equals(book1.getTitle())) book1.setAvailable(true);
                    else if (borrowedTitle.equals(book2.getTitle())) book2.setAvailable(true);
                    member.returnBook(isLate);
                    System.out.println("Book returned. Thank you!");
                    break;
                case 4:
                    member.displayInfo();
                    break;
                case 5:
                    try {
                        System.out.println("Current fine: " + member.getFine() + " Rwf");

                        System.out.print("Enter amount to pay: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();

                        member.payFine(amount);

                    } catch (InvalidPaymentException e) {
                        System.out.println(e.getMessage());

                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        scanner.nextLine();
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