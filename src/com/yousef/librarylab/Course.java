package com.yousef.librarylab;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private final Teacher teacher;
    private List<Student> students = new ArrayList<>();

    public Course(String code) {
        teacher = new Teacher(code);
    }
}
