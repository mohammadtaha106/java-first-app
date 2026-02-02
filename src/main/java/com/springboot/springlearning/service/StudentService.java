 package com.springboot.springlearning.service;

import java.util.List;

import java.util.Map;
import com.springboot.springlearning.dto.CreateStudentDto;
import com.springboot.springlearning.dto.StudentDto;

public interface StudentService {

List <StudentDto> getAllStudents();

StudentDto getStudentById(Long id);

StudentDto createNewStudent (CreateStudentDto createStudentDto);

void deleteStudentById(Long id);

StudentDto updateStudentById (Long id, CreateStudentDto createStudentDto);
    StudentDto updateStudentPartially(Long id, Map<String, Object> updates);
}