package com.yousef.librarylab;

/** Contract for library items that may be checked out and returned. */
public interface Lendable {
    void checkOut(String memberId);
    void returnItem();
}
