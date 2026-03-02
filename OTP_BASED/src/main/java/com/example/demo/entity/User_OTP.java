package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_otp")
public class User_OTP {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "otpid")
	private int otpid;
	
	@Column(name = "otp")
	private String otp;
	
	@Column(name = "userid")
	private int user_id;
	
	@Column(name = "created_at")
	LocalDateTime createdTime;
	
	public User_OTP() {
		
	}
	
	public User_OTP(String otp, int user_id, LocalDateTime createdTime) {
		this.otp = otp;
		this.user_id = user_id;
		this.createdTime = createdTime;
	}
	
	public int getOtpid() {
		return otpid;
	}
	
	public String getOtp() {
		return otp;
	}
	
	public int getUser_id() {
		return user_id;
	}
	
	public LocalDateTime getCreatedTime() {
		return createdTime;
	}
	
	public void setOtpid(int otpid) {
		this.otpid = otpid;
	}
	
	public void setOtp(String otp) {
		this.otp= otp;
	}
	
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	
	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}
	
}
