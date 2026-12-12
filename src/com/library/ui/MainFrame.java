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
            new String[]{"Title", "Author", "Year", "Genre", "Status"}, 0);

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
            issueField.setEnabled(typeBox.getSelectedItem().equals("Magazine"));
        });
        issueField.setEnabled(false);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            if (typeBox.getSelectedItem().equals("Magazine")) {
                addMagazine();
            } else {
                addBook();
            }
        });
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(addButton);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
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
            JOptionPane.showMessageDialog(this, "Invalid year.",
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
            String author = authorField.getText().trim();
            String genre = (String) genreBox.getSelectedItem();
            if (author.isEmpty()) {
                throw new IllegalArgumentException("Author cannot be empty.");
            }
            Magazine magazine = new Magazine(titleField.getText(), year, issue) {
                public String getAuthor() {
                    return author;
                }
                public String getGenre() {
                    return genre;
                }
            };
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