package com.example.student_api.service;


import com.example.student_api.exception.StudentNotFoundException;
import com.example.student_api.model.Student;
import com.example.student_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    //CRUD OPERATIONS

    //Create or update a student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    //READ- Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    //READ - Get student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(()->new StudentNotFoundException(id));
    }
    // UPDATE - Only if student exists
    public Student updateStudent(Long id, Student student) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        student.setId(id);
        return studentRepository.save(student);
    }

    public List<Student> searchStudentByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    //DELETE - Remove student by ID
    public void deleteStudent(Long id) {

        if(!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }



}
