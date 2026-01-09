package com.mba.MovieBookingApplication.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mba.MovieBookingApplication.entity.Theater;

public interface TheaterRepository extends JpaRepository<Theater, Long>
{
//	Optional<List<Theater>> findByLocation(String location);
	Optional<List<Theater>> findByTheaterLocation(String location);

}
