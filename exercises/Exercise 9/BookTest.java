class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void displayDetails() {
        System.out.println("Book Title: " + title + " | Author: " + author);
    }
}

public class BookTest {
    public static void main(String[] args) {
        Book myBook = new Book("Clean Code", "Robert C. Martin");
        myBook.displayDetails();
    }
}