public class Main {
    public static void main(String[] args) {
        Library library = new Library(5);
        Book b1 = new Book("1984", "George Orwell", 328, true);
        Book b2 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 180, true);
        Book b3 = new Book("To Kill a Mockingbird", "Harper Lee", 281, true);
        Book b4 = new Book("Pride and Prejudice", "Jane Austen", 279, true);
        Book b5 = new Book("Moby-Dick", "Herman Melville", 635, true);
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addBook(b4);
        library.addBook(b5);
        Reader r1 = new Reader("Kai", "Lipstick", "007");
        System.out.println("Available books:");
        library.printAvailableBooks();
        // borrow
        Book book = library.findBookByTitle("1984");
        if (book != null && book.isAvailable()) {
            book.borrow();
            r1.increaseBorrowedCount();
        }
        System.out.println("\nAfter borrow:");
        library.printAvailableBooks();
        // return
        if (book != null) {
            book.returnBook();
            r1.decreaseBorrowedCount();
        }
        System.out.println("\nAfter return:");
        library.printAvailableBooks();
    }
}