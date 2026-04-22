public class Librarian extends Person {
    private String employeeId;
    public Librarian(String name, String id, String employeeId) {
        super(name, id);
        this.employeeId = employeeId;
    }
    public void displayInfo() {
        System.out.println("Librarian: " + getName());
    }
}