package com.smartcampus;

import java.util.List;

public class CourseService {
    private final List<String> courses = List.of("Java", "DevOps", "AI");

    public List<String> getCourses() {
        return courses;
    }

    public int getCourseCount() {
        return courses.size();
    }

    public boolean courseExists(String name) {
        return courses.contains(name);
    }
}
