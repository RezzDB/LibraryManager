package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

public class MainFrame extends JFrame {
    private final Library library = new Library();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Title", "Author", "Year", "Genre", "Status"}, 0) {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(model);

    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JTextField issueField = new JTextField();
    private final JTextField titleField = new JTextField();
    private final JTextField authorField = new JTextField();
    private final JTextField yearField = new JTextField();
    private final JComboBox<String> genreBox = new JComboBox<>(new String[]{
            "Fiction", "Non-Fiction", "Science", "History", "Fantasy", "Biography", "Other"});
    private final JTextField searchField = new JTextField(20);
    private String keyword = "";

    public MainFrame() {
        super("Personal Library Manager");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.add(new JLabel("Type:"));
        form.add(typeBox);
        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Author:"));
        form.add(authorField);
        form.add(new JLabel("Year:"));
        form.add(yearField);
        form.add(new JLabel("Genre:"));
        form.add(genreBox);
        form.add(new JLabel("Issue Number (magazine):"));
        form.add(issueField);

        typeBox.addActionListener(e -> {
            boolean magazine = "Magazine".equals(typeBox.getSelectedItem());
            authorField.setEnabled(!magazine);
            genreBox.setEnabled(!magazine);
            issueField.setEnabled(magazine);
        });
        issueField.setEnabled(false);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                showSelectedItem();
            }
        });

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchItems());
        searchField.addActionListener(e -> searchItems());
        JButton clearSearchButton = new JButton("Clear");
        clearSearchButton.addActionListener(e -> clearSearch());
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search title/author:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearSearchButton);

        JPanel center = new JPanel(new BorderLayout());
        center.add(searchPanel, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            if ("Magazine".equals(typeBox.getSelectedItem())) {
                addMagazine();
            } else {
                addBook();
            }
        });
        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> updateItem());
        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteItem());
        JButton borrowButton = new JButton("Borrow");
        borrowButton.addActionListener(e -> borrowItem());
        JButton returnButton = new JButton("Return");
        returnButton.addActionListener(e -> returnItem());
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(borrowButton);
        buttons.add(returnButton);

        add(form, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        refreshTable();
    }

    private void addBook() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            Book book = new Book(titleField.getText(), authorField.getText(),
                    year, (String) genreBox.getSelectedItem());
            library.add(book);
            refreshTable();
            clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addMagazine() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            int issue = Integer.parseInt(issueField.getText().trim());
            Magazine magazine = new Magazine(titleField.getText(), year, issue);
            library.add(magazine);
            refreshTable();
            clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year and issue number must be whole numbers.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateItem() {
        LibraryItem selected = selectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            LibraryItem updated;
            if ("Magazine".equals(typeBox.getSelectedItem())) {
                int issue = Integer.parseInt(issueField.getText().trim());
                updated = new Magazine(titleField.getText(), year, issue);
            } else {
                updated = new Book(titleField.getText(), authorField.getText(),
                        year, (String) genreBox.getSelectedItem());
            }
            library.update(selected.getId(), updated);
            refreshTable();
            clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year and issue number must be whole numbers.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteItem() {
        LibraryItem selected = selectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete this item?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            library.remove(selected.getId());
            refreshTable();
            clearForm();
        }
    }

    private void borrowItem() {
        LibraryItem selected = selectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Borrower's name:");
        if (name == null) {
            return;
        }
        try {
            selected.borrow(name);
            refreshTable();
        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void returnItem() {
        LibraryItem selected = selectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            selected.returnItem();
            refreshTable();
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchItems() {
        keyword = searchField.getText();
        refreshTable();
    }

    private void clearSearch() {
        searchField.setText("");
        keyword = "";
        refreshTable();
    }

    private LibraryItem selectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return library.search(keyword).get(row);
    }

    private void showSelectedItem() {
        LibraryItem item = selectedItem();
        titleField.setText(item.getTitle());
        yearField.setText(String.valueOf(item.getYear()));
        if (item instanceof Magazine magazine) {
            typeBox.setSelectedItem("Magazine");
            issueField.setText(String.valueOf(magazine.getIssueNumber()));
        } else {
            typeBox.setSelectedItem("Book");
            authorField.setText(item.getAuthor());
            genreBox.setSelectedItem(item.getGenre());
        }
    }

    private void clearForm() {
        typeBox.setSelectedIndex(0);
        issueField.setText("");
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (LibraryItem item : library.search(keyword)) {
            model.addRow(new Object[]{item.getTitle(), item.getAuthor(),
                    item.getYear(), item.getGenre(), item.getStatus()});
        }
    }
}