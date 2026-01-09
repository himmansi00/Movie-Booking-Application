package com.mba.MovieBookingApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mba.MovieBookingApplication.dto.LoginRequestDTO;
import com.mba.MovieBookingApplication.dto.LoginResponseDTO;
import com.mba.MovieBookingApplication.dto.RegisterRequestDTO;
import com.mba.MovieBookingApplication.entity.User;
import com.mba.MovieBookingApplication.service.AuthenticationService;

@RestController
@RequestMapping("/api/auth")
public class AuthController 
{
	
	@Autowired
	private AuthenticationService authenticationService;

	@PostMapping("/registernormaluser")
	public ResponseEntity<User> registerNormalUser(
	        @RequestBody RegisterRequestDTO registerRequestDTO) {

	    return ResponseEntity.ok(
	            authenticationService.registerNormalUser(registerRequestDTO)
	    );
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> Login(@RequestBody LoginRequestDTO loginRequestDTO)
	{
		return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
	}

	
}
