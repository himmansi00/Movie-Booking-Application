package com.mba.MovieBookingApplication.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mba.MovieBookingApplication.entity.User;

public interface UserRepository extends JpaRepository<User, Long>
{
	Optional<User> findByUsername(String username);

}
