package ru.hogwarts.school;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import ru.hogwarts.school.controller.StudentController;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
public class StudentControllerRestTemplateTest {

    @LocalServerPort
    private int port;

    @Autowired
    private StudentController studentController;

    @Autowired
    private TestRestTemplate restTemplate;


    @Test
    public void testGetStudent() throws Exception {
        Student student = new Student();
        student.setName("Ivan");
        student.setAge(20);

        Student createdStudent = this.restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);

        Assertions.assertThat(createdStudent).isNotNull();

        Long id = createdStudent.getId();

        Assertions
                .assertThat(this.restTemplate.getForObject("http://localhost:" + port + "/student/" + id, Student.class))
                .isNotNull();
    }


    @Test
    public void testCreateStudent() {
        Student student = new Student();
        student.setName("Ivan");
        student.setAge(20);

        Student createdStudent = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);

        Assertions.assertThat(createdStudent).isNotNull();
        Assertions.assertThat(createdStudent.getId()).isNotNull();
        Assertions.assertThat(createdStudent.getName()).isEqualTo("Ivan");
    }

    @Test
    public void testEditStudent() {
        Student student = new Student();
        student.setName("Ivan");
        student.setAge(20);

        Student createdStudent = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);

        createdStudent.setName("Petr");
        createdStudent.setAge(22);

        restTemplate.put("http://localhost:" + port + "/student/" + createdStudent.getId(), createdStudent);

        Student updatedStudent = restTemplate.getForObject("http://localhost:" + port + "/student/" + createdStudent.getId(), Student.class);

        Assertions.assertThat(updatedStudent.getName()).isEqualTo("Petr");
        Assertions.assertThat(updatedStudent.getAge()).isEqualTo(22);
    }

    @Test
    public void testDeleteStudent() {
        Student student = new Student();
        student.setName("Ivan");
        student.setAge(20);

        Student createdStudent = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);

        restTemplate.delete("http://localhost:" + port + "/student/" + createdStudent.getId());

        Student deletedStudent = restTemplate.getForObject("http://localhost:" + port + "/student/" + createdStudent.getId(), Student.class);

        Assertions.assertThat(deletedStudent).isNull();
    }

    @Test
    public void testFindAllStudents() {
        Student student = new Student();
        student.setName("Ivan");
        student.setAge(20);

        Student createdStudent = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);


        Student[] students = restTemplate.getForObject("http://localhost:" + port + "/student", Student[].class);

        Assertions.assertThat(students)
                .extracting(Student::getId)
                .contains(createdStudent.getId());


        Student[] studentsByAge = restTemplate.getForObject("http://localhost:" + port + "/student?age=20", Student[].class);

        Assertions.assertThat(studentsByAge)
                .extracting(Student::getId)
                .contains(createdStudent.getId());


        Student[] studentsByAgeBetween = restTemplate.getForObject("http://localhost:" + port + "/student?min=18&max=22", Student[].class);

        Assertions.assertThat(studentsByAgeBetween)
                .extracting(Student::getId)
                .contains(createdStudent.getId());
    }

    @Test
    public void testGetFaculty() {
        Student student = new Student();
        student.setName("Ivan");
        student.setAge(20);

        Student createdStudent = restTemplate.postForObject("http://localhost:" + port + "/student", student, Student.class);

        Faculty faculty = restTemplate.getForObject("http://localhost:" + port + "/student/" + createdStudent.getId() + "/faculty", Faculty.class);

        Assertions.assertThat(faculty).isNull();
    }
}
