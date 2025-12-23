package com.example.todo_app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_app.dto.TodoDto;
import com.example.todo_app.service.TodoService;

@RestController
@RequestMapping("/todo")
public class TodoController {
	
	private TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<TodoDto> Addingtodo(@RequestBody TodoDto todoDto) {
		TodoDto savedTodo = todoService.addthins(todoDto);
		return new ResponseEntity<>(savedTodo, HttpStatus.OK);
		
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("{id}")
	public ResponseEntity<TodoDto> gettingtodo(@PathVariable("id") Long todoid){
		TodoDto gettodo = todoService.gettodo(todoid);
		return new ResponseEntity<>(gettodo, HttpStatus.OK);
	}
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<List<TodoDto>> getalltodo() {
		List<TodoDto> getalltodo = todoService.getalltodos();
		//return new ResponseEntity<>(getalltodo, HttpStatus.OK);
		return ResponseEntity.ok(getalltodo);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("{id}")
	public ResponseEntity<TodoDto> updatetodo(@PathVariable("id") Long TodoId, 
			@RequestBody TodoDto todoDto) {
		TodoDto updatedtodo = todoService.updatetodo(TodoId, todoDto);
		return ResponseEntity.ok(updatedtodo);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("{id}")
	public ResponseEntity<String> Deletetodo(@PathVariable("id") Long TodoID){
		todoService.deletetodo(TodoID);
		return ResponseEntity.ok("Deleted Sucessfully");
		
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("{id}/complete")
	public ResponseEntity<TodoDto> compleytetodo(@PathVariable("id") Long todoId){
		TodoDto updatedtdo = todoService.completeTodo(todoId);
		return ResponseEntity.ok(updatedtdo);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("{id}/Incomplete")
	public ResponseEntity<TodoDto> incompleytetodo(@PathVariable("id") Long todoId){
		TodoDto updatedtdo = todoService.completeTodo(todoId);
		return ResponseEntity.ok(updatedtdo);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping
	public ResponseEntity<String> deletealltodo(){
		todoService.deletealltodo();
		return ResponseEntity.ok("deleted all");
	}
}
