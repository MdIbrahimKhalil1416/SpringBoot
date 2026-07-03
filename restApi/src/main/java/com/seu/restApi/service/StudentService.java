package com.seu.restApi.service;


import com.seu.restApi.dto.AddStudentRequestDto;
import com.seu.restApi.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) ;

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
