package com.example.springrest.exception;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice  //user defined exception any exception raised controll comes here first
public class UserValidation { //string,string show column name and message
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> f1(MethodArgumentNotValidException man){
		Map<String,String> errors=new HashMap<String,String>();
		man.getBindingResult().getAllErrors().forEach((x)->{errors.put(((FieldError)x).getField(),x.getDefaultMessage());});
		return ResponseEntity.badRequest().body(errors);
		
				                          
		
	}
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> f2(Exception e){
		return ResponseEntity.badRequest().body(e.getMessage());
	}

}
