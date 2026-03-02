package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@Controller
public class UserController {
	
	UserService userServ;
	
	@Autowired
	public UserController(UserService userServ) {
		this.userServ = userServ;
	}
	
	@GetMapping("/")
	public String displaySignUpPage() {
		return "index";
	}
	
	@PostMapping("/register")
	public String registerUser(@ModelAttribute User user) {
		 userServ.register(user);
		 System.out.println("Registration successfull");
		 return "login";
	}
	@GetMapping("/login")
	public String displayLogin() {
		return "login";
	}
	
	@PostMapping("/login")
	public String loginUser(@RequestParam String emailId, @RequestParam String password) {
		boolean status = userServ.loginAndGenerateOTP(emailId, password);
		if (status == true) {
			return "otp";
		} else {
			return "loginFail";
		}		
		
	}
	
	@PostMapping("/verifyOTP")
	public String verifyOTP(@RequestParam String otp) {

	    String status = userServ.verifyOtp(otp);

	    if (status.equals("VALID")) {
	        return "homepage";
	    } 
	    else if (status.equals("EXPIRED")) {
	        return "expiration";
	    } 
	    else {
	        return "loginFail";
	    }
	}
}
