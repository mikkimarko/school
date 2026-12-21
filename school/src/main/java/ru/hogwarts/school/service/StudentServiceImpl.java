package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student addStudent (Student student) {
        return studentRepository.save(student);
    }

    public Student findStudent (long id){
        return studentRepository.findById(id).orElse(null);
    }

    public Student editStudent (long id, Student student) {
        if (!studentRepository.existsById(id)) {
            return null;
        }
       student.setId(id);
        return studentRepository.save(student);
    }


    public void deleteStudent (long id){
        studentRepository.deleteById(id);
    }

    public List<Student> findAllStudentByAge(int age){
       return studentRepository.findAllStudentByAge(age);
    }
public List<Student> findAllStudents(){
        return studentRepository.findAll();
}
   public List<Student> findByAgeBetween(int min, int max){
        return studentRepository.findByAgeBetween(min, max);
    }

    public Student findById (Long id){
        return studentRepository.findById(id).orElseThrow();
    }
    @Override
    public long getStudentCount() {
        return studentRepository.getStudentCount();
    }

    @Override
    public Double getAverageAge() {
        return studentRepository.getAverageAge();
    }

    @Override
    public List<Student> getLastFiveStudents() {
        return studentRepository.getLastFiveStudents();
    }
}
