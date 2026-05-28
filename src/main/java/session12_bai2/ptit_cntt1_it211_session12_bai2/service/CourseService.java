package session12_bai2.ptit_cntt1_it211_session12_bai2.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import session12_bai2.ptit_cntt1_it211_session12_bai2.model.Course;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public CourseService() {
        courses.add(new Course(nextId++, "Java Core", "Nguyen Van A", 40, 1500000.0));
        courses.add(new Course(nextId++, "Spring Boot", "Nguyen Van B", 50, 2000000.0));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    logger.warn("Course not found with id={}", id);
                    return new RuntimeException("Course not found");
                });
    }

    public Course create(Course course) {
        Course newCourse = new Course(nextId++, course.getCourseName(), course.getInstructor(),
                course.getDurationHours(), course.getFee());
        courses.add(newCourse);
        logger.info("Created course successfully: {}", newCourse.getCourseName());
        return newCourse;
    }

    public Course update(Long id, Course course) {
        Course existing = findById(id);
        existing.setCourseName(course.getCourseName());
        existing.setInstructor(course.getInstructor());
        existing.setDurationHours(course.getDurationHours());
        existing.setFee(course.getFee());
        logger.info("Updated course successfully with id={}", id);
        return existing;
    }

    public void delete(Long id) {
        Course existing = findById(id);
        courses.remove(existing);
    }
}