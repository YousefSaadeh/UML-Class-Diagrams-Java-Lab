package com.yousef.librarylab;

public class DVD extends LibraryItem {
    private final int runtimeMin;

    public DVD(String id, String title, int runtimeMin) {
        super(id, title);
        this.runtimeMin = runtimeMin;
    }

    public int getRuntimeMin() { return runtimeMin; }
    @Override public int getLoanDays() { return 7; }
}
