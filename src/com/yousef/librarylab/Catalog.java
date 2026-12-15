package com.yousef.librarylab;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private final List<LibraryItem> items = new ArrayList<>();
    private final Shelf shelf;

    public Catalog() { this.shelf = new Shelf("CATALOG-SHELF"); }

    public void add(LibraryItem item) {
        if (item == null) throw new IllegalArgumentException("Library item cannot be null.");
        items.add(item);
    }

    public int size() { return items.size(); }
}
