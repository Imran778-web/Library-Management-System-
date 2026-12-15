package service;

import java.util.ArrayList;
import java.util.List;
import model.LibraryItem;
import model.Book;
import model.Magazine;

/*
 * POLYMORPHISM:
 * The collection stores LibraryItem references. It can hold Book and
 * Magazine objects, and calls overridden methods through the parent type.
 */
public class LibraryService {
    private final ArrayList<LibraryItem> items = new ArrayList<>();

    public boolean addItem(LibraryItem item) {
        if (item == null || findItem(item.getItemId()) != null) return false;
        items.add(item);
        return true;
    }

    public List<LibraryItem> getAllItems() {
        return new ArrayList<>(items);
    }

    public LibraryItem findItem(String id) {
        if (id == null) return null;
        for (LibraryItem item : items) {
            if (item.getItemId().equalsIgnoreCase(id.trim())) return item;
        }
        return null;
    }

    public boolean updateBook(String id, String title, String author,
                              String category, int totalCopies) {
        LibraryItem item = findItem(id);
        if (!(item instanceof Book)) return false;
        try {
            item.setTitle(title);
            item.setAuthor(author);
            item.setTotalCopies(totalCopies);
            ((Book) item).setCategory(category);
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    public boolean deleteItem(String id) {
        LibraryItem item = findItem(id);
        if (item == null || item.getIssuedCopies() > 0) return false;
        return items.remove(item);
    }

    public boolean issueItem(String id) {
        LibraryItem item = findItem(id);
        return item != null && item.issueCopy();
    }

    public boolean returnItem(String id) {
        LibraryItem item = findItem(id);
        return item != null && item.returnCopy();
    }

    public int countItems() { return items.size(); }

    public int countAvailableCopies() {
        int count = 0;
        for (LibraryItem item : items) count += item.getAvailableCopies();
        return count;
    }

    // Demonstrates polymorphic method dispatch for every item subtype.
    public List<String> getPolymorphicDescriptions() {
        ArrayList<String> descriptions = new ArrayList<>();
        for (LibraryItem item : items) {
            descriptions.add(item.displayDetails());
        }
        return descriptions;
    }

    // Example data for a first run.
    public void loadSampleData() {
        addItem(new Book("B001", "Java Programming", "James Gosling",
                "Programming", 5, 5));
        addItem(new Book("B002", "Python Basics", "Guido van Rossum",
                "Programming", 3, 3));
        addItem(new Magazine("M001", "Science Today", "Science Press",
                12, 2, 2));
    }
}
