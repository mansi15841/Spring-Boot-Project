package com.learning.boot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
	
	@Id
	@NotNull(message = "Id is required")
	@Positive(message = "Id must be greater than 0")
	private int id;
	
	@NotBlank(message = "Name is required")
	private String name;
	
	@NotBlank(message = "Password is required")
	@Size(min = 6, message = "password should be at least 6 characters")
	private String password;
	
	@NotBlank(message = "email is required")
	@Email(message = "email is required")
	private String email;
}
