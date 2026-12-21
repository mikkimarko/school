package ru.hogwarts.school;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import ru.hogwarts.school.model.Faculty;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
public class FacultyControllerRestTemplateTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @LocalServerPort
    private int port;

    @Test
    public void testGetFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Gryffindor");
        faculty.setColour("Red");

        Faculty createdFaculty = restTemplate.postForObject("http://localhost:" + port + "/faculty", faculty, Faculty.class);

        Faculty foundFaculty = restTemplate.getForObject("http://localhost:" + port + "/faculty/" + createdFaculty.getId(), Faculty.class);

        assertThat(foundFaculty).isNotNull();
        assertThat(foundFaculty.getName()).isEqualTo("Gryffindor");
        assertThat(foundFaculty.getColour()).isEqualTo("Red");
    }

    @Test
    public void testCreateFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Ravenclaw");
        faculty.setColour("Blue");

        Faculty createdFaculty = restTemplate.postForObject("http://localhost:" + port + "/faculty", faculty, Faculty.class);

        assertThat(createdFaculty).isNotNull();
        assertThat(createdFaculty.getId()).isNotNull();
        assertThat(createdFaculty.getName()).isEqualTo("Ravenclaw");
        assertThat(createdFaculty.getColour()).isEqualTo("Blue");
    }

    @Test
    public void testEditFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("Hufflepuff");
        faculty.setColour("Yellow");

        Faculty createdFaculty = restTemplate.postForObject("http://localhost:" + port + "/faculty", faculty, Faculty.class);

        createdFaculty.setName("Slytherin");
        createdFaculty.setColour("Green");

        restTemplate.put("http://localhost:" + port + "/faculty/" + createdFaculty.getId(), createdFaculty);

        Faculty editedFaculty = restTemplate.getForObject("http://localhost:" + port + "/faculty/" + createdFaculty.getId(), Faculty.class);

        assertThat(editedFaculty.getName()).isEqualTo("Slytherin");
        assertThat(editedFaculty.getColour()).isEqualTo("Green");
    }

    @Test
    public void testDeleteFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("TestFaculty");
        faculty.setColour("Black");

        Faculty createdFaculty = restTemplate.postForObject("http://localhost:" + port + "/faculty", faculty, Faculty.class);

        restTemplate.delete(
                "http://localhost:" + port + "/faculty/" + createdFaculty.getId());

        Faculty deletedFaculty = restTemplate.getForObject("http://localhost:" + port + "/faculty/" + createdFaculty.getId(), Faculty.class);

        assertThat(deletedFaculty).isNull();
    }

    @Test
    public void testFindAllFaculty() {
        Faculty faculty = new Faculty();
        faculty.setName("TestFaculty");
        faculty.setColour("Purple");

        Faculty createdFaculty = restTemplate.postForObject("http://localhost:" + port + "/faculty", faculty, Faculty.class);

        Faculty[] allFaculties = restTemplate.getForObject("http://localhost:" + port + "/faculty", Faculty[].class);

        assertThat(allFaculties)
                .extracting(Faculty::getId)
                .contains(createdFaculty.getId());

        Faculty[] facultiesByName = restTemplate.getForObject("http://localhost:" + port + "/faculty?name=testfaculty", Faculty[].class);

        assertThat(facultiesByName)
                .extracting(Faculty::getId)
                .contains(createdFaculty.getId());

        Faculty[] facultiesByColour = restTemplate.getForObject("http://localhost:" + port + "/faculty?colour=purple", Faculty[].class);

        assertThat(facultiesByColour)
                .extracting(Faculty::getId)
                .contains(createdFaculty.getId());
    }

    @Test
    public void testGetStudents() {
        Faculty faculty = new Faculty();
        faculty.setName("TestFaculty");
        faculty.setColour("Orange");

        Faculty createdFaculty = restTemplate.postForObject("http://localhost:" + port + "/faculty", faculty, Faculty.class);

        var students = restTemplate.getForObject("http://localhost:" + port + "/faculty/" + createdFaculty.getId() + "/students", Object[].class);

        assertThat(students).isNotNull();
    }
}
