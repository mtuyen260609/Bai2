package com.ex.bai2.controller;

import com.ex.bai2.model.Course;
import com.ex.bai2.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<?> getAll() {

        log.info("Nhận request GET /api/courses");

        return ResponseEntity.ok(courseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {

        log.info("Nhận request GET /api/courses/{}", id);

        try {

            Course course = courseService.findById(id);

            if (course == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy khóa học");
            }

            return ResponseEntity.ok(course);

        } catch (RuntimeException e) {

            log.error("Lỗi khi lấy khóa học theo id: {}", id, e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Có lỗi xảy ra");
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Course course) {

        log.info("Nhận request POST /api/courses");

        try {

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(courseService.save(course));

        } catch (RuntimeException e) {

            log.error("Lỗi khi tạo khóa học", e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Có lỗi xảy ra");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Course course
    ) {

        log.info("Nhận request PUT /api/courses/{}", id);

        try {

            Course updatedCourse = courseService.update(id, course);

            if (updatedCourse == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy khóa học");
            }

            return ResponseEntity.ok(updatedCourse);

        } catch (RuntimeException e) {

            log.error("Lỗi khi cập nhật khóa học", e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Có lỗi xảy ra");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        log.info("Nhận request DELETE /api/courses/{}", id);

        try {

            boolean deleted = courseService.delete(id);

            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Không tìm thấy khóa học");
            }

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            log.error("Lỗi khi xóa khóa học", e);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Có lỗi xảy ra");
        }
    }
}
