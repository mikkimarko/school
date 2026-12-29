package ru.hogwarts.school.service;

import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.FacultyRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class FacultyServiceImpl implements FacultyService {
    private static final Logger logger = LoggerFactory.getLogger(FacultyServiceImpl.class);
   private final FacultyRepository facultyRepository;

   @Autowired
   public FacultyServiceImpl (FacultyRepository facultyRepository){
       this.facultyRepository = facultyRepository;
   }

    public Faculty addFaculty (Faculty faculty){
        logger.info("Was invoked method for add faculty");
        return facultyRepository.save(faculty);
    }

    public Faculty findFaculty (long id){
        logger.info("Was invoked method for find faculty");
        logger.debug("Searching for faculty with id = " + id);

        Faculty faculty = facultyRepository.findById(id).orElse(null);

        if (faculty == null) {
            logger.warn("Faculty with id = " + id + " was not found");
        }
        return faculty;
    }

    public Faculty editFaculty (long id, Faculty faculty){
        logger.info("Was invoked method for edit faculty");

        if(!facultyRepository.existsById(id)){
            logger.warn("Faculty with id = " + id + " was not found");
            return null;
        }
        faculty.setId(id);
        return facultyRepository.save(faculty);
    }

    public void deleteFaculty (long id){
        logger.info("Was invoked method for delete faculty");
       facultyRepository.deleteById(id);
    }

    public List<Faculty> findFacultyByColourIgnoreCase (String colour){
        logger.info("Was invoked method for find faculty by colour");
        return facultyRepository.findFacultyByColourIgnoreCase(colour);
    }

    public List<Faculty> findAllFaculty(){
        logger.info("Was invoked method for find all faculties");
       return facultyRepository.findAll();
    }

    public List<Faculty> findFacultyByNameIgnoreCase (String name){
        logger.info("Was invoked method for find faculty by name");
       return facultyRepository.findFacultyByNameIgnoreCase(name);
    }

    public Faculty findById (Long id){
        logger.info("Was invoked method for find faculty by id");
        return facultyRepository.findById(id).orElseThrow(() -> {
            logger.error("No faculty with id = " + id);
            return new EntityNotFoundException();
        });
    }
}
