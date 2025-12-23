package com.example.todo_app.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.todo_app.dto.TodoDto;
import com.example.todo_app.entity.Todo;
import com.example.todo_app.exception.ResouceNotFoundException;
import com.example.todo_app.repositroy.TodoRepository;
import com.example.todo_app.service.TodoService;

@Service
public class TodoServiceImpl implements TodoService{

	TodoRepository todoRepository;
	
	private ModelMapper modelMapper;
	
	public TodoServiceImpl(TodoRepository todoRepository, ModelMapper modelMapper) {
        this.todoRepository = todoRepository;
        this.modelMapper = modelMapper;
    }

	@Override
	public TodoDto addthins(TodoDto todoDto) {
		// TODO Auto-generated method stub
		//Todo todo = new Todo();
		//todo.setTitle(todoDto.getTitle());
		//todo.setDescription(todoDto.getDescription());
		//todo.setCompleted(todoDto.isCompletd());
		
		Todo todo = modelMapper.map(todoDto, Todo.class);
		
		Todo reult = todoRepository.save(todo);
		
	    // TodoDto saveddto = new TodoDto();
		
		//reult.setId(saveddto.getId());
		//reult.setTitle(saveddto.getTitle());
	//	reult.setDescription(saveddto.getDescription());
	//	reult.setCompleted(saveddto.isCompletd());
		
		TodoDto savedtododto = modelMapper.map(reult, TodoDto.class);
		
		return savedtododto;
	}

	@Override
	public TodoDto gettodo(Long id) {
		// TODO Auto-generated method stub
		Todo todo = todoRepository.findById(id)
				.orElseThrow(() -> new ResouceNotFoundException("Todo not found with id: " + id));
		
		return modelMapper.map(todo, TodoDto.class);
	}

	@Override
	public List<TodoDto> getalltodos() {
		// TODO Auto-generated method stub
		List<Todo> todos = todoRepository.findAll();
		return todos.stream().map((todo) -> modelMapper.map(todo, TodoDto.class)).collect(Collectors.toList());
	}

	@Override
	public TodoDto updatetodo(Long id, TodoDto todoDto) {
		// TODO Auto-generated method stub
		Todo todo = todoRepository.findById(id)
			.orElseThrow(() -> new ResouceNotFoundException("Todo not found with id: " + id));
		//todo.setTitle(todoDto.getTitle());
		//todo.setDescription(todoDto.getDescription());
		//todo.setCompleted(todoDto.isCompletd());
		modelMapper.map(todoDto, todo);
		
		Todo updatedTodo = todoRepository.save(todo);
		return modelMapper.map(updatedTodo, TodoDto.class);
	}

	@Override
	public void deletetodo(Long id) {
		// TODO Auto-generated method stub
		Todo todo = todoRepository.findById(id)
				.orElseThrow(() -> new ResouceNotFoundException("Todo not found with id: " + id));
		todoRepository.delete(todo);
	}

	@Override
	public TodoDto completeTodo(Long id) {
		// TODO Auto-generated method stub
		Todo todo = todoRepository.findById(id)
		.orElseThrow(() -> new ResouceNotFoundException("Todo not found with id: " + id));
		
		todo.setCompleted(Boolean.TRUE);
		
		Todo updated = todoRepository.save(todo);
		return modelMapper.map(updated, TodoDto.class);
	}

	@Override
	public TodoDto incompletetodo(Long id) {
		// TODO Auto-generated method stub
		Todo todo = todoRepository.findById(id)
				.orElseThrow(() -> new ResouceNotFoundException("Todo not found with id: " + id));
				
		todo.setCompleted(Boolean.FALSE);
		Todo updated = todoRepository.save(todo);
		return modelMapper.map(updated, TodoDto.class);
	}

	@Override
	public void deletealltodo() {
		// TODO Auto-generated method stub
		todoRepository.deleteAll();		
	}

}
