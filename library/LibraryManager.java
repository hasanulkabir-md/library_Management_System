package com.example.library;

import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private List<LibraryItem> items;

    public LibraryManager() {
        items = new ArrayList<>();
    }

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void removeItem(String id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    public void displayAllItems() {
        for (LibraryItem item : items) {
            System.out.println(item.getDetails());
        }
    }

    public LibraryItem searchById(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}
