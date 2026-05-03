package edu.isgb.school.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "t_department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_department")
    private Integer idDepartment;

    @Column(name = "cl_name")
    private String name;

    // ---- Relation bidirectionnelle School <--> Department ----
    // Many-to-One : plusieurs departments appartiennent à une school
    // La clé étrangère school_PK_school est dans cette table
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_PK_school")
    private School school;

    // ============ Constructeurs ============
    public Department() {}

    public Department(String name) {
        this.name = name;
    }

    // ============ Getters / Setters ============
    public Integer getIdDepartment() { return idDepartment; }
    public void setIdDepartment(Integer idDepartment) { this.idDepartment = idDepartment; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public School getSchool() { return school; }
    public void setSchool(School school) { this.school = school; }

    @Override
    public String toString() {
        return "Department{id=" + idDepartment + ", name='" + name + "'}";
    }
}
