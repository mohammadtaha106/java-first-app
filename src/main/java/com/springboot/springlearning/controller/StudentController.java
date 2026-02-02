package com.springboot.springlearning.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.springlearning.dto.CreateStudentDto;
import com.springboot.springlearning.dto.StudentDto;
import com.springboot.springlearning.service.StudentService;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    
private final StudentService studentService;

 


    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById( @PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent (@RequestBody CreateStudentDto createStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(createStudentDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById (@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentById (@PathVariable Long id, @RequestBody CreateStudentDto createStudentDto){
        return ResponseEntity.ok(studentService.updateStudentById(id, createStudentDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> partiallyUpdateStudentById (@PathVariable Long id, @RequestBody Map<String, Object> updates){
       return ResponseEntity.ok(studentService.updateStudentPartially(id, updates));
    }
}
