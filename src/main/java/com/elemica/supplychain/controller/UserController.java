package com.elemica.supplychain.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elemica.supplychain.model.User;
import com.elemica.supplychain.service.UserServiceImpl;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	private UserServiceImpl userService;
	
	/**
	 * This method is used to create user 
	 * @param user
	 * @return User
	 */
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {

		User newUser = null;
		try {
			if (user != null) {
				newUser = userService.createUser(user);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return new ResponseEntity<>(newUser, HttpStatus.CREATED);

	}
	
	
	/**
	 * This method is used to get the user details by providing input as userId
	 * @param userId
	 * @return User
	 */
	@GetMapping
	public ResponseEntity<User> getUserDetails(@RequestBody String userId) {
		User newUser = null;
		if (userId != null) {
			newUser = userService.getUserDetails(userId);
		}

		return new ResponseEntity<>(newUser, HttpStatus.OK);

	}

}
