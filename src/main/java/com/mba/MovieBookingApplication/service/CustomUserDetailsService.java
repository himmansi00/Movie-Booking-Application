package com.mba.MovieBookingApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mba.MovieBookingApplication.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		return userRepository.findByUsername(username)
				             .orElseThrow(() -> new RuntimeException("User not found"));
	}
	

}
