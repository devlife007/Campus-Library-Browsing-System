public class Librarian extends Person {
        private String employeeId;
        public Librarian(String name, String id, String employeeId) {
            super(name, id);
            this.employeeId = employeeId;
        }
        public void addBook(Book book) {
            System.out.println("Librarian " + getName() + " added book: " + book.getTitle());
        }
        public void displayInfo() {
            System.out.println("Librarian: " + getName() + " (Employee ID: " + employeeId + ")");
        }
    }
