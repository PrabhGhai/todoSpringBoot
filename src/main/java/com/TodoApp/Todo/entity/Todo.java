package com.TodoApp.Todo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

@Entity
@Data    //contains getters and setters
@AllArgsConstructor
@NoArgsConstructor

public class Todo {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)   // relies on db auto increment
      private Long id;
      private String title;
      private String description;
}
