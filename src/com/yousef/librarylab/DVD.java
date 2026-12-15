package com.yousef.librarylab;

/** A DVD inherits the common item data but does not implement Lendable here. */
public class DVD extends LibraryItem {
    private final int runtimeMin;

    public DVD(String id, String title, int runtimeMin) {
        super(id, title);
        this.runtimeMin = runtimeMin;
    }

    public int getRuntimeMin() {
        return runtimeMin;
    }

    @Override
    public int getLoanDays() {
        return 7;
    }
}
