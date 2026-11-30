package com.learning.boot.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.boot.Repository.UserRepository;
import com.learning.boot.entity.User;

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
	
}
