package com.hussen.springBoot.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Student {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Integer id;
   private String name;
   private String major;
   private Double grade;

   public Student() {
   }

   public Student(Integer id, String name, String major, Double grade) {
      this.id = id;
      this.name = name;
      this.major = major;
      this.grade = grade;
   }

   public Integer getId() {
      return this.id;
   }

   public void setId(Integer id) {
      this.id = id;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getMajor() {
      return this.major;
   }

   public void setMajor(String major) {
      this.major = major;
   }

   public Double getGrade() {
      return this.grade;
   }

   public void setGrade(Double grade) {
      this.grade = grade;
   }

   public String toString() {
      return "Student{id=" + this.id + ", name='" + this.name + '\'' + ", major='" + this.major + '\'' + ", grade=" + this.grade + '}';
   }
}
