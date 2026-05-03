package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t_course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_course")
    private Integer idCourse;

    @Column(name = "name_course")
    private String name;

    // ---- Relation bidirectionnel : Instructor <--> Course (Many-to-Many) ----
    // Course est le côté inverse (mappedBy)
    @JsonIgnore
    @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    private List<Instructor> instructors = new ArrayList<>();

    // ============ Constructeurs ============
    public Course() {}

    public Course(String name) {
        this.name = name;
    }

    // ============ Getters / Setters ============
    public Integer getIdCourse() { return idCourse; }
    public void setIdCourse(Integer idCourse) { this.idCourse = idCourse; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }

    @Override
    public String toString() {
        return "Course{id=" + idCourse + ", name='" + name + "'}";
    }
}
