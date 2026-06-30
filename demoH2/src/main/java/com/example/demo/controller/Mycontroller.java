package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.repository.Myrepo;

@RestController
public class Mycontroller {
	
	@Autowired
	private Myrepo repos;
	
	@PostMapping("/addEmployee")
	public String addEmployee(@RequestBody com.example.demo.entity.employee employee) {
		repos.save(employee);
		return "Employee data successfully saved";
		
	}
	
}
