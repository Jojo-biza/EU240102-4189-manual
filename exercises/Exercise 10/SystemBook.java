import java.util.HashMap;
import java.util.Map;

class SystemBook {
    private String title;
    private boolean isBorrowed;

    public SystemBook(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    public String getTitle() { return title; }
    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean status) { this.isBorrowed = status; }
}

class Library {
    private Map<String, SystemBook> collection = new HashMap<>();

    public void addAsset(SystemBook book) {
        collection.put(book.getTitle(), book);
    }

    public void borrowAsset(String title) {
        SystemBook book = collection.get(title);
        if (book != null && !book.isBorrowed()) {
            book.setBorrowed(true);
            System.out.println("You successfully checked out: " + title);
        } else {
            System.out.println("Sorry, " + title + " is unavailable.");
        }
    }
}