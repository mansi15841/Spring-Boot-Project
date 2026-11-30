package com.learning.boot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.learning.boot.Service.UserService;
import com.learning.boot.entity.User;

import jakarta.validation.Valid;


@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	public UserController(UserService userService) {
		// TODO Auto-generated constructor stub
		this.userService = userService;
	}
	
	@PostMapping("/saveUser")
	public ResponseEntity<User> saveUser(@Valid @RequestBody User user) {
		userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user);
	}
	
	@GetMapping("getUserById/{id}")
	public ResponseEntity<User> getUserById(@PathVariable int id){
		User user = userService.getUserById(id);
		return ResponseEntity.ok(user);
	}
	
	@GetMapping("getAllUsers")
	public ResponseEntity<List<User>> getAllUsers(){
		List<User> list = userService.getAllUsers();
		return ResponseEntity.ok(list);
	}
	
	@PutMapping("updateUser/{id}")
	public ResponseEntity<User> updateUser(@PathVariable("id") int id, @Valid @RequestBody User updatedUser){
		return ResponseEntity.ok(userService.updateUser(id, updatedUser));
		
	}
	
	@DeleteMapping("deleteUser/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable("id") int id){
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();	
	}
	
}
