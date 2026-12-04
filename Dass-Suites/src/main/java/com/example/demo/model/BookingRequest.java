package com.example.demo.model;

import java.time.LocalDate;
import com.example.demo.enums.Guests;
import com.example.demo.enums.Occupancy;
import com.example.demo.enums.RoomType;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class BookingRequest 
{
	@Id
	private String customerId;
	
	@Column(nullable = false)
	private String firstName;
	
	@Column(nullable = false)
	private String lastName;
	
	@Column(nullable = false)
	@JsonAlias({"phone","phoneNumber"})
	private String phoneNumber;
	
	@Column(nullable = false)
	private String email;
	
	private String pincode;
	
	@Column(nullable = false)
	private String state;
	
	@Column(nullable = false)
	private String city;
	
	@Column(nullable = false)
	@JsonProperty("checkin")
	private LocalDate checkInDate;
	
	@Column(nullable = false)
	@JsonProperty("checkout")
	private LocalDate checkOutDate;
	
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Guests guests;
	
	@Column(nullable = false, length = 25)
	@Enumerated(EnumType.STRING)
	@JsonProperty("room")
	private RoomType roomType;
	
	@Column(nullable = false, length = 25)
	@Enumerated(EnumType.STRING)
	private Occupancy occupancy;

	public BookingRequest(String customerId, String firstName, String lastName, String phoneNumber, String email,
			String pincode, String state, String city, LocalDate checkInDate, LocalDate checkOutDate, Guests guests,
			RoomType roomType, Occupancy occupancy) 
	{
		super();
		this.customerId = customerId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.pincode = pincode;
		this.state = state;
		this.city = city;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
		this.guests = guests;
		this.roomType = roomType;
		this.occupancy = occupancy;
	}

	public BookingRequest() 
	{
		super();
	}

	public String getCustomerId() 
	{
		return customerId;
	}

	public void setCustomerId(String customerId) 
	{
		this.customerId = customerId;
	}

	public String getFirstName() 
	{
		return firstName;
	}

	public void setFirstName(String firstName) 
	{
		this.firstName = firstName;
	}

	public String getLastName() 
	{
		return lastName;
	}

	public void setLastName(String lastName) 
	{
		this.lastName = lastName;
	}

	public String getPhoneNumber() 
	{
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) 
	{
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() 
	{
		return email;
	}

	public void setEmail(String email) 
	{
		this.email = email;
	}

	public String getPincode() 
	{
		return pincode;
	}

	public void setPincode(String pincode) 
	{
		this.pincode = pincode;
	}

	public String getState() 
	{
		return state;
	}

	public void setState(String state)
	{
		this.state = state;
	}

	public String getCity()
	{
		return city;
	}

	public void setCity(String city) 
	{
		this.city = city;
	}

	public LocalDate getCheckInDate() 
	{
		return checkInDate;
	}

	public void setCheckInDate(LocalDate checkInDate) 
	{
		this.checkInDate = checkInDate;
	}

	public LocalDate getCheckOutDate() 
	{
		return checkOutDate;
	}

	public void setCheckOutDate(LocalDate checkOutDate)
	{
		this.checkOutDate = checkOutDate;
	}

	public Guests getGuests()
	{
		return guests;
	}

	public void setGuests(Guests guests)
	{
		this.guests = guests;
	}

	public RoomType getRoomType() 
	{
		return roomType;
	}

	public void setRoomType(RoomType roomType)
	{
		this.roomType = roomType;
	}

	public Occupancy getOccupancy() 
	{
		return occupancy;
	}

	public void setOccupancy(Occupancy occupancy) 
	{
		this.occupancy = occupancy;
	}
}
