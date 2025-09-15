package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User1;
import com.example.demo.service.User1Service;

@RestController
public class User1Controller {
	
	@Autowired
	public User1Service us;
	
	@PostMapping("/addud")
	public User1 regUser1(@RequestBody User1 ud) {
		return us.addUser1(ud);
	}
	
	@GetMapping("/getud")
	public List<User1> getUs(){
		return us.getUser1();
	}
	
	@DeleteMapping("/deleteud/{id1}")
	public void deleteUser1(@PathVariable("id1") Integer id1) {
	    us.deleteUser1(id1);
	}
	
	@PutMapping("/updateud")
	public User1 updateUser1(@RequestBody User1 ud) {
		return us.updateUser1(ud);
	}

}
