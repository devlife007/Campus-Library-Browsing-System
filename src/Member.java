public class Member extends Person {
        private String memberId;
        private double fine;
        private String borrowedBookTitle;
        private int daysLeft;
        public Member(String name, String id, String memberId) {
            super(name, id);
            this.memberId = memberId;
            this.fine = 0;
            this.borrowedBookTitle = null;
            this.daysLeft = 0;
        }
        public String getMemberId() { return memberId; }
        public double getFine() { return fine; }
        public boolean hasBorrowed() { return borrowedBookTitle != null; }
        public String getBorrowedBook() { return borrowedBookTitle; }

        public void borrowBook(String bookTitle) {
            this.borrowedBookTitle = bookTitle;
            this.daysLeft = 7;
        }

        public void returnBook(boolean isLate) {
            this.borrowedBookTitle = null;
            if (isLate) {
                fine += 5000;
                System.out.println("Late return! Fine added: 5000 Rwf");
            }
        }

        public void payFine(double amount) {
            if (amount > 0 && amount <= fine) {
                fine -= amount;
                System.out.println("Paid amount" + amount + ". Remaining fine: " + fine +"Rwf");
            } else {
                System.out.println("Invalid payment amount.");
            }
        }

        public void displayInfo() {
            System.out.println("Member: " + getName() + " (" + memberId + ")");
            System.out.println("Fine balance:" + fine + "Rwf");
            if (hasBorrowed()) {
                System.out.println("Borrowed: " + borrowedBookTitle + " (Days left: " + daysLeft + ")");
            } else {
                System.out.println("No books borrowed.");
            }
        }

        public void reduceDaysLeft() { if (daysLeft > 0) daysLeft--; }
        public boolean isLate() { return daysLeft < 0; }
    }
