package com.thinhreal.ultimate.controller;

import com.thinhreal.ultimate.model.dto.StudentRequestDTO;
import com.thinhreal.ultimate.model.dto.StudentResponseDTO;
import com.thinhreal.ultimate.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public StudentResponseDTO create(@Valid @RequestBody StudentRequestDTO request) {
        return studentService.createStudent(request);
    }

    @GetMapping
    public List<StudentResponseDTO> getAll() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDTO getById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentResponseDTO update(@PathVariable Long id,@Valid @RequestBody StudentRequestDTO request) {
        return studentService.updateStudent(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

}