package com.yousef.librarylab;

public class Member {
    private final String memberId;
    protected int maxLoans;
    private final String name;

    public Member(String memberId, String name, int maxLoans) {
        this.memberId = memberId;
        this.name = name;
        this.maxLoans = maxLoans;
    }

    public String getName() { return name; }
    public String getMemberId() { return memberId; }
}
