package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.entity.User_OTP;

public interface User_Otp_Repository extends JpaRepository<User_OTP, Integer>{
	
	User_OTP findByOtp(String otp);
}
