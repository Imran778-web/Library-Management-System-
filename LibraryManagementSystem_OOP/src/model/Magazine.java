package model;

/*
 * INHERITANCE + POLYMORPHISM:
 * Magazine is another LibraryItem subtype and overrides the same methods
 * differently from Book.
 */
public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String itemId, String title, String publisher,
                    int issueNumber, int totalCopies, int availableCopies) {
        super(itemId, title, publisher, totalCopies, availableCopies);
        if (issueNumber < 1) throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber < 1) throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    @Override
    public String displayDetails() {
        return "Magazine | " + getItemId() + " | " + getTitle()
                + " | Publisher: " + getAuthor() + " | Issue: " + issueNumber;
    }
}
