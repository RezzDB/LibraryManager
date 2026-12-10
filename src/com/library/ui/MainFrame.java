package com.library.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;

public class MainFrame extends JFrame {
    public MainFrame() {
        super("Personal Library Manager");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JPanel(), BorderLayout.NORTH);
        add(new JScrollPane(new JTable()), BorderLayout.CENTER);
        add(new JPanel(), BorderLayout.SOUTH);
    }
}