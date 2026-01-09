package com.mba.MovieBookingApplication.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mba.MovieBookingApplication.dto.BookingDTO;
import com.mba.MovieBookingApplication.entity.Booking;
import com.mba.MovieBookingApplication.entity.BookingStatus;
import com.mba.MovieBookingApplication.entity.Show;
import com.mba.MovieBookingApplication.entity.User;
import com.mba.MovieBookingApplication.repository.BookingRepository;
import com.mba.MovieBookingApplication.repository.ShowRepository;
import com.mba.MovieBookingApplication.repository.UserRepository;

@Service
public class BookingService 
{
	
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private ShowRepository showRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public Booking createBooking(BookingDTO bookingDTO)
	{
		Show show = showRepository.findById(bookingDTO.getShowId())
				                  .orElseThrow(() -> new RuntimeException("Show not found"));
		
		if(!isSeatsAvailable(show.getId(), bookingDTO.getNumberOfSeats()))
		{
			throw new RuntimeException("Not enouph seat are available");
		}
		
		if(bookingDTO.getSeatNumbers().size() != bookingDTO.getNumberOfSeats())
		{
			throw new RuntimeException("Seat numbers and number of seats must be equal");
		}
		
		validateDuplicateSeats(show.getId(), bookingDTO.getSeatNumbers());
		
		User user = userRepository.findById(bookingDTO.getUserId())
				                  .orElseThrow(() -> new RuntimeException("User not found"));
		
		Booking booking = new Booking();
		
		booking.setUser(user);
		booking.setShow(show);
		booking.setNumberOfSeats(bookingDTO.getNumberOfSeats());
		booking.setSeatNumbers(bookingDTO.getSeatNumbers());
		booking.setPrice(calculateTotalAmount(show.getPrice(), bookingDTO.getNumberOfSeats()));
		booking.setBookingTime(LocalDateTime.now());
		booking.setBookingStatus(BookingStatus.PENDING);
		
		return bookingRepository.save(booking);
	}
	
	public List<Booking> getUserBooking(Long userId)
	{
		return bookingRepository.findByUser_Id(userId);
	}
	
	public List<Booking> getShowBooking(Long showId)
	{
		return bookingRepository.findByShow_Id(showId);
	}
	
	public Booking confirmBooking(Long bookingid) 
	{

	    Booking booking = bookingRepository.findById(bookingid)
	                                       .orElseThrow(() -> new RuntimeException("Booking not found"));

	    if (booking.getBookingStatus() != BookingStatus.PENDING) 
	    {
	        throw new RuntimeException("Booking is not in pending state");
	    }

	    // PAYMENT PROCESS
	    booking.setBookingStatus(BookingStatus.CONFIRMED);
	    return bookingRepository.save(booking);
	}

	public Booking cancelBooking(Long bookingId) 
	{

	    Booking booking = bookingRepository.findById(bookingId)
	                                       .orElseThrow(() -> new RuntimeException("Booking not found"));

	    validateCancellation(booking);
	    
	    booking.setBookingStatus(BookingStatus.CANCELLED);
	    return bookingRepository.save(booking);
	}
	
	public void validateCancellation(Booking booking) {

	    LocalDateTime showTime = booking.getShow().getShowTime();
	    LocalDateTime deadlineTime = showTime.minusHours(2);

	    if (LocalDateTime.now().isAfter(deadlineTime)) {
	        throw new RuntimeException("Cannot cancel the booking");
	    }

	    if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
	        throw new RuntimeException("Booking Already been cancelled");
	    }
	}


	
	public boolean isSeatsAvailable(Long showid, Integer numberOfSeats) 
	{

	    Show show = showRepository.findById(showid)
	                              .orElseThrow(() -> new RuntimeException("Show not found"));

	    int bookedSeats = show.getBookings().stream()
						      .filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELLED)
						      .mapToInt(Booking::getNumberOfSeats)
						      .sum();

	    return (show.getTheater().getTheaterCapacity() - bookedSeats) >= numberOfSeats;
	}
	
	public void validateDuplicateSeats(Long showId, List<String> seatNumbers) 
	{

	    Show show = showRepository.findById(showId)
	                             .orElseThrow(() -> new RuntimeException("Show not found"));

	    Set<String> occupiedSeats = show.getBookings().stream()
								        .filter(b -> b.getBookingStatus() != BookingStatus.CANCELLED)
								        .flatMap(b -> b.getSeatNumbers().stream())
								        .collect(Collectors.toSet());

	    List<String> duplicateSeats = seatNumbers.stream()
											     .filter(occupiedSeats::contains)
											     .collect(Collectors.toList());

	    if (!duplicateSeats.isEmpty()) 
	    {
	        throw new RuntimeException("Seats are already booked ");
	    }
	}
	
	public Double calculateTotalAmount(Double price, Integer numberOfSeats)
	{
		return price * numberOfSeats;
	}


}
