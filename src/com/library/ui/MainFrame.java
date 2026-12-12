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
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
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
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        LibraryItem selected = library.getAll().get(row);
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
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item first.",
                    "Nothing selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete this item?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            library.remove(library.getAll().get(row).getId());
            refreshTable();
            clearForm();
        }
    }

    private void showSelectedItem() {
        LibraryItem item = library.getAll().get(table.getSelectedRow());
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
        for (LibraryItem item : library.getAll()) {
            model.addRow(new Object[]{item.getTitle(), item.getAuthor(),
                    item.getYear(), item.getGenre(), item.getStatus()});
        }
    }
}