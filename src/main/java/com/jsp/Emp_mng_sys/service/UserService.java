package com.jsp.Emp_mng_sys.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jsp.Emp_mng_sys.dto.RegisterRequest;
import com.jsp.Emp_mng_sys.entity.User;
import com.jsp.Emp_mng_sys.repository.UserRepository;
import com.jsp.Emp_mng_sys.util.OtpGenerator;

@Service
public class UserService 
{
	private UserRepository userRepository;
	private EmailService emailService;
	private PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, EmailService emailService, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.emailService = emailService;
		this.passwordEncoder = passwordEncoder;
	}

	public String register(RegisterRequest registerRequest)
	{
		Optional<User> ou= userRepository.findByEmail(registerRequest.getEmail());
		if(ou.isPresent())
		{
			return "emailId aready exist";
		}
		else
		{
			User user = new User();
			user.setName(registerRequest.getName());
			user.setEmail(registerRequest.getEmail());
			user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
			user.setRole("USER_ROLE");
			user.setVerified(false);
			String otp = OtpGenerator.generateOtp();
			user.setOtp(otp);
			user.setOtpexpirytime(LocalDateTime.now().plusMinutes(5));
			userRepository.save(user);
			emailService.sendOtp(registerRequest.getEmail(), otp);
			return "Please check yur mail for otp";
			
		}
	}
}
