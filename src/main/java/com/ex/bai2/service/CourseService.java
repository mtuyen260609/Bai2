package com.ex.bai2.service;

import com.ex.bai2.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private Long currentId = 1L;

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {

        Course course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (course == null) {
            log.warn("Không tìm thấy khóa học với id: {}", id);
        }

        return course;
    }

    public Course save(Course course) {

        course.setId(currentId++);
        courses.add(course);

        log.info("Tạo khóa học thành công: {}", course);

        return course;
    }

    public Course update(Long id, Course newCourse) {

        Course oldCourse = findById(id);

        if (oldCourse == null) {
            return null;
        }

        oldCourse.setCourseName(newCourse.getCourseName());
        oldCourse.setInstructor(newCourse.getInstructor());
        oldCourse.setDurationHours(newCourse.getDurationHours());
        oldCourse.setFee(newCourse.getFee());

        log.info("Cập nhật khóa học thành công: {}", oldCourse);

        return oldCourse;
    }

    public boolean delete(Long id) {

        Course course = findById(id);

        if (course == null) {
            return false;
        }

        courses.remove(course);

        log.info("Xóa khóa học thành công với id: {}", id);

        return true;
    }
}
