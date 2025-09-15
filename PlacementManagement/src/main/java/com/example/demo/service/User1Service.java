package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User1;
import com.example.demo.repository.StudentRepository;

@Service
public class User1Service {
	
	@Autowired
	public StudentRepository strepo;
	
	public User1 addUser1(User1 ud) {
		return strepo.save(ud);
	}
	
	public List<User1>  getUser1(){
		return strepo.findAll();
		
	}
	
	public void deleteUser1(int id1) {
		strepo.deleteById(id1);
	}
	
	public User1 updateUser1(User1 ud) {
		Integer id=ud.getId();
		User1 ud1=strepo.findById(id).get();
		ud1.setName(ud.getName());
		ud1.setType(ud.getType());
		ud1.setPassword(ud.getPassword());
		return strepo.save(ud1);
	}

}
