package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User1;

public interface StudentRepository extends JpaRepository<User1,Integer> {
	
	

}
