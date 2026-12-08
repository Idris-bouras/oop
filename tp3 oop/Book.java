public class Book {

    private String title;
    private String author;
    private double price;
    private int year;
    private int page;     //task 1

    // 2. Static Attribute (Shared by all objects)
    private static int bookCount = 0;

    // 3. Default Constructor
    public Book() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 1.0;
        this.year = 2026;
        this.page = 0;     //task 1
        bookCount++;
    }

    // 4. Parameterized Constructor (with validation)
    public Book(String title, String author, double price, int year, int page) {
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 1.0;
        this.year = 2026;
        this.page = 0;

        setTitle(title);
        setAuthor(author);
        setPrice(price);
        setYear(year);
        setPage(page);     //task 1 
        bookCount++;
    }

    // 5. Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public int getPage() {      //task 1
        return page;
    }

    public static int getBookCount() {
        return bookCount;
    }

    // 6. Setters with Validation
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Invalid title. Keeping previous value.");
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        } else {
            System.out.println("Invalid author. Keeping previous value.");
        }
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Must be > 0.");
        }
    }

    public void setYear(int year) {
        if (year > 1400 && year <= 2026) {
            this.year = year;
        } else {
            System.out.println("Invalid year. Must be > 1 and <= 2026.");
        }
    }

    public void setPage(int page) {
        if (page > 0) {
            this.page = page;
        } else {
            System.out.println("Invalid page count. Must be > 0.");
        }
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price + " DA");
        System.out.println("Year: " + year);
        System.out.println("Pages: " + page);       //task 1
        System.out.println("---------------------------");
    }

    // 8. Behavior with Logic
    public boolean isRecent() {
        return year >= 2020;
    }

    // 9. Static Behavior
    public static void resetCounter() {
        bookCount = 0;
        System.out.println("Book counter has been reset.");
    }

    public boolean islongbook() {
        return page > 300;
    }

    public Book(String title, String author) {
        this(title, author, 1.0, 2026, 266);
    }
}
