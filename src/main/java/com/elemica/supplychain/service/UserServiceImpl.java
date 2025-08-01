package com.elemica.supplychain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elemica.supplychain.dao.UserRepository;
import com.elemica.supplychain.model.User;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	public User createUser(User user) {
		// TODO Auto-generated method stub
		User user1 = userRepository.save(user);
		return user1;
	}

	@Override
	public User getUserDetails(String userId) {
		
		User user1 = userRepository.findByUserId(userId);
		
		return user1;
	}

	

}
