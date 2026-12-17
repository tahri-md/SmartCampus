package com.smartcampus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CourseServiceTest {
    private final CourseService service = new CourseService();

    @Test
    void shouldReturnThreeCourses() {
        assertEquals(10, service.getCourseCount());
    }

    @Test
    void shouldFindExistingCourse() {
        assertTrue(service.courseExists("Java"));
    }

    @Test
    void shouldRejectUnknownCourse() {
        assertFalse(service.courseExists("Rust"));
    }
}
