package com.yousef.librarylab;

public class Magazine extends LibraryItem {
    public Magazine(String id, String title) { super(id, title); }
    @Override public int getLoanDays() { return 14; }
}
