package com.yousef.librarylab;

public abstract class LibraryItem {
    private final String itemId;
    protected String title;
    String shelfCode;

    protected LibraryItem(String itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public abstract int getLoanDays();
}
