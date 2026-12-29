package ru.hogwarts.school.service;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


@Service
public class StudentServiceImpl implements StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);
    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student addStudent (Student student) {
        logger.info("Was invoked method for add student");
        return studentRepository.save(student);
    }

    public Student findStudent(long id) {
        logger.info("Was invoked method for find student");
        logger.debug("Searching for student with id = " + id);

        Student student = studentRepository.findById(id).orElse(null);

        if (student == null) {
            logger.warn("Student with id = " + id + " was not found");
        }

        return student;
    }

    public Student editStudent (long id, Student student) {
        logger.info("Was invoked method for edit student");
        if (!studentRepository.existsById(id)) {
            logger.warn("Student with id = " + id + " was not found");
            return null;
        }
       student.setId(id);
        return studentRepository.save(student);
    }


    public void deleteStudent (long id){
        logger.info("Was invoked method for delete student");
        studentRepository.deleteById(id);
    }

    public List<Student> findAllStudentByAge(int age){
        logger.info("Was invoked method for find student by age");
       return studentRepository.findAllStudentByAge(age);
    }
public List<Student> findAllStudents(){
    logger.info("Was invoked method for find all students");
        return studentRepository.findAll();
}
   public List<Student> findByAgeBetween(int min, int max){
       logger.info("Was invoked method for find student by age between");
        return studentRepository.findByAgeBetween(min, max);
    }

    public Student findById (Long id){
        logger.info("Was invoked method for find student by id");
        return studentRepository.findById(id).orElseThrow(() -> {
            logger.error("No student with id = " + id);
            return new EntityNotFoundException();
        });
    }
    @Override
    public long getStudentCount() {
        logger.info("Was invoked method for get student count");
        return studentRepository.getStudentCount();
    }

    @Override
    public Double getAverageAge() {
        logger.info("Was invoked method for get average age");
        return studentRepository.getAverageAge();
    }

    @Override
    public List<Student> getLastFiveStudents() {
        logger.info("Was invoked method for get last five students");
        return studentRepository.getLastFiveStudents();
    }
}
