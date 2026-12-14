class Book {

    int bookId;
    String title;
    String author;

    // One argument
    Book(int bookId) {
        this(bookId, "Unknown");
    }

    // Two arguments
    Book(int bookId, String title) {
        this(bookId, title, "Unknown");
    }

    // Three arguments
    Book(int bookId, String title, String author) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    void display() {

        System.out.println(bookId + " - " +
                title + " - " + author);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    // Borrow one book
    void borrow(Book b) {

        System.out.println(name + " borrowed: " + b.title);
    }

    // Borrow one book for specified days
    void borrow(Book b, int days) {

        System.out.println(name + " borrowed: " +
                b.title + " for " + days + " days");
    }

    // Borrow multiple books
    void borrow(Book... books) {

        System.out.println(name + " borrowed multiple books:");

        for (Book b : books) {
            System.out.println(b.title);
        }
    }

    // Fine for integer days
    long calculateFine(int days) {

        return Math.max(0L, (long) days * 5);
    }

    // Fine for milliseconds
    long calculateFine(long milliseconds) {

        if (milliseconds <= 0) {
            return 0;
        }

        // Convert milliseconds into overdue days
        long days = milliseconds / 86400000L +
                (milliseconds % 86400000L == 0 ? 0 : 1);

        return days * 5;
    }

    // Fine for premium or normal members
    long calculateFine(int days,
                       boolean isPremiumMember) {

        if (days <= 0) {
            return 0;
        }

        long rate = isPremiumMember ? 2 : 5;

        return days * rate;
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James");
        Book b2 = new Book(102, "Python");
        Book b3 = new Book(103);

        Member m = new Member("Arun");

        // Borrow one book
        m.borrow(b1);

        // Borrow with days
        m.borrow(b2, 10);

        // Borrow multiple books
        m.borrow(b1, b2, b3);

        // Widening example
        // 3L is long, so calculateFine(long) is selected
        System.out.println("Fine: Rs. " +
                m.calculateFine(3L));

        // Integer overload
        System.out.println("Fine: Rs. " +
                m.calculateFine(5));

        // Premium member overload
        System.out.println("Premium Fine: Rs. " +
                m.calculateFine(5, true));

        // Milliseconds overload
        System.out.println("Fine: Rs. " +
                m.calculateFine(172800000L));

        // Varargs with array
        Book[] books = {b1, b2, b3};
        m.borrow(books);
    }
}
