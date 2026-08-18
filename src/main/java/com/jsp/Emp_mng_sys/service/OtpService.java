package com.jsp.Emp_mng_sys.service;

import java.time.LocalDateTime;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jsp.Emp_mng_sys.dto.VerifyOtpRequest;
import com.jsp.Emp_mng_sys.entity.User;
import com.jsp.Emp_mng_sys.exception.InvalidOtpException;
import com.jsp.Emp_mng_sys.exception.UserNotFoundException;
import com.jsp.Emp_mng_sys.repository.UserRepository;

@Service
public class OtpService 
{
	private UserRepository userRepository;
	
	public OtpService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public String VerifyOtp(VerifyOtpRequest verifyOtpRequest)
	{
		Optional<User> optionaluser = userRepository.findByEmail(verifyOtpRequest.getEmail());
		if(optionaluser.isPresent())
		{
			User user = optionaluser.get();
			if(!user.getOtp().equals(verifyOtpRequest.getOtp()))
			{
				throw new InvalidOtpException("invalid otp");
			}
			if(LocalDateTime.now().isAfter(user.getOtpexpirytime()))
			{
				return "otp expired";
			}
			else
			{
				user.setVerified(true);
				user.setOtp(null);
				user.setOtpexpirytime(null);
				userRepository.save(user);
				return "otp verified successfully";
			}
		}
		else
		{
			throw new UserNotFoundException("no user found");
		}
		
	}

	

}
