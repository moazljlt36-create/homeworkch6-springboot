package com.example.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Course {
   @Id
   @GeneratedValue(
      strategy = GenerationType.IDENTITY
   )
   private Integer id;
   private String name;
   private String room;

   public Course() {
   }

   public Course(Integer id, String name, String room) {
      this.id = id;
      this.name = name;
      this.room = room;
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

   public String getRoom() {
      return this.room;
   }

   public void setRoom(String room) {
      this.room = room;
   }

   public String toString() {
      return "Course{id=" + this.id + ", name='" + this.name + '\'' + ", room='" + this.room + '\'' + '}';
   }
}
