package com.example.springrest.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.springrest.dao.StudentInterface;
import com.example.springrest.entity.StudentEntity;
import com.example.springrest.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/m1")
@CrossOrigin
@EnableSpringDataWebSupport

public class MainController {
	
	@Autowired
	StudentInterface stud;
	@Autowired
	UserService service;
	@Autowired
   RestTemplate temp;


	@GetMapping("/")	
	public ResponseEntity<String> f1() {
		return new ResponseEntity<String>("welcome to controller",HttpStatus.OK);// to show status we use response entity
	}
	@GetMapping("/m1")	
	public String f2() {
		return "<h1>Inside the other mapping</h1>";
	}
	@GetMapping("/allstudents")
	public ResponseEntity<List<StudentEntity>> f3(){
		List<StudentEntity> std=stud.findAll();
		if(std==null) {
			return new ResponseEntity(HttpStatus.NOT_FOUND);
		}
		else {
			return new ResponseEntity<List<StudentEntity>>(std,HttpStatus.OK);
		}
		
		
	}
	@GetMapping("/id/{id}")
	public Optional<StudentEntity> f4(@PathVariable String id){
		return stud.findById(id);
		
	}
	@GetMapping("/name/{name}")
	public List<StudentEntity> f5(@PathVariable String name){ //to use list in interface we need to declare
		return stud.findByName(name);
		
	}
	@PostMapping("/useradd")
	public ResponseEntity<String> f6(@Valid @RequestBody StudentEntity std) throws Exception{
		return ResponseEntity.ok(service.addUser(std));
	
	}
	@GetMapping("/student")
	public String f12(){
	return temp.getForObject("http://localhost:9011/mail/test",String.class);
	
}
}
