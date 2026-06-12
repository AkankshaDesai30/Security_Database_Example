package com.jsp.Security_Db.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jsp.Security_Db.entity.UserEntity;
import com.jsp.Security_Db.repository.UserRepo;

@Service
public class MainService implements UserDetailsService {

	@Autowired
	UserRepo r;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity user=r.findByusername(username).
				orElseThrow(()->new UsernameNotFoundException("user Not found"));
		return User.builder()
				.username(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
	}
	

}
