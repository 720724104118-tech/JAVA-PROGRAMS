import java.util.ArrayList;

class LibraryItemRecord {

    int id;
    String title;
    int year;

    // Static variable to count total objects created
    static int totalItems = 0;

    // Full constructor
    LibraryItemRecord(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;

        totalItems++;

        System.out.println("Library item created: " + title);
    }

    // Placeholder constructor
    LibraryItemRecord() {
        this(0, "Not Available", 0);
    }

    // Copy constructor
    LibraryItemRecord(LibraryItemRecord other) {
        this(other.id, other.title, other.year);
    }

    void display() {
        System.out.println("Item ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double calculateLateFee(int days) {
        return 0;
    }

    boolean canBeBorrowed() {
        return true;
    }
}

// Book inherits LibraryItemRecord
class LibraryBook extends LibraryItemRecord {

    String author;
    int pages;

    // Full constructor
    LibraryBook(int id, String title, int year,
                String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;
    }

    // Placeholder constructor
    LibraryBook() {
        super();
        author = "Not Available";
        pages = 0;
    }

    // Copy constructor
    LibraryBook(LibraryBook other) {
        super(other);
        author = other.author;
        pages = other.pages;
    }

    @Override
    void display() {
        super.display();

        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    // Book late fee: Rs. 2 per day
    @Override
    double calculateLateFee(int days) {
        return days * 2.0;
    }
}

// ReferenceBook inherits LibraryBook
class ReferenceLibraryBook extends LibraryBook {

    int edition;
    boolean isRestricted;

    // Full constructor
    ReferenceLibraryBook(int id, String title, int year,
                         String author, int pages,
                         int edition, boolean isRestricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    // Placeholder constructor
    ReferenceLibraryBook() {
        super();
        edition = 0;
        isRestricted = true;
    }

    // Copy constructor
    ReferenceLibraryBook(ReferenceLibraryBook other) {
        super(other);
        edition = other.edition;
        isRestricted = other.isRestricted;
    }

    @Override
    void display() {
        super.display();

        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    // Reference books cannot be borrowed
    @Override
    boolean canBeBorrowed() {
        return false;
    }

    @Override
    double calculateLateFee(int days) {
        return 0;
    }
}

// Magazine inherits LibraryItemRecord
class LibraryMagazine extends LibraryItemRecord {

    int issueNumber;
    String publisher;

    // Full constructor
    LibraryMagazine(int id, String title, int year,
                    int issueNumber, String publisher) {

        super(id, title, year);

        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    // Placeholder constructor
    LibraryMagazine() {
        super();
        issueNumber = 0;
        publisher = "Not Available";
    }

    // Copy constructor
    LibraryMagazine(LibraryMagazine other) {
        super(other);
        issueNumber = other.issueNumber;
        publisher = other.publisher;
    }

    @Override
    void display() {
        super.display();

        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    // Magazine late fee: Rs. 1 per day
    @Override
    double calculateLateFee(int days) {
        return days * 1.0;
    }
}

public class LibraryManagementManager {

    public static void main(String[] args) {

        // Create different library items

        LibraryBook book1 = new LibraryBook(
            101, "Java Programming", 2024,
            "James Gosling", 450
        );

        // Placeholder book
        LibraryBook book2 = new LibraryBook();

        // Reference book
        ReferenceLibraryBook referenceBook =
            new ReferenceLibraryBook(
                102, "Computer Science Encyclopedia", 2023,
                "John Smith", 800, 3, true
            );

        // Magazine
        LibraryMagazine magazine = new LibraryMagazine(
            103, "Technology Today", 2025,
            25, "Tech Publications"
        );

        // Duplicate an existing book
        LibraryBook copiedBook = new LibraryBook(book1);

        // Store all items in one collection
        ArrayList<LibraryItemRecord> items = new ArrayList<>();

        items.add(book1);
        items.add(book2);
        items.add(referenceBook);
        items.add(magazine);
        items.add(copiedBook);

        int delayDays = 5;

        System.out.println("\n===== LIBRARY MANAGEMENT REPORT =====");

        for (LibraryItemRecord item : items) {

            System.out.println("\n-----------------------------");

            item.display();

            System.out.println("Late Days: " + delayDays);

            if (item.canBeBorrowed()) {

                System.out.println(
                    "Late Fee: Rs. " +
                    item.calculateLateFee(delayDays)
                );

            } else {

                System.out.println(
                    "Borrowing Status: Not Allowed"
                );

                System.out.println(
                    "Late Fee: Rs. 0.0"
                );
            }
        }

        // Print total number of created objects
        System.out.println("\n===== TOTAL LIBRARY ITEMS =====");

        System.out.println(
            "Total Items Created: " +
            LibraryItemRecord.totalItems
        );
    }
}
