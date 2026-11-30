package com.learning.boot.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.boot.Repository.UserRepository;
import com.learning.boot.entity.User;
import com.learning.boot.exception.UserNotFoundException;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public UserService(UserRepository userRepository) {
		// TODO Auto-generated constructor stub
		this.userRepository = userRepository;
	}
	
	public User saveUser(User user) {
		System.out.println("UserService.saveUser()");
		userRepository.save(user);
		return user;
	}
	
	public User getUserById(int id) {
		return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found with id "+id));
	}
	
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	public User updateUser(int id, User updatedUser) {	
		User currUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("user not found with id "+id));
		
		currUser.setName(updatedUser.getName());
		currUser.setPassword(updatedUser.getPassword());
		currUser.setEmail(updatedUser.getEmail());
		
		return currUser;
	}
	
	public void deleteUser(int id) {
		userRepository.deleteById(id);
	}
}
