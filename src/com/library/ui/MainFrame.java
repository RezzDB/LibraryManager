package com.library.ui;

import com.library.model.LibraryItem;
import com.library.service.Library;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;

public class MainFrame extends JFrame {
    private final Library library = new Library();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Title", "Author", "Year", "Genre", "Status"}, 0);

    public MainFrame() {
        super("Personal Library Manager");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JPanel(), BorderLayout.NORTH);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        add(new JPanel(), BorderLayout.SOUTH);
        refreshTable();
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (LibraryItem item : library.getAll()) {
            model.addRow(new Object[]{item.getTitle(), item.getAuthor(),
                    item.getYear(), item.getGenre(), item.getStatus()});
        }
    }
}