package edu.isgb.school.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t_school")
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_school")
    private Integer idSchool;

    @Column(name = "cl_name_school")
    private String name;

    private Integer phone;

    // ---- Relation School <--> Department (bidirectionnel, One-to-Many) ----
    // School est le côté "One", Department est le côté "Many"
    // mappedBy indique que la clé étrangère est dans Department
    @OneToMany(mappedBy = "school",
               cascade = CascadeType.ALL,
               fetch = FetchType.LAZY)
    private List<Department> departments = new ArrayList<>();

    // ---- Relation School <--> Student (bidirectionnel, One-to-Many) ----
    @OneToMany(mappedBy = "school",
               cascade = CascadeType.ALL,
               fetch = FetchType.LAZY)
    private List<Student> students = new ArrayList<>();

    // ---- Relation School <--> Instructor (bidirectionnel, One-to-Many) ----
    @OneToMany(mappedBy = "school",
               cascade = CascadeType.ALL,
               fetch = FetchType.LAZY)
    private List<Instructor> instructors = new ArrayList<>();

    // ============ Constructeurs ============
    public School() {}

    public School(String name, Integer phone) {
        this.name = name;
        this.phone = phone;
    }

    // ============ Getters / Setters ============
    public Integer getIdSchool() { return idSchool; }
    public void setIdSchool(Integer idSchool) { this.idSchool = idSchool; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getPhone() { return phone; }
    public void setPhone(Integer phone) { this.phone = phone; }

    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }

    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }

    // ============ Méthodes utilitaires (gestion bidirectionnel) ============
    public void addDepartment(Department dept) {
        departments.add(dept);
        dept.setSchool(this);
    }

    public void addStudent(Student student) {
        students.add(student);
        student.setSchool(this);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        instructor.setSchool(this);
    }

    @Override
    public String toString() {
        return "School{id=" + idSchool + ", name='" + name + "'}";
    }
}
