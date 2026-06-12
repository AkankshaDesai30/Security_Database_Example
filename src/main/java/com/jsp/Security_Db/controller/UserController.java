package com.jsp.Security_Db.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Security_Db.entity.UserEntity;
import com.jsp.Security_Db.service.UserService;

@RestController
public class UserController {
	@Autowired
	UserService service;
	
	
	@PostMapping("/save")
	public UserEntity saveEntity(@RequestBody UserEntity userEntity) {
		return service.saveEntity(userEntity);
	}
	
	@GetMapping("/akanksha")
	public String getUser() {
		return "hello";
	}
}
