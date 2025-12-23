package com.example.todo_app.dto;

public class TodoDto {
	
	private Long id;
	private String title;
	private String description; 
	private boolean completd;
	
	
	
	public TodoDto() {
	}

	public TodoDto(Long id, String title, String description, boolean completd) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.completd = completd;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isCompletd() {
		return completd;
	}

	public void setCompletd(boolean completd) {
		this.completd = completd;
	}
}
