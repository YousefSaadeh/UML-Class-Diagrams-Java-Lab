package com.yousef.librarylab;

/**
 * Abstract parent class for every item held by the library.
 * UML visibility mapping: - itemId, # title, ~ shelfCode, + getTitle().
 */
public abstract class LibraryItem {
    private final String itemId;  // UML: - (private)
    protected String title;       // UML: # (protected)
    String shelfCode;             // UML: ~ (package-private)

    protected LibraryItem(String itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public abstract int getLoanDays();
}
