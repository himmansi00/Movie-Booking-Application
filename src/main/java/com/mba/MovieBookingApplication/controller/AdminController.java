package com.mba.MovieBookingApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mba.MovieBookingApplication.dto.RegisterRequestDTO;
import com.mba.MovieBookingApplication.entity.User;
import com.mba.MovieBookingApplication.service.AuthenticationService;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController 
{
	
	@Autowired
	private AuthenticationService authenticationService;

	@PostMapping("/registeradminuser")
	public ResponseEntity<User> registerAdminUser(
	        @RequestBody RegisterRequestDTO registerRequestDTO) {

	    return ResponseEntity.ok(
	            authenticationService.registerAdminUser(registerRequestDTO)
	    );
	}
	
}
