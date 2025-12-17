package com.example.library;

public class Main {
    public static void main(String[] args) {
        LibraryManager libraryManager = new LibraryManager();

        // Adding items to the library
        libraryManager.addItem(LibraryItemFactory.createLibraryItem("book", "1", "Effective Java", "Joshua Bloch", "Programming"));
        libraryManager.addItem(LibraryItemFactory.createLibraryItem("magazine", "2", "National Geographic", "John Doe", "202"));
        libraryManager.addItem(LibraryItemFactory.createLibraryItem("dvd", "3", "Inception", "Christopher Nolan", "148"));

        // Display all items
        libraryManager.displayAllItems();
        
        // Search for an item by ID
        LibraryItem item = libraryManager.searchById("1");
        if (item != null) {
            System.out.println("Found item: " + item.getDetails());
        } else {
            System.out.println("Item not found");
        }
    }
}