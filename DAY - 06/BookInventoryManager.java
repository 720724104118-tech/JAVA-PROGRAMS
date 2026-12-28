class BookRecord {

    // Static variable
    static int totalBooks = 0;

    // Instance variables
    String isbn;
    String title;
    String author;

    // Static block
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println("-----------------------------------");
    }

    // Constructor
    BookRecord(String isbn, String title, String author) {

        this.isbn = isbn;
        this.title = title;
        this.author = author;

        totalBooks++;
    }

    // Display book details
    void display() {

        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("----------------------------");
    }

    // Static method
    static int getTotalBooks() {
        return totalBooks;
    }
}

public class BookInventoryManager {

    public static void main(String[] args) {

        System.out.println("ADDING BOOKS TO LIBRARY");
        System.out.println("============================");

        // Creating four book objects
        BookRecord b1 = new BookRecord(
                "ISBN101", "Java Programming", "James Gosling");

        BookRecord b2 = new BookRecord(
                "ISBN102", "Python Basics", "Guido van Rossum");

        BookRecord b3 = new BookRecord(
                "ISBN103", "C Programming", "Dennis Ritchie");

        BookRecord b4 = new BookRecord(
                "ISBN104", "Data Structures", "Mark Allen Weiss");

        // Display book details
        b1.display();
        b2.display();
        b3.display();
        b4.display();

        // Display total book count
        System.out.println("Total Books in Library: "
                + BookRecord.getTotalBooks());
    }
}
