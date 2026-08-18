package com.jsp.Emp_mng_sys.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Emp_mng_sys.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>
{

	Optional<User> findByEmail(String email);
}
