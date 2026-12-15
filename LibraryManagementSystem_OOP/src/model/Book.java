package model;

/*
 * INHERITANCE:
 * Book inherits common fields and methods from LibraryItem.
 */
public class Book extends LibraryItem {
    private String category;

    public Book(String itemId, String title, String author, String category,
                int totalCopies, int availableCopies) {
        super(itemId, title, author, totalCopies, availableCopies);
        this.category = category == null ? "" : category.trim();
    }

    public String getCategory() { return category; }

    public void setCategory(String category) {
        this.category = category == null ? "" : category.trim();
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    /*
     * POLYMORPHISM:
     * Book supplies its own implementation of displayDetails().
     */
    @Override
    public String displayDetails() {
        return "Book | " + getItemId() + " | " + getTitle()
                + " | " + getAuthor() + " | " + category;
    }
}
