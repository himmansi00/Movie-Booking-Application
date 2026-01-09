package com.mba.MovieBookingApplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mba.MovieBookingApplication.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long>
{
//	List<Booking> findByUserId(Long userId);
//	List<Booking> findByShowId(Long showId);
	
	List<Booking> findByUser_Id(Long userId);
	List<Booking> findByShow_Id(Long showId);

}
