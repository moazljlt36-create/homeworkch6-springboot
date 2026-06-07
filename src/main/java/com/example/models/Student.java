package com.example.models;

import javax.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String major;
    private Double grade;

    public Student() {}

    public Student(Integer id, String name, String major, Double grade) {
        this.id    = id;
        this.name  = name;
        this.major = major;
        this.grade = grade;
    }

    public Integer getId()             { return id; }
    public void    setId(Integer id)   { this.id = id; }

    public String  getName()           { return name; }
    public void    setName(String n)   { this.name = n; }

    public String  getMajor()          { return major; }
    public void    setMajor(String m)  { this.major = m; }

    public Double  getGrade()          { return grade; }
    public void    setGrade(Double g)  { this.grade = g; }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', major='" + major + "', grade=" + grade + '}';
    }
}
