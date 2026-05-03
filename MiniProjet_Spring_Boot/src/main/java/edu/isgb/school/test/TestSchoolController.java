package edu.isgb.school.test;

import edu.isgb.school.entities.*;
import edu.isgb.school.services.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Contrôleur REST pour tester les méthodes du SchoolService.
 * Base URL : http://localhost:8080/api
 */
@RestController
@RequestMapping("/api")
public class TestSchoolController {

    @Autowired
    private SchoolService schoolService;

    // ============================================================
    // SCHOOL endpoints
    // ============================================================

    /**
     * POST /api/schools
     * Body JSON exemple :
     * {
     *   "school": {"name":"ISG Bizerte","phone":72123456},
     *   "students": [{"name":"Aya","birthDate":"2002-05-10"}],
     *   "instructors": [{"name":"Prof. Ahmed"}],
     *   "departments": [{"name":"Informatique"}]
     * }
     */
    @PostMapping("/schools")
    public ResponseEntity<School> createSchool(@RequestBody Map<String, Object> payload) {
        // Extraction manuelle pour garder le code simple
        School school = parseObject(payload.get("school"), School.class);
        List<Student> students = parseList(payload.get("students"), Student.class);
        List<Instructor> instructors = parseList(payload.get("instructors"), Instructor.class);
        List<Department> departments = parseList(payload.get("departments"), Department.class);
        School saved = schoolService.createSchool(school, students, instructors, departments);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * GET /api/schools/{id}
     */
    @GetMapping("/schools/{id}")
    public ResponseEntity<School> getSchool(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getSchoolById(id));
    }

    // ============================================================
    // STUDENT endpoints
    // ============================================================

    /**
     * POST /api/students
     * Body JSON exemple :
     * {
     *   "name": "Sana",
     *   "birthDate": "2003-01-15",
     *   "address": {"street":"Rue Habib Bourguiba","city":"Bizerte","postalCode":"7000"},
     *   "schoolId": 1
     * }
     */
    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(@RequestBody Map<String, Object> payload) {
        Student student = new Student();
        student.setName((String) payload.get("name"));

        Address address = parseObject(payload.get("address"), Address.class);
        Integer schoolId = (Integer) payload.get("schoolId");

        Student saved = schoolService.createStudent(student, address, schoolId);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * GET /api/students
     */
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(schoolService.getAllStudents());
    }

    // ============================================================
    // INSTRUCTOR endpoints
    // ============================================================

    /**
     * POST /api/instructors
     * Body JSON exemple :
     * {
     *   "name": "Prof. Wafa",
     *   "courses": [{"name":"Spring Boot"},{"name":"JPA Avancé"}]
     * }
     */
    @PostMapping("/instructors")
    public ResponseEntity<Instructor> createInstructor(@RequestBody Map<String, Object> payload) {
        Instructor instructor = new Instructor((String) payload.get("name"));
        List<Course> courses = parseList(payload.get("courses"), Course.class);
        Instructor saved = schoolService.createInstructor(instructor, courses);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * GET /api/instructors/{id}
     */
    @GetMapping("/instructors/{id}")
    public ResponseEntity<Instructor> getInstructor(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getInstructorById(id));
    }

    /**
     * GET /api/instructors/search?name=Ahmed
     */
    @GetMapping("/instructors/search")
    public ResponseEntity<List<Instructor>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(schoolService.getInstructorsByName(name));
    }

    /**
     * GET /api/instructors/{id}/courses
     */
    @GetMapping("/instructors/{id}/courses")
    public ResponseEntity<List<Course>> getCourses(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getCoursesByInstructor(id));
    }

    /**
     * POST /api/instructors/{id}/courses
     * Body JSON : {"name":"Architecture microservices"}
     */
    @PostMapping("/instructors/{id}/courses")
    public ResponseEntity<Instructor> addCourse(@PathVariable Integer id,
                                                 @RequestBody Course course) {
        return ResponseEntity.ok(schoolService.addCourseToInstructor(id, course));
    }

    // ============================================================
    // COURSE endpoints
    // ============================================================

    /**
     * GET /api/courses/{id}
     */
    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> getCourse(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getCourseById(id));
    }

    // ============================================================
    // Utilitaires de désérialisation JSON simple
    // ============================================================
    @SuppressWarnings("unchecked")
    private <T> T parseObject(Object raw, Class<T> clazz) {
        if (raw == null) return null;
        Map<String, Object> map = (Map<String, Object>) raw;
        try {
            T obj = clazz.getDeclaredConstructor().newInstance();
            if (obj instanceof School s) {
                if (map.containsKey("name")) s.setName((String) map.get("name"));
                if (map.containsKey("phone")) s.setPhone((Integer) map.get("phone"));
            } else if (obj instanceof Address a) {
                if (map.containsKey("street")) a.setStreet((String) map.get("street"));
                if (map.containsKey("city")) a.setCity((String) map.get("city"));
                if (map.containsKey("postalCode")) a.setPostalCode((String) map.get("postalCode"));
            }
            return obj;
        } catch (Exception e) {
            throw new RuntimeException("Erreur parsing: " + clazz.getSimpleName(), e);
        }
    }

    @SuppressWarnings("unchecked")
    private <T> List<T> parseList(Object raw, Class<T> clazz) {
        if (raw == null) return List.of();
        List<Map<String, Object>> list = (List<Map<String, Object>>) raw;
        return list.stream().map(map -> {
            try {
                T obj = clazz.getDeclaredConstructor().newInstance();
                if (obj instanceof Student s && map.containsKey("name")) s.setName((String) map.get("name"));
                if (obj instanceof Instructor i && map.containsKey("name")) i.setName((String) map.get("name"));
                if (obj instanceof Department d && map.containsKey("name")) d.setName((String) map.get("name"));
                if (obj instanceof Course c && map.containsKey("name")) c.setName((String) map.get("name"));
                return obj;
            } catch (Exception e) {
                throw new RuntimeException("Erreur parsing liste: " + clazz.getSimpleName(), e);
            }
        }).toList();
    }
}
