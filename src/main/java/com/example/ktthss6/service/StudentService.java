package com.example.ktthss6.service;

import com.example.ktthss6.entity.Student;
import com.example.ktthss6.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }


    public Student createStudent(Student student) {
        student.setId(null);
        return studentRepository.save(student);
    }


    public Optional<Student> updateStudent(Long id, Student updatedStudent) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            return Optional.empty();
        }
        Student existingStudent = optionalStudent.get();
        existingStudent.setFullName(updatedStudent.getFullName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setGpa(updatedStudent.getGpa());
        return Optional.of(studentRepository.save(existingStudent));
    }


    public Optional<Student> patchStudent(Long id, Map<String, Object> updates) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            return Optional.empty();
        }
        Student student = optionalStudent.get();
        if (updates.containsKey("fullName")) {
            student.setFullName((String) updates.get("fullName"));
        }
        if (updates.containsKey("email")) {
            student.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("gpa")) {
            student.setGpa(Double.valueOf(updates.get("gpa").toString()));
        }
        return Optional.of(studentRepository.save(student));
    }


    public boolean deleteStudent(Long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }
}