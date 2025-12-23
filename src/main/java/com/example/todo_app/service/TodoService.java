package com.example.todo_app.service;

import java.util.List;

import com.example.todo_app.dto.TodoDto;

public interface TodoService {
	TodoDto addthins(TodoDto todoDto);
	TodoDto gettodo(Long id);
	List<TodoDto> getalltodos();
	TodoDto updatetodo(Long id, TodoDto todoDto);
	void deletetodo(Long id);
	TodoDto completeTodo(Long id);
	TodoDto incompletetodo(Long id);
	void deletealltodo();
}
