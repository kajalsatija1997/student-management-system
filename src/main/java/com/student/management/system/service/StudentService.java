package com.student.management.system.service;

import com.student.management.system.entity.Student;
import com.student.management.system.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository=studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        Optional<Student> studentOptional=studentRepository.findById(id);
        Student realStudent=null;
        if(studentOptional.isPresent())
        {
            realStudent=studentOptional.get();
        }
        return realStudent;
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Integer id, Student studentDetails) {
        Student student = getStudentById(id);
        if(student!=null)
        {
            student.setName(studentDetails.getName());
            student.setEmail(studentDetails.getEmail());
            student.setCourse(studentDetails.getCourse());
            student.setAge(studentDetails.getAge());

            return studentRepository.save(student);
        }
        System.out.println("Student is not available!");
        return null;

    }

    public void deleteStudent(Integer id) {
        if (!studentRepository.existsById(id)) {
            System.out.println("Student not found with id: " + id);
        }
        else
        {
            studentRepository.deleteById(id);
        }

    }
}
