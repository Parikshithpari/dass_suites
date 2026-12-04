package com.example.demo.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.BookingRequest;
import com.example.demo.service.BookingService;

@RestController
public class BookingController 
{
	@Autowired
	private BookingService service;
	
	@PostMapping(value = "/booking", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public ResponseEntity<String> confirmTheBooking(@ModelAttribute BookingRequest request)
	{
		service.confirmTheBooking(request);
		return ResponseEntity.accepted().body("Booking confirmed");
	}
	
	@PostMapping(value = "/booking", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> confirmJsonBooking(@RequestBody BookingRequest request) 
	{
	    service.confirmTheBooking(request);
	    return ResponseEntity.accepted().body("Booking started");
	}

	@GetMapping("/admin/getAllRequests")
	public CompletableFuture<Page<BookingRequest>> getAllTheBookingRequests(@RequestParam(defaultValue = "0") int page,
														 @RequestParam(defaultValue = "25") int size)
	{
		return service.getAllBookingRequests(page, size);
	}
	
	@GetMapping("/ping")
	public ResponseEntity<String> ping()
	{
		return ResponseEntity.ok("Yes, Im Alive :)");
	}
}
