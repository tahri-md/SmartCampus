package com.smartcampus;

import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
  private final JdbcTemplate jdbcTemplate;

  public CourseController(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @GetMapping("/api/status")
  public Map<String, String> status() {
    return Map.of("application", "SmartCampus", "status", "running");
  }

  @GetMapping("/api/db-check")
  public Map<String, Object> databaseCheck() {
    Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    return Map.of("database", "connected", "result", result);
  }
}
