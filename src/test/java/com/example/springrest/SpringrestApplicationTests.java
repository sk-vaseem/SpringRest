package com.example.springrest;

import static org.junit.jupiter.api.Assertions.fail;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.example.springrest.entity.StudentEntity;
import com.example.springrest.service.UserService;

@SpringBootTest
@ActiveProfiles("h2")
class SpringrestApplicationTests {
	@Autowired
	UserService service;

	@Test
	void contextLoads() {
	}
	@Test
	void case1() throws ParseException {
		StudentEntity ob=new StudentEntity();
		ob.setSid("1002");
		ob.setName("kavya");
		ob.setUsername("kavya@gmail.com");
		ob.setPassword("kavya12A@@");
		ob.setDob(new SimpleDateFormat("yyyy-MM-dd").parse("2025-12-12"));
		ob.setSalary(1000.00f);
		ob.setPhonenumber("8688520664");
		ob.setMarks(100);
		try {
			service .addUser(ob);
			
			
		}catch(Exception e) {
			fail();
			
		}
	}

}
