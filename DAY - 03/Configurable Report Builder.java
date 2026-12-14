class Report {

    String title;
    String author;
    int pages;
    String format;
    boolean colour;

    // a) Telescoping constructors

    Report(String title) {
        this(title, "Unknown");
    }

    Report(String title, String author) {
        this(title, author, 1);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    Report(String title, String author,
           int pages, String format) {

        this(title, author, pages, format, false);
    }

    Report(String title, String author,
           int pages, String format, boolean colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // b) Static factory methods

    static Report quick(String title) {

        return new Report(title);
    }

    static Report full(String title, String author,
                       int pages) {

        return new Report(title, author, pages);
    }

    // c) Nested Builder class

    static class Builder {

        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        boolean colour = false;

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }

        Report build() {

            return new Report(title, author,
                    pages, format, colour);
        }
    }

    void display() {

        System.out.println(title + " | " +
                author + " | " + pages + " | " +
                format + " | " + colour);
    }

    public static void main(String[] args) {

        // Approach A
        Report r1 = new Report(
                "Java Report", "Arun", 10,
                "PDF", true);

        // Approach B
        Report r2 = Report.full(
                "Java Report", "Arun", 10);

        // Approach C
        Report r3 = new Report.Builder("Java Report")
                .author("Arun")
                .pages(10)
                .format("PDF")
                .colour(true)
                .build();

        r1.display();
        r2.display();
        r3.display();
    }
}

/*
Builder Pattern is preferred when there are many optional fields.

Reasons:
1. More readable.
2. Avoids many constructors.
3. Easy to set optional values.
4. Reduces confusion about argument order.
*/
