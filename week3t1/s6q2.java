class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println("Book '" + title + "' has been issued.");
        } else {
            System.out.println("Book '" + title + "' is already issued.");
        }
    }

    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println("Book '" + title + "' has been returned.");
        } else {
            System.out.println("Book '" + title + "' was not issued.");
        }
    }

    public void displayDetails() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author +
                           " | Status: " + (isIssued ? "Issued" : "Available"));
    }
}

public class s6q2 {
    public static void main(String[] args) {
        Book b1 = new Book("B101", "Effective Java", "Joshua Bloch");
        b1.displayDetails();
        b1.issueBook();
        b1.issueBook();
        b1.displayDetails();
        b1.returnBook();
        b1.displayDetails();
    }
}
