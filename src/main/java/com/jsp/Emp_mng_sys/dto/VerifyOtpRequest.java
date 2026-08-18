package com.jsp.Emp_mng_sys.dto;

import lombok.Data;

@Data
public class VerifyOtpRequest {
	private String email;
	private String otp;

}
