package com.exploreindia.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exploreindia.entity.UserReg;
import com.exploreindia.repository.RegisterRepo;


@Service
public class UserRegServiceImpl {

	@Autowired
	private RegisterRepo repo;
	
	public UserReg saveRegisterUser(UserReg user) {
		
		return repo.save(user);
	}
	
	
	public UserReg login(UserReg userReg) {
		
		Optional<UserReg> userRegi = repo.findByEmailAndPassword(userReg.getEmail(), userReg.getPassword());
		
		System.out.println(userRegi.isPresent());
		if(userRegi.isPresent()) {
			return userRegi.get();
		}
		
		return null;
	}
	
	
}
