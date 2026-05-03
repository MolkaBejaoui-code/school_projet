package edu.isgb.school.services;

import edu.isgb.school.entities.*;
import edu.isgb.school.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SchoolService {

    // ============ Injection des repositories ============
    @Autowired
    private SchoolRepository schoolRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // ============================================================
    // a. Créer une nouvelle School avec Students, Instructors, Departments
    // ============================================================
    public School createSchool(School school,
                               List<Student> students,
                               List<Instructor> instructors,
                               List<Department> departments) {
        // Liaisons bidirectionnelles
        if (students != null) {
            students.forEach(school::addStudent);
        }
        if (instructors != null) {
            instructors.forEach(school::addInstructor);
        }
        if (departments != null) {
            departments.forEach(school::addDepartment);
        }
        // CascadeType.ALL → sauvegarde automatique des entités liées
        return schoolRepository.save(school);
    }

    // ============================================================
    // b. Retourner une School par son id
    // ============================================================
    @Transactional(readOnly = true)
    public School getSchoolById(Integer id) {
        return schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School introuvable, id=" + id));
    }

    // ============================================================
    // c. Créer un Student avec son Address et sa School
    // ============================================================
    public Student createStudent(Student student, Address address, Integer schoolId) {
        // Lier l'adresse (CascadeType.ALL sur Address → sauvée automatiquement)
        student.setAddress(address);

        // Lier la school
        School school = getSchoolById(schoolId);
        school.addStudent(student); // gère les deux côtés

        // Le save sur school cascade vers student grâce à CascadeType.ALL
        schoolRepository.save(school);
        return student;
    }

    // ============================================================
    // d. Lister tous les Students
    // ============================================================
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ============================================================
    // e. Créer un Instructor avec une liste de cours
    // ============================================================
    public Instructor createInstructor(Instructor instructor, List<Course> courses) {
        if (courses != null) {
            courses.forEach(instructor::addCourse);
        }
        return instructorRepository.save(instructor);
    }

    // ============================================================
    // f. Lister les Instructors par nom
    // ============================================================
    @Transactional(readOnly = true)
    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepository.findByName(name);
    }

    // ============================================================
    // g. Retourner un Instructor par id
    // ============================================================
    @Transactional(readOnly = true)
    public Instructor getInstructorById(Integer id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor introuvable, id=" + id));
    }

    // ============================================================
    // h. Retourner un Course par id
    // ============================================================
    @Transactional(readOnly = true)
    public Course getCourseById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course introuvable, id=" + id));
    }

    // ============================================================
    // i. Lister les Courses d'un Instructor par son id
    // ============================================================
    @Transactional(readOnly = true)
    public List<Course> getCoursesByInstructor(Integer instructorId) {
        Instructor instructor = getInstructorById(instructorId);
        return instructor.getCourses();
    }

    // ============================================================
    // j. Ajouter un Course à un Instructor existant
    // ============================================================
    public Instructor addCourseToInstructor(Integer instructorId, Course course) {
        Instructor instructor = getInstructorById(instructorId);
        // Sauvegarder le course d'abord si nouveau
        Course savedCourse = courseRepository.save(course);
        instructor.addCourse(savedCourse);
        return instructorRepository.save(instructor);
    }
}
