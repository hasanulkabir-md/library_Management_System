package com.example.library;

public class Magazine extends LibraryItem {
    private String editor;
    private int issueNumber;

    public Magazine(String id, String title, String editor, int issueNumber) {
        super(id, title);
        this.editor = editor;
        this.issueNumber = issueNumber;
    }

    @Override
    public String getDetails() {
        return "Magazine: " + getTitle() + " edited by " + editor + ", Issue Number: " + issueNumber;
    }
}