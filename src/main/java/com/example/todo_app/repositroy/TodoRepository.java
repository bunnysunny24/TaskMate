package com.example.todo_app.repositroy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo_app.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{

}
