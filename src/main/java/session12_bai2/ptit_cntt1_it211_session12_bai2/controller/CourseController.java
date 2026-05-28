package session12_bai2.ptit_cntt1_it211_session12_bai2.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import session12_bai2.ptit_cntt1_it211_session12_bai2.model.Course;
import session12_bai2.ptit_cntt1_it211_session12_bai2.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        logger.info("Request: GET /api/courses");
        return ResponseEntity.ok(courseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        logger.info("Request: GET /api/courses/{}", id);
        try {
            return ResponseEntity.ok(courseService.findById(id));
        } catch (RuntimeException ex) {
            logger.error("Error in getById: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        logger.info("Request: POST /api/courses");
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Course course) {
        logger.info("Request: PUT /api/courses/{}", id);
        try {
            return ResponseEntity.ok(courseService.update(id, course));
        } catch (RuntimeException ex) {
            logger.error("Error in update: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        logger.info("Request: DELETE /api/courses/{}", id);
        try {
            courseService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException ex) {
            logger.error("Error in delete: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }
}