package ru.hogwarts.school.service;

import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;

import java.util.List;

public interface FacultyService {

 Faculty addFaculty (Faculty faculty);
 Faculty findFaculty (long id);
 Faculty editFaculty (long id, Faculty faculty);
 void deleteFaculty (long id);
List<Faculty> findFacultyByColourIgnoreCase (String colour);
    List<Faculty> findAllFaculty();
    List<Faculty> findFacultyByNameIgnoreCase (String name);
    Faculty findById (Long id);
}
