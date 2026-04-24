package com.exploreindia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.exploreindia.entity.UserReg;
import com.exploreindia.service.UserRegServiceImpl;

import jakarta.servlet.http.HttpSession;

@RestController
@CrossOrigin("*")
public class UserController {
	
	@Autowired
	private UserRegServiceImpl userRegService;
	
//	POST method to save registration data
	@PostMapping("/register")
	public UserReg userReg(@RequestBody UserReg user) {
		
		user.setRole("user");
		System.out.println(user);  // Hardcoded role
		
		// Calls the saveRegisterUser() method in UserRegServiceImpl to save user to DB
		// and returns the saved user object as response
		return userRegService.saveRegisterUser(user);
	}
	
	
	@PostMapping("/login")
	public UserReg login(@RequestBody UserReg userReg) {
		System.out.println(userReg);
		return userRegService.login(userReg);
	}
	
	
	@PostMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate(); // Ends the session
	    return "User logged out successfully.";
	}

}
