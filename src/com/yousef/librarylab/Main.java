package com.yousef.librarylab;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== UML Class Diagrams to Java Lab ===");

        Member member = new Member("M-2023-01", "Alex Morgan", 5);
        Library library = new Library("City Library");
        library.addMember(member);

        Book book = new Book("B1", "Clean Code", "Robert C. Martin");
        DVD dvd = new DVD("D1", "The Matrix", 136);
        Magazine magazine = new Magazine("MG1", "Software Monthly");

        library.addItem(book);
        library.addItem(dvd);
        library.addItem(magazine);

        book.reserve(member.getMemberId());
        book.checkOut(member.getMemberId());
        book.returnItem();

        System.out.println("Library: " + library.getName());
        System.out.println("Items in catalog: " + library.itemCount());
        System.out.println("Members in library: " + library.memberCount());
        System.out.println("Book loan period: " + book.getLoanDays() + " days");
        System.out.println("DVD loan period: " + dvd.getLoanDays() + " days");
        System.out.println("Magazine loan period: " + magazine.getLoanDays() + " days");

        Member independentMember = new Member("M-2023-02", "Jamie Lee", 3);
        Library temporaryLibrary = new Library("Temporary Library");
        temporaryLibrary.addMember(independentMember);
        temporaryLibrary = null;
        System.out.println("Member still exists after Library reference is removed: "
                + independentMember.getName());

        System.out.println("Catalog owns its Shelf internally (composition).");
        Course course = new Course("CS101");
        System.out.println("Course example created for UML reverse engineering: " + (course != null));
    }
}
