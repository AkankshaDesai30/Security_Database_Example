package com.jsp.Security_Db.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jsp.Security_Db.entity.UserEntity;
import com.jsp.Security_Db.repository.UserRepo;

@Service
public class UserService {
	@Autowired
	private UserRepo repo;
	
	@Autowired
	private PasswordEncoder encoder;
	
	public UserEntity saveEntity(UserEntity ue) {
		ue.setPassword(encoder.encode(ue.getPassword()));
		return repo.save(ue);
	}
}
