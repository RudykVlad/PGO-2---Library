public class Book {
    private String title;
    private String author;
    private int pageCount;
    private boolean available;
    public Book(String title, String author, int pageCount, boolean available) {
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
        this.available = available;
    }
    public void printInfo() {
        System.out.println(title + " - " + author + " | pages: " + pageCount +
                " | " + (available ? "available" : "not available"));
    }
    public void borrow() {
        if (available) {
            available = false;
            System.out.println("You borrowed: " + title);
        } else {
            System.out.println("Book already taken");
        }
    }
    public void returnBook() {
        available = true;
        System.out.println("Returned: " + title);
    }
    public boolean isAvailable() {
        return available;
    }
    public String getTitle() {
        return title;
    }
}