package com.smartcampus;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseServiceTest {
    private final CourseService service = new CourseService();

    @Test
    void shouldReturnThreeCourses() {
        assertEquals(3, service.getCourseCount());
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
