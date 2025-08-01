package com.elemica.supplychain.dao;


import org.springframework.stereotype.Repository;

import com.elemica.supplychain.model.User;

@Repository
public class UserRepository{
	
        public User save(User user) {
			return user;
		}

		public User findByUserId(String userId) {
			// TODO Auto-generated method stub
			User user = new User();
			user.setUid("4564");
			user.setUname("Sajid");
			user.setAdress("Banglore");
			user.setPhoneNo(2343);
			return user;
		}
}
