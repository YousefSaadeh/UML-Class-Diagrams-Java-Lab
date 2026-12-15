package com.yousef.librarylab;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final String name;
    private final Catalog catalog;
    private final List<Member> members = new ArrayList<>();

    public Library(String name) {
        this.name = name;
        this.catalog = new Catalog();
    }

    public void addItem(LibraryItem item) { catalog.add(item); }
    public int itemCount() { return catalog.size(); }

    public void addMember(Member member) {
        if (member == null) throw new IllegalArgumentException("Member cannot be null.");
        members.add(member);
    }

    public int memberCount() { return members.size(); }
    public String getName() { return name; }
}
