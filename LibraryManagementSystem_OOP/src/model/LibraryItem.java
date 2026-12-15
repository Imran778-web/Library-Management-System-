package model;

/*
 * ABSTRACTION:
 * LibraryItem is an abstract class. It defines common data and behaviour
 * for library items, while subclasses provide their own displayDetails().
 *
 * ENCAPSULATION:
 * Fields are private and are accessed through getters/setters.
 */
public abstract class LibraryItem {
    private final String itemId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public LibraryItem(String itemId, String title, String author,
                       int totalCopies, int availableCopies) {
        if (itemId == null || itemId.trim().isEmpty()) {
            throw new IllegalArgumentException("Item ID is required.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required.");
        }
        if (totalCopies < 1 || availableCopies < 0 || availableCopies > totalCopies) {
            throw new IllegalArgumentException("Invalid copy count.");
        }
        this.itemId = itemId.trim();
        this.title = title.trim();
        this.author = author == null ? "" : author.trim();
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public int getIssuedCopies() { return totalCopies - availableCopies; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void setAuthor(String author) {
        this.author = author == null ? "" : author.trim();
    }

    public void setTotalCopies(int totalCopies) {
        if (totalCopies < getIssuedCopies()) {
            throw new IllegalArgumentException("Total copies cannot be less than issued copies.");
        }
        if (totalCopies < 1) {
            throw new IllegalArgumentException("Total copies must be at least 1.");
        }
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies - getIssuedCopies();
    }

    public boolean issueCopy() {
        if (availableCopies <= 0) return false;
        availableCopies--;
        return true;
    }

    public boolean returnCopy() {
        if (availableCopies >= totalCopies) return false;
        availableCopies++;
        return true;
    }

    // Each child class must implement this method in its own way.
    public abstract String getItemType();
    public abstract String displayDetails();
}
