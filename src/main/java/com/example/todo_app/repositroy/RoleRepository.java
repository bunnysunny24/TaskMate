package com.example.todo_app.repositroy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo_app.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{
	
	Role findByName(String name);

}
