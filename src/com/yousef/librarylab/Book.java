package com.yousef.librarylab;

/** A book is a LibraryItem and supports lending and reservations. */
public class Book extends LibraryItem implements Lendable, Reservable {
    private final String author;
    private boolean onLoan;
    private String reservedBy;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public int getLoanDays() {
        return 28;
    }

    @Override
    public void checkOut(String memberId) {
        onLoan = true;
        System.out.println("\"" + getTitle() + "\" checked out by member " + memberId + ".");
    }

    @Override
    public void returnItem() {
        onLoan = false;
        System.out.println("\"" + getTitle() + "\" has been returned.");
    }

    @Override
    public void reserve(String memberId) {
        reservedBy = memberId;
        System.out.println("\"" + getTitle() + "\" reserved for member " + memberId + ".");
    }

    public boolean isOnLoan() {
        return onLoan;
    }

    public String getReservedBy() {
        return reservedBy;
    }
}
