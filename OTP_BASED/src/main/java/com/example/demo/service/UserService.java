package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.entity.User_OTP;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.User_Otp_Repository;

@Service
public class UserService {
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	User_Otp_Repository userRepoOtp;
	
	@Autowired
	JavaMailSender mailSender;
	
	public void register(User user)
	{ 
		userRepo.save(user); 
	}
	
	public boolean loginAndGenerateOTP(String emailId, String password) {
		User user = userRepo.findByEmailId(emailId);
		if (user == null) {
			return false;
		}
		
		if (!user.getPassword().equals(password)) {
			return false;
		}
		
		int otpNum= new Random().nextInt(900000) + 100000;
		String otp = String.valueOf(otpNum); //Convert int to String 
		
		User_OTP userOtp = new User_OTP();
		userOtp.setOtp(otp);
		userOtp.setUser_id(user.getId());
		userOtp.setCreatedTime(LocalDateTime.now());
		userRepoOtp.save(userOtp);
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(user.getEmailId());
		message.setSubject("Your otp code");
		message.setText("Hello " + user.getName() + ". Your Otp code is : " + otp + " .Your OTP will expire after 2 minutes");
		mailSender.send(message);
		return true;
	}
	
	public String verifyOtp(String otp) {

	    User_OTP userOtp = userRepoOtp.findByOtp(otp);

	    if (userOtp == null) {
	        return "INVALID";
	    }

	    LocalDateTime expiryTime = userOtp.getCreatedTime().plusMinutes(2);

	    if (LocalDateTime.now().isAfter(expiryTime)) {
	        return "EXPIRED";
	    }

	    return "VALID";
	}
}
