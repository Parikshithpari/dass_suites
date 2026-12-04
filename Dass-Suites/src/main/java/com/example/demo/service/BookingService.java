package com.example.demo.service;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.enums.Occupancy;
import com.example.demo.enums.RoomType;
import com.example.demo.model.BookingRequest;
import com.example.demo.repository.BookingRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService 
{

    @Autowired
    private BookingRepository repo;

    @Autowired
    private EmailService mailService;

    private boolean isValidRequest(BookingRequest request) 
    {
        return request != null &&
               isNotBlank(request.getFirstName()) &&
               isNotBlank(request.getLastName()) &&
               isNotBlank(request.getPhoneNumber()) &&
               isNotBlank(request.getEmail()) &&
               isNotBlank(request.getCity()) &&
               isNotBlank(request.getState()) &&
               request.getCheckInDate() != null &&
               request.getCheckOutDate() != null &&
               request.getGuests() != null &&
               request.getRoomType() != null;
    }

    private boolean isNotBlank(String value) 
    {
        return value != null && !value.trim().isEmpty();
    }

    @CachePut(key = "#result.customerId", value = "BookingRequest")
    @Transactional
    @Async
    public CompletableFuture<BookingRequest> confirmTheBooking(BookingRequest request)
    {
        if (!isValidRequest(request))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid booking request data");
        }

        String prefix;
        if (RoomType.DELUXE.equals(request.getRoomType()) || Occupancy.SINGLE.equals(request.getOccupancy()))
        {
            prefix = "Deluxe_Single";
        } 
        else if (RoomType.DELUXE.equals(request.getRoomType()) || Occupancy.DOUBLE.equals(request.getOccupancy())) 
        {
            prefix = "Deluxe_Double_";
        } 
        else if (RoomType.SUITE.equals(request.getRoomType()) || Occupancy.SINGLE.equals(request.getOccupancy())) 
        {
            prefix = "Suite_Single_";
        }
        else if (RoomType.SUITE.equals(request.getRoomType()) || Occupancy.DOUBLE.equals(request.getOccupancy())) 
        {
            prefix = "Suite_Double_";
        } 
        else 
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid room type");
        }

        String customerId = prefix + (1000 + new Random().nextInt(9000));
        request.setCustomerId(customerId);
        
        mailService.sendBookingConfirmationEmail(request);
        mailService.sendBookingAlertToOwner(request);

        return CompletableFuture.completedFuture(repo.save(request));
    }
    
    @Cacheable(value = "BookingRequest", key = "#request.customerId")
    @Async
    public CompletableFuture<Page<BookingRequest>> getAllBookingRequests(int page, int size)
    {
    	Pageable pagable = PageRequest.of(page, size);
    	Page<BookingRequest> requestPage = repo.findAll(pagable);
    	
    	if(requestPage.hasContent())
    	{
    		return CompletableFuture.completedFuture(requestPage);
    	}
    	else 
		{
		    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "There are no users yet");
		}
    }
}