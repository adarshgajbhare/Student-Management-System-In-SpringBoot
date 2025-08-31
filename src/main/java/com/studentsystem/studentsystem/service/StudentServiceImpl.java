package com.studentsystem.studentsystem.service;

import com.studentsystem.studentsystem.config.ModelMapper;
import com.studentsystem.studentsystem.dto.StudentDto;
import com.studentsystem.studentsystem.model.Student;
import com.studentsystem.studentsystem.repository.SudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final SudentRepository sudentRepository;


    public List<StudentDto> getAllStudents() {

        List<Student> all = sudentRepository.findAll();

        return ModelMapper.mapAll(all, StudentDto.class);
        // This is a placeholder implementation. Replace with actual database retrieval logic.

    }
}
