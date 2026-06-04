package com.todo.todo_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private boolean completed = false;

    public Todo() {}

    public Todo(String title) {
        this.title = title;
    }

    public Long getId()                 { return id; }
    public String getTitle()            { return title; }
    public boolean isCompleted()        { return completed; }

    public void setId(Long id)          { this.id = id; }
    public void setTitle(String title)  { this.title = title; }
    public void setCompleted(boolean c) { this.completed = c; }
}