package com.jsp.Emp_mng_sys.dto;

import lombok.Data;

@Data
public class RegisterRequest {
	private String name;
	private String email;
	private String password;

}
