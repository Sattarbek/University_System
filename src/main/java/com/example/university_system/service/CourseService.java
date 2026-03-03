package com.example.university_system.service;

import com.example.university_system.dto.CourseCreateDto;
import com.example.university_system.dto.LessonCreateDto;
import com.example.university_system.entity.Course;
import com.example.university_system.entity.Lesson;
import com.example.university_system.repository.CourseRepository;
import com.example.university_system.repository.LessonRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;

    public CourseService(CourseRepository courseRepository, LessonRepository lessonRepository) {
        this.courseRepository = courseRepository;
        this.lessonRepository = lessonRepository;
    }

    public Course createCourse(CourseCreateDto dto) {
        Course course = new Course();
        course.setTitle(dto.getTitle());
        course.setCredits(dto.getCredits());

        Course savedCourse = courseRepository.save(course);

        if (dto.getLessons() != null) {
            for (CourseCreateDto.LessonDto lessonDto : dto.getLessons()) {
                Lesson lesson = new Lesson();
                lesson.setTopic(lessonDto.getTopic());
                lesson.setDuration(lessonDto.getDuration());
                lesson.setCourse(savedCourse);
                lessonRepository.save(lesson);
            }
        }

        return savedCourse;
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public Course addLessonToCourse(Long courseId, LessonCreateDto lessonDto) {
        Course course = getCourseById(courseId);

        Lesson lesson = new Lesson();
        lesson.setTopic(lessonDto.getTopic());
        lesson.setDuration(lessonDto.getDuration());
        lesson.setCourse(course);

        lessonRepository.save(lesson);

        return course;
    }
}