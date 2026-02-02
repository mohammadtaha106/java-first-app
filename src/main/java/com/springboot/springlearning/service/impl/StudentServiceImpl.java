package com.springboot.springlearning.service.impl;

import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


import com.springboot.springlearning.dto.CreateStudentDto;
import com.springboot.springlearning.dto.StudentDto;
import com.springboot.springlearning.entity.Student;
import com.springboot.springlearning.repository.StudentRepository;
import com.springboot.springlearning.service.StudentService;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents() {
        List<StudentDto> students = studentRepository.findAll()
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
        return students;
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found" + "with id: " + id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(CreateStudentDto createStudentDto) {

        Student newStudent = modelMapper.map(createStudentDto, Student.class);
        Student Student = studentRepository.save(newStudent);
        return modelMapper.map(Student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
    @Override
    public StudentDto updateStudentById(Long id, CreateStudentDto createStudentDto) {
 Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found" + "with id: " + id));
 modelMapper.map(createStudentDto, student);
 Student updatedStudent = studentRepository.save(student);

    return modelMapper.map(updatedStudent, StudentDto.class);
        }

    @Override
    public StudentDto updateStudentPartially(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        updates.forEach((key, value) -> {
            switch (key) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                
                default:
                    throw new IllegalArgumentException("Invalid field: " + key);
            }
        });

        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent, StudentDto.class);
    }
       
}    