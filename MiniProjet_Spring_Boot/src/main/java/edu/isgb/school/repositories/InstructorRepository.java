package edu.isgb.school.repositories;

import edu.isgb.school.entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
    // Recherche par nom (requête dérivée)
    List<Instructor> findByName(String name);
}
