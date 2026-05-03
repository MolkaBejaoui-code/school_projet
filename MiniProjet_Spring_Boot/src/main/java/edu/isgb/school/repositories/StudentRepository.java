package edu.isgb.school.repositories;

import edu.isgb.school.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // Requête dérivée automatique : Spring génère le SQL depuis le nom de la méthode
    List<Student> findBySchool_IdSchool(Integer schoolId);
}
