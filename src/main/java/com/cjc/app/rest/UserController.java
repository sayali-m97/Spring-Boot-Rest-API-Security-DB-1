package com.cjc.app.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.User;
import com.cjc.app.service.UserService;

@RestController
public class UserController {

	private UserService userservice;

	public UserController(UserService userservice) {
		super();
		this.userservice = userservice;
	}
	
	//---------------------------------------------------------
				//to add user in database 
				//POST : http://localhost:9090/users
	//----------------------------------------------------------
	@PostMapping(value = "/users")
	public ResponseEntity<User> addUser(@RequestBody User user)
	{
		User saveUser = userservice.saveUser(user);
		if(saveUser != null)
		{
			return new ResponseEntity<User>(saveUser, HttpStatus.CREATED);
		}
		return new ResponseEntity<User>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping(value = "/welcome")
	public String welcome()
	{
		return "Welcome Page Called.....";
	}
	
	@GetMapping(value = "/home")
	public String home()
	{
		return "Home Page Called..........";
	}
	
	@GetMapping(value = "/student")
	public String studentPage()
	{
		return "Student Page Called........";
	}
	
	@GetMapping(value = "/teacher")
	public String teacherPage()
	{
		return "Teacher Page Called............";
	}
	
	@GetMapping(value = "/admin")
	public String adminPage()
	{
		return "Admin Page Called............";
	}
}
