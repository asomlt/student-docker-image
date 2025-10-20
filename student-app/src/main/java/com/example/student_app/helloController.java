package com.example.student_app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {
	@Autowired
	StudentRepo repo;
	@RequestMapping("/")
	public List<StudentEntity> hello() {
		return repo.findAll();
		System.out.print("");
	}

}
