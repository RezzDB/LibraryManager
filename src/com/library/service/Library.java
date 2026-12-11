package com.library.service;

import com.library.model.LibraryItem;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public void add(LibraryItem item) {
        item.setId(nextId++);
        items.add(item);
    }

    public void remove(int id) {
        items.remove(findById(id));
    }

    public void update(int id, LibraryItem updated) {
        LibraryItem old = findById(id);
        updated.setId(id);
        if (old.isBorrowed()) {
            updated.borrow(old.getBorrower());
        }
        items.set(items.indexOf(old), updated);
    }

    public LibraryItem findById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        throw new IllegalArgumentException("Item not found.");
    }

    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public List<LibraryItem> search(String keyword) {
        String key = keyword.trim().toLowerCase();
        List<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(key) || item.getAuthor().toLowerCase().contains(key)) {
                results.add(item);
            }
        }
        return results;
    }

    public void replaceAll(List<LibraryItem> newItems) {
        items.clear();
        nextId = 1;
        for (LibraryItem item : newItems) {
            add(item);
        }
    }
}