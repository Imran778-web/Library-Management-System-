package ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Book;
import model.LibraryItem;
import model.Magazine;
import service.LibraryService;

public class LibraryManagementGUI extends JFrame {
    private final LibraryService service = new LibraryService();

    private final JTextField idField = new JTextField();
    private final JTextField titleField = new JTextField();
    private final JTextField authorField = new JTextField();
    private final JTextField categoryField = new JTextField();
    private final JTextField copiesField = new JTextField();
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JTextField issueNumberField = new JTextField("1");

    private final JLabel summaryLabel = new JLabel(" ");
    private final DefaultTableModel tableModel;
    private final JTable table;

    public LibraryManagementGUI() {
        setTitle("OOP Based Library Management System");
        setSize(1180, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        service.loadSampleData();

        JLabel heading = new JLabel("LIBRARY MANAGEMENT SYSTEM (OOP)", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel form = new JPanel(new GridLayout(7, 2, 8, 9));
        form.setBorder(BorderFactory.createTitledBorder("Library Item Information"));
        addField(form, "Item Type:", typeBox);
        addField(form, "Item ID:", idField);
        addField(form, "Title:", titleField);
        addField(form, "Author / Publisher:", authorField);
        addField(form, "Category (Book):", categoryField);
        addField(form, "Total Copies:", copiesField);
        addField(form, "Issue Number (Magazine):", issueNumberField);

        String[] columns = {"Type", "Item ID", "Title", "Author/Publisher",
                "Category / Issue", "Total", "Available"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Library Records"));

        JPanel center = new JPanel(new GridLayout(1, 2, 12, 12));
        center.add(form);
        center.add(tableScroll);

        JButton addButton = new JButton("Add Item");
        JButton searchButton = new JButton("Search");
        JButton updateButton = new JButton("Update Book");
        JButton deleteButton = new JButton("Delete Item");
        JButton issueButton = new JButton("Issue Item");
        JButton returnButton = new JButton("Return Item");
        JButton clearButton = new JButton("Clear");
        JButton detailsButton = new JButton("Show Polymorphism Details");

        JPanel buttons = new JPanel(new GridLayout(2, 4, 8, 8));
        buttons.add(addButton); buttons.add(searchButton);
        buttons.add(updateButton); buttons.add(deleteButton);
        buttons.add(issueButton); buttons.add(returnButton);
        buttons.add(clearButton); buttons.add(detailsButton);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.add(buttons, BorderLayout.CENTER);
        bottom.add(summaryLabel, BorderLayout.SOUTH);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        root.add(heading, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        setContentPane(root);

        addButton.addActionListener(e -> addItem());
        searchButton.addActionListener(e -> searchItem());
        updateButton.addActionListener(e -> updateBook());
        deleteButton.addActionListener(e -> deleteItem());
        issueButton.addActionListener(e -> issueItem());
        returnButton.addActionListener(e -> returnItem());
        clearButton.addActionListener(e -> clearFields());
        detailsButton.addActionListener(e -> showPolymorphismDetails());

        typeBox.addActionListener(e -> updateTypeFields());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelectedItem();
        });

        updateTypeFields();
        refreshTable();
        setVisible(true);
    }

    private void addField(JPanel panel, String label, java.awt.Component component) {
        panel.add(new JLabel(label));
        panel.add(component);
    }

    private void updateTypeFields() {
        boolean magazine = "Magazine".equals(typeBox.getSelectedItem());
        categoryField.setEnabled(!magazine);
        issueNumberField.setEnabled(magazine);
    }

    private void addItem() {
        try {
            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            int copies = Integer.parseInt(copiesField.getText().trim());
            LibraryItem item;

            if ("Magazine".equals(typeBox.getSelectedItem())) {
                int issueNo = Integer.parseInt(issueNumberField.getText().trim());
                item = new Magazine(id, title, author, issueNo, copies, copies);
            } else {
                item = new Book(id, title, author, categoryField.getText().trim(),
                        copies, copies);
            }

            if (service.addItem(item)) {
                refreshTable();
                message("Item added successfully.");
                clearFields();
            } else {
                message("This Item ID already exists.");
            }
        } catch (NumberFormatException ex) {
            message("Enter valid numbers for Total Copies and Issue Number.");
        } catch (IllegalArgumentException ex) {
            message(ex.getMessage());
        }
    }

    private void searchItem() {
        LibraryItem item = service.findItem(idField.getText().trim());
        if (item == null) {
            message("Item not found.");
            return;
        }
        fillFields(item);
        message("Item found: " + item.displayDetails());
    }

    private void updateBook() {
        boolean updated = service.updateBook(idField.getText().trim(),
                titleField.getText().trim(), authorField.getText().trim(),
                categoryField.getText().trim(), parseCopies());
        if (updated) {
            refreshTable();
            message("Book updated successfully.");
        } else {
            message("Book not found, not a Book item, or invalid copy count.");
        }
    }

    private int parseCopies() {
        try { return Integer.parseInt(copiesField.getText().trim()); }
        catch (NumberFormatException ex) { return -1; }
    }

    private void deleteItem() {
        String id = idField.getText().trim();
        LibraryItem item = service.findItem(id);
        if (item == null) { message("Item not found."); return; }
        if (item.getIssuedCopies() > 0) {
            message("Return all issued copies before deleting this item.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete this item?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION && service.deleteItem(id)) {
            refreshTable();
            clearFields();
            message("Item deleted successfully.");
        }
    }

    private void issueItem() {
        if (service.issueItem(idField.getText().trim())) {
            refreshTable();
            LibraryItem item = service.findItem(idField.getText().trim());
            if (item != null) fillFields(item);
            message("Item issued. Available copies: " + item.getAvailableCopies());
        } else {
            message("Item not found or no copies available.");
        }
    }

    private void returnItem() {
        if (service.returnItem(idField.getText().trim())) {
            refreshTable();
            LibraryItem item = service.findItem(idField.getText().trim());
            if (item != null) fillFields(item);
            message("Item returned. Available copies: " + item.getAvailableCopies());
        } else {
            message("Item not found or all copies are already available.");
        }
    }

    private void showPolymorphismDetails() {
        StringBuilder text = new StringBuilder();
        for (String detail : service.getPolymorphicDescriptions()) {
            text.append(detail).append("\\n");
        }
        JTextArea area = new JTextArea(text.toString(), 10, 55);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Polymorphism: Each item displays its own details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void fillFields(LibraryItem item) {
        typeBox.setSelectedItem(item.getItemType());
        idField.setText(item.getItemId());
        titleField.setText(item.getTitle());
        authorField.setText(item.getAuthor());
        copiesField.setText(String.valueOf(item.getTotalCopies()));
        if (item instanceof Book) {
            categoryField.setText(((Book) item).getCategory());
        } else if (item instanceof Magazine) {
            issueNumberField.setText(String.valueOf(((Magazine) item).getIssueNumber()));
        }
        updateTypeFields();
    }

    private void loadSelectedItem() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String id = tableModel.getValueAt(row, 1).toString();
            LibraryItem item = service.findItem(id);
            if (item != null) fillFields(item);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (LibraryItem item : service.getAllItems()) {
            String extra = item instanceof Book ? ((Book) item).getCategory()
                    : "Issue " + ((Magazine) item).getIssueNumber();
            tableModel.addRow(new Object[]{item.getItemType(), item.getItemId(),
                    item.getTitle(), item.getAuthor(), extra,
                    item.getTotalCopies(), item.getAvailableCopies()});
        }
        summaryLabel.setText("  Total item types: " + service.countItems()
                + "     |     Available copies: " + service.countAvailableCopies());
    }

    private void clearFields() {
        idField.setText("");
        titleField.setText("");
        authorField.setText("");
        categoryField.setText("");
        copiesField.setText("");
        issueNumberField.setText("1");
        typeBox.setSelectedIndex(0);
        table.clearSelection();
        updateTypeFields();
    }

    private void message(String text) {
        JOptionPane.showMessageDialog(this, text);
    }
}
