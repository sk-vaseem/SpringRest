package com.example.springrest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.springrest.dao.StudentInterface;
import com.example.springrest.entity.StudentEntity;
//in dao we call service
@Service

public class UserService {
	@Autowired
	StudentInterface dao;
	@Value("${err1}")
	String s1;
	public String addUser(StudentEntity ob) throws Exception {
		if(dao.findById(ob.getSid()).isPresent()) {
			throw new Exception("User already exists");
		}
		dao.save(ob);
		return s1;
	}
	

}
