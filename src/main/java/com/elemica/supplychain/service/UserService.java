package com.elemica.supplychain.service;

import com.elemica.supplychain.model.User;

public interface UserService {
	
	User createUser(User user);
	
	User getUserDetails(String userId);

}
