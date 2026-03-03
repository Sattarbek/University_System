package com.example.university_system.service;

import com.example.university_system.dto.StudentCreateDto;
import com.example.university_system.entity.Student;
import com.example.university_system.entity.StudentProfile;
import com.example.university_system.entity.Course;
import com.example.university_system.repository.StudentRepository;
import com.example.university_system.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Student createStudent(StudentCreateDto dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());

        if (dto.getProfile() != null) {
            StudentProfile profile = new StudentProfile();
            profile.setAddress(dto.getProfile().getAddress());
            profile.setPhone(dto.getProfile().getPhone());
            profile.setBirthDate(dto.getProfile().getBirthDate());
            profile.setStudent(student);
            student.setStudentProfile(profile);
        }

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public Student updateStudent(Long id, StudentCreateDto dto) {
        Student student = getStudentById(id);
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());

        if (dto.getProfile() != null && student.getStudentProfile() != null) {
            student.getStudentProfile().setAddress(dto.getProfile().getAddress());
            student.getStudentProfile().setPhone(dto.getProfile().getPhone());
            student.getStudentProfile().setBirthDate(dto.getProfile().getBirthDate());
        }

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public void assignStudentToCourse(Long studentId, Long courseId) {
        Student student = getStudentById(studentId);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        student.getCourses().add(course);
        studentRepository.save(student);
    }
}