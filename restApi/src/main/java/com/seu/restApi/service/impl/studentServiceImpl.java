package com.seu.restApi.service.impl;

import com.seu.restApi.dto.AddStudentRequestDto;
import com.seu.restApi.dto.StudentDto;
import com.seu.restApi.entity.Student;
import com.seu.restApi.repository.StudentRepository;
import com.seu.restApi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class studentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
//    ModelMapper modelMapper = new ModelMapper(); avabeu kora jai




    @Override
    public List<StudentDto> getAllStudents() {
        List<Student>  students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not found "+id));
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student savedStudent = studentRepository.save(newStudent);
        return modelMapper.map(savedStudent, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("student not found by id: "+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not found "+id));
        modelMapper.map(addStudentRequestDto,student);
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not found "+id));

        updates.forEach((field,value) -> {
            switch(field){
                case "name":student.setName((String)value);
                break;
                case "email":student.setEmail((String)value);
                break;
                default:
                    throw new IllegalArgumentException("field not found ");
            }
        });
        Student savedStudent= studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }
}

















