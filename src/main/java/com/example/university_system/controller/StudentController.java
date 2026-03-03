package com.example.university_system.controller;

import com.example.university_system.dto.StudentCreateDto;
import com.example.university_system.dto.StudentResponseDto;
import com.example.university_system.entity.Student;
import com.example.university_system.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentCreateDto createDto) {
        Student student = studentService.createStudent(createDto);
        return new ResponseEntity<>(convertToDto(student), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        List<StudentResponseDto> dtos = students.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(convertToDto(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentCreateDto updateDto) {
        Student student = studentService.updateStudent(id, updateDto);
        return ResponseEntity.ok(convertToDto(student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<Void> assignStudentToCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        studentService.assignStudentToCourse(studentId, courseId);
        return ResponseEntity.ok().build();
    }

    private StudentResponseDto convertToDto(Student student) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        return dto;
    }
}