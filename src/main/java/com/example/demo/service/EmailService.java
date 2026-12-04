package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.example.demo.model.BookingRequest;

@Service
public class EmailService 
{
	@Autowired
	private JavaMailSender mailSender;
	
	public void sendBookingConfirmationEmail(BookingRequest request)
	{	
		String subject = "🎉 Booking Confirmed – Welcome to Dass Suites!";

		String body = "Dear "+ request.getFirstName()+" " + request.getLastName()+",\n\n"
		    + "Thank you for choosing Dass Suites! We're excited to host you and ensure your stay is comfortable and memorable. 🏨\n\n"
		    + "📅 Booking Details\n"
		    + "• Check-in Date: "+ request.getCheckInDate()+"\n"
		    + "• Check-out Date: " +request.getCheckOutDate()+"\n"
		    + "• Room Type: "+request.getRoomType()+"\n"
		    + "• Number of Guests: "+request.getGuests()+"\n"
		    + "• Booking ID: "+request.getCustomerId()+"\n\n"
		    + "📍 Hotel Address\n"
		    + "13, Vasvani Layout, Challaghatta Jct Rd, behind Embassy Golf Link Business, Park Domlur\n"
		    + "Bengaluru, Karnataka 560037\n"
		    + "+91 9845828876\n\n"
		    + "📞 Need to Cancel?\n"
		    + "If you wish to cancel your booking, please call us directly at +91 9845828876. "
		    + "Cancellations via email or app are not accepted to ensure prompt and secure handling.\n\n"
		    + "💬 Questions or Special Requests?\n"
		    + "Feel free to reach out to us at reservations@dasssuites.com or call us anytime. We're here to help!\n\n"
		    + "We look forward to welcoming you soon. Safe travels! ✈️\n\n"
		    + "Warm regards,\n"
		    + "The Dass Suites Team\n"
		    + "https://dasssuites.com";
		
		SimpleMailMessage message = new SimpleMailMessage();
		
		message.setFrom("reservations@dasssuites.com");
		message.setTo(request.getEmail());
		message.setSubject(subject);
		message.setText(body);
		
		mailSender.send(message);
	}
	
	public void sendBookingAlertToOwner(BookingRequest request)
	{
		String subject = "📢 New Booking Alert – Action Required";

		String body = "Hello Team,\n\n"
		    + "A new booking has been made. Please review the details below and proceed with confirmation:\n\n"
		    + "👤 Guest Name: " + request.getFirstName() + " " + request.getLastName() + "\n"
		    + "🏨 Room Type: " + request.getRoomType() + "\n"
		    + "👥 Number of Guests: " + request.getGuests() + "\n"
		    + "📞 Contact Number: " + request.getPhoneNumber() + "\n"
		    + "🔐 Booking ID (verify last 4 digits with guest): " + request.getCustomerId() + "\n"
		    + "📅 Check-in Date: " + request.getCheckInDate() + "\n"
		    + "📅 Check-out Date: " + request.getCheckOutDate() + "\n\n"
		    + "Please ensure all details are verified and the room is prepared accordingly.\n\n"
		    + "Thanks,\n"
		    + "Dass Suites Reservations";
		
		SimpleMailMessage message = new SimpleMailMessage();
		
		message.setFrom("reservations@dasssuites.com");
		message.setSubject(subject);
		message.setTo("dasshotels@gmail.com");
		message.setText(body);
		
		mailSender.send(message);
	}
}
