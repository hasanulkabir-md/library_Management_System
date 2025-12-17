package com.example.library;

public class LibraryItemFactory {
    public static LibraryItem createLibraryItem(String type, String id, String title, String authorOrEditor, String genreOrDuration) {
        switch (type.toLowerCase()) {
            case "book":
                return new Book(id, title, authorOrEditor, genreOrDuration);
            case "magazine":
                return new Magazine(id, title, authorOrEditor, Integer.parseInt(genreOrDuration));
            case "dvd":
                return new DVD(id, title, authorOrEditor, Integer.parseInt(genreOrDuration));
            default:
                throw new IllegalArgumentException("Invalid item type: " + type);
        }
    }
}