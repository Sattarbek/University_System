package com.example.university_system.controller;

import com.example.university_system.dto.CourseCreateDto;
import com.example.university_system.dto.CourseResponseDto;
import com.example.university_system.dto.LessonCreateDto;
import com.example.university_system.entity.Course;
import com.example.university_system.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<CourseResponseDto> createCourse(@RequestBody CourseCreateDto createDto) {
        Course course = courseService.createCourse(createDto);
        return new ResponseEntity<>(convertToDto(course), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        return ResponseEntity.ok(convertToDto(course));
    }

    @PostMapping("/{courseId}/lessons")
    public ResponseEntity<CourseResponseDto> addLessonToCourse(
            @PathVariable Long courseId,
            @RequestBody LessonCreateDto lessonDto) {
        Course course = courseService.addLessonToCourse(courseId, lessonDto);
        return ResponseEntity.ok(convertToDto(course));
    }

    private CourseResponseDto convertToDto(Course course) {
        CourseResponseDto dto = new CourseResponseDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setCredits(course.getCredits());

        if (course.getLessons() != null && !course.getLessons().isEmpty()) {
            dto.setLessons(course.getLessons().stream()
                    .map(lesson -> new CourseResponseDto.LessonDto(
                            lesson.getTopic(),
                            lesson.getDuration()
                    ))
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}