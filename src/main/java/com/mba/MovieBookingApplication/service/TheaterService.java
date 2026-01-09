package com.mba.MovieBookingApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mba.MovieBookingApplication.dto.TheaterDTO;
import com.mba.MovieBookingApplication.entity.Theater;
import com.mba.MovieBookingApplication.repository.TheaterRepository;

@Service
public class TheaterService 
{
	
	@Autowired
	private TheaterRepository theaterRepository;
	
	public Theater addTheater(TheaterDTO theaterDTO)
	{
		Theater theater = new Theater();
		
		theater.setTheaterName(theaterDTO.getTheaterName());
		theater.setTheaterLocation(theaterDTO.getTheaterLocation());
		theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
		theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());
		
		return theaterRepository.save(theater);
	}
	
	public List<Theater> getTheaterByLocation(String location)
	{
		Optional<List<Theater>> listOfTheaterBox = theaterRepository.findByTheaterLocation(location);
		
		if(listOfTheaterBox.isPresent())
		{
			return listOfTheaterBox.get();
		}
		else
		{
			throw new RuntimeException("No theater found in this locaton" + location);
		}
	}
	
	public Theater updateTheater(Long id, TheaterDTO theaterDTO)
	{
		Theater theater = theaterRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No theater found for this id" + id));
		
		theater.setTheaterName(theaterDTO.getTheaterName());
		theater.setTheaterLocation(theaterDTO.getTheaterLocation());
		theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
		theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());
		
		return theaterRepository.save(theater);
	}
	
	public void deleteTheater(Long id)
	{
		theaterRepository.deleteById(id);
	}

}
