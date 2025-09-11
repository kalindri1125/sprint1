package com.Travel_Management_System;

import static com.Travel_Management_System.MainOperation.*;

import java.math.BigInteger;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.Travel.Entity.Booking;
import com.Travel.Entity.Booking.Status;
import com.Travel.Entity.Cancellation;
import com.Travel.Entity.Customer;
import com.Travel.Entity.Hotel;
import com.Travel.Entity.Package;
import com.Travel.Entity.Payment;
import com.Travel.Entity.Payment.Mode;
import com.Travel.Service.BookingService;
import com.Travel.Service.CancellationService;
import com.Travel.Service.CustomerService;
import com.Travel.Service.HotelService;
import com.Travel.Service.PackageService;
import com.Travel.Service.PaymentService;
import com.Travel.ServiceIMPL.BookingServiceIMPL;
import com.Travel.ServiceIMPL.CancellationServiceIMPL;
import com.Travel.ServiceIMPL.CustomerServiceIMPL;
import com.Travel.ServiceIMPL.HotelServiceIMPL;
import com.Travel.ServiceIMPL.PackageServiceIMPL;
import com.Travel.ServiceIMPL.PaymentServiceIMPL;



/**
 * AllOperations class for Travel Management System
 * -------------------------------------------------
 * Contains:
 * 1. Input methods for each entity (Customer, Hotel, Package, Booking, Payment, Cancellation)
 * 2. CRUD menu methods for each entity
 * 
 * Acts like a controller/driver that interacts with Services.
 */

//We create all Methods static so we don't need to create object of this method

public class AllOperations
{

	static CustomerService customerService = new CustomerServiceIMPL();
	static BookingService bookingService = new BookingServiceIMPL();
	static PackageService packageService = new PackageServiceIMPL();
	static HotelService hotelService = new HotelServiceIMPL();
	static PaymentService paymentService = new PaymentServiceIMPL();
	static CancellationService cancellationService = new CancellationServiceIMPL();

	static Scanner sc = new Scanner(System.in);

	// =========================================== INPUT METHODS ============================================= //

	// CUSTOMER INPUT

	public static Customer customerInputs()
	{
		sc.nextLine();

		System.out.println("Enter Customer Id");
		int id = sc.nextInt();

		sc.nextLine();

		System.out.println("Enter Name: ");
		String name = sc.nextLine();

		System.out.println("Enter Email: ");
		String email = sc.nextLine();

		System.out.println("Enter Phone No: ");
		String phone = sc.nextLine();

		System.out.println("Enter Passport No: ");
		String passport = sc.nextLine();

		System.out.println("Enter Address: ");
		String address = sc.nextLine();

		// Initialize empty booking list
		List<Booking> bookings = new ArrayList<>();

		return new Customer(id,name,email,phone,passport, address, bookings);
	}

	// BOOKING INPUT

	// Booking Input (Customer + Package)

	public static Booking bookingInputs() 
	{
		sc.nextLine();

		System.out.println("Enter Booking ID: ");
		int bookingId = sc.nextInt();

		sc.nextLine();

		System.out.println("Enter Customer Id: ");
		int cid = sc.nextInt();
		Customer customerid = customerService.getCustomer(cid);

		System.out.println("Enter Package Id: ");
		int pid = sc.nextInt();
		Package packageid = packageService.getPackage(pid);

		sc.nextLine();

		System.out.println("Enter Booking Date (yyyy-mm-dd): ");
		String bookingDateStr = sc.nextLine();
		Date bookingDate = Date.valueOf(bookingDateStr); // convert String → SQL Date

		System.out.println("Enter Booking Status (CONFIRMED / PENDING / CANCELLED): ");
		String statusStr = sc.nextLine().toUpperCase(); // user input
		Status status = Status.valueOf(statusStr);      // convert String → Enum

		System.out.println("Enter Number of Travelers: ");
		int travelersCount = sc.nextInt();
		sc.nextLine();	    

		if (customerid == null || packageid == null) 
		{
			System.out.println("Invalid Customer or Package ID.");
			return null;
		}

		return new Booking(bookingId, customerid, packageid, bookingDate, status, travelersCount);
	}

	//PACKAGE INPUT

	public static Package packageInputs()
	{
		sc.nextLine();

		System.out.println("Enter Package Id: ");
		int id = sc.nextInt();

		sc.nextLine();

		System.out.println("Enter Title: ");
		String title = sc.nextLine();

		System.out.println("Enter Destination: ");
		String destination = sc.nextLine();

		System.out.println("Enter Start Date (yyyy-mm-dd): ");
		String packageStartDate = sc.nextLine();
		Date startDate = Date.valueOf(packageStartDate); // convert String → SQL Date

		System.out.println("Enter End Date (yyyy-mm-dd): ");
		String packageEndDate = sc.nextLine();
		Date endDate = Date.valueOf(packageEndDate); // convert String → SQL Date

		System.out.println("Enter Price: ");
		BigInteger price = sc.nextBigInteger();

		sc.nextLine();

		System.out.println("Enter Package Schedule: ");
		String schedule = sc.nextLine();

		// Initialize empty booking list
		List<Booking> bookings = new ArrayList<>();

		List<Hotel> hotels = new ArrayList<>();

		return new Package(id, title, destination, startDate, endDate, price, schedule, bookings, hotels);
	}


	//HOTEL INPUT
	public static Hotel hotelInputs()
	{
		sc.nextLine();

		System.out.println("Enter Id: ");
		int id = sc.nextInt();

		sc.nextLine();

		System.out.println("Enter Hotel Name: ");
		String name = sc.nextLine();

		System.out.println("Enter Location: ");
		String location = sc.nextLine();

		System.out.println("Enter Rating (0.0 - 5.0): ");
		double rating = sc.nextDouble();

		sc.nextLine();

		System.out.println("Enter Package Id: ");
		int pid = sc.nextInt();
		Package packageid = packageService.getPackage(pid);

		return new Hotel(id,name,location,rating,packageid);
	}

	// PAYMENT INPUT (Booking + Mode)

	public static Payment paymentInputs() 
	{
		sc.nextLine();

		System.out.println("Payment Id: ");
		int id = sc.nextInt();

		System.out.println("Enter Booking ID: ");
		int bid = sc.nextInt();
		Booking booking = bookingService.getBooking(bid);

		if (booking == null)
		{
			System.out.println("Invalid Booking ID.");
			return null;
		}

		System.out.println("Enter Amount: ");
		BigInteger amount = new BigInteger(sc.next());

		sc.nextLine();

		System.out.println("Enter Payment Date (yyyy-mm-dd): ");
		String payDate = sc.nextLine();
		Date paymentDate = Date.valueOf(payDate); // convert String → SQL Date

		// clear buffer

		System.out.println("Enter Mode (CASH / CARD / ONLINE): ");
		String modeStr = sc.nextLine().toUpperCase();	// user input
		Mode mode =  Mode.valueOf(modeStr);				// convert String → Enum


		return new Payment(id, booking, amount, paymentDate, mode);
	}

	// CANCELLATION INPUT (Booking)

	public static Cancellation cancellationInputs() 
	{
		sc.nextLine();

		System.out.println("Payment ID: ");
		int id = sc.nextInt();

		System.out.println("Enter Booking ID: ");
		int bid = sc.nextInt();
		Booking booking = bookingService.getBooking(bid);

		if (booking == null) 
		{
			System.out.println("Invalid Booking ID.");
			return null;
		}

		sc.nextLine();

		System.out.println("Enter Refund Amount: ");
		BigInteger refund = new BigInteger(sc.nextLine());

		System.out.println("Enter Reason: ");
		String reason = sc.nextLine();

		return new Cancellation(id, booking, refund, reason);
	}


	// =========================================== OPERATION METHODS ============================================= //

	// CUSTOMER CRUD

	public static void customerOperations()
	{
		CustomerService customerService = new CustomerServiceIMPL();

		while(true)
		{
			System.out.println("\n--- Customer Menu ---");
			System.out.println("1. Add Customer");
			System.out.println("2. View Customer by ID");
			System.out.println("3. View All Customers");
			System.out.println("4. Update Customer");
			System.out.println("5. Delete Customer");
			System.out.println("6. Back");

			int input = sc.nextInt();

			switch(input)
			{
			case 1:
				Customer customer = customerInputs();

				Customer savedCustomer = customerService.createCustomer(customer);
				System.out.println("Customer Saved Successfully: "+savedCustomer);
				break;

			case 2:
				System.out.println("Enter Customer Id: ");
				int customerId = sc.nextInt();

				Customer getCustomer =  customerService.getCustomer(customerId);
				System.out.println("View Customer By ID: "+getCustomer);

				break;

			case 3:
				List<Customer> customers = customerService.getAllCustomers();
				for(Customer c : customers)
				{
					System.out.println(c);
				}

				break;

			case 4:
				sc.nextLine();

				System.out.println("Enter Customer Id To Update: ");
				int customerid = sc.nextInt();

				Customer existing = customerService.getCustomer(customerid);

				if(existing!=null)
				{
					Customer updated = customerInputs();	//reuse input
					Customer result = customerService.updateCustomer(customerid, updated);

					System.out.println("Customer updated successfully: " + result);
				}
				else
				{
					System.out.println("Customer ID not found");
				}
				break;

			case 5:
				sc.nextLine();

				System.out.println("Enter Customer ID to delete:");
				int delId = sc.nextInt();

				String msg = customerService.deleteCustomer(delId);
				System.out.println(msg);
				break;

			case 6:
				mainOps();
				break;
			}
		}
	}

	// BOOKING CRUD

	public static void bookingOperations()
	{
		BookingService bookingService = new BookingServiceIMPL();

		while(true)
		{
			System.out.println("\n--- Booking Menu ---");
			System.out.println("1. Add Booking");
			System.out.println("2. View Booking by ID");
			System.out.println("3. View All Bookings");
			System.out.println("4. Update Booking");
			System.out.println("5. Delete Booking");
			System.out.println("6. Back");

			int input = sc.nextInt();

			switch(input)
			{
			case 1:
				Booking booking = bookingInputs();

				Booking savedBooking = bookingService.createBooking(booking);
				System.out.println("Booking Saved Successfully: "+savedBooking);

				break;

			case 2:
				System.out.println("Enter Booking Id: ");
				int bookingId = sc.nextInt();

				Booking getBooking = bookingService.getBooking(bookingId);
				System.out.println("View Bookings By ID: "+getBooking);

				break;

			case 3:
				List<Booking> bookings = bookingService.getAllBookings();

				// Filter out canceled bookings

				List<Booking> activeBookings = bookings.stream()
						.filter(b -> b.getStatus() != Booking.Status.CANCELLED)
						.collect(Collectors.toList());

				// Display only active bookings

				if (activeBookings.isEmpty())
				{
					System.out.println("No active bookings found.");
				} 
				else
				{
					for (Booking b : activeBookings) 
					{
						System.out.println(b);
					}
				}

				//				for (Booking b : bookings) 
				//				{
				//					System.out.println(b);
				//				}

				break;

			case 4:
				sc.nextLine();

				System.out.println("Enter Booking Id To Update: ");
				int bookingid = sc.nextInt();

				Booking existing = bookingService.getBooking(bookingid);

				if(existing!=null)
				{
					Booking updated = bookingInputs();	//reuse input
					Booking result = bookingService.updateBooking(bookingid, updated);

					System.out.println("Booking updated successfully: " + result);
				}
				else
				{
					System.out.println("Booking ID not found");
				}
				break;

			case 5:
				sc.nextLine();

				System.out.println("Enter Booking ID to delete:");
				int delId = sc.nextInt();

				String msg = bookingService.deleteBooking(delId);
				System.out.println(msg);
				break;

			case 6:
				mainOps();
				break;
			}  
		}
	}

	// PACKAGE CRUD

	public static void packageOperations()
	{
		PackageService packageService = new PackageServiceIMPL();

		while (true)
		{
			System.out.println("\n--- Package Menu ---");
			System.out.println("1. Add Package");
			System.out.println("2. View Package by ID");
			System.out.println("3. View All Packages");
			System.out.println("4. Update Package");
			System.out.println("5. Delete Package");
			System.out.println("6. Back");

			int input = sc.nextInt();

			switch(input)
			{
			case 1:
				Package Package1 = packageInputs();
				Package saved = packageService.createPackage(Package1);
				System.out.println("Package saved successfully: " + saved);
				break;

			case 2:
				System.out.println("Enter Package Id: ");
				int packageId = sc.nextInt();

				Package getPackage = packageService.getPackage(packageId);
				System.out.println("View Packages By ID: "+getPackage);
				break;

			case 3:
				List<Package> packages = packageService.getAllPackages();
				for (Package p : packages) 
				{
					System.out.println(p);
				}
				break;

			case 4:
				sc.nextLine();

				System.out.println("Enter Package ID to update:");
				int packageid = sc.nextInt();

				Package exist = packageService.getPackage(packageid);

				if (exist != null) 
				{
					Package updated = packageInputs();
					Package result = packageService.updatePackage(packageid, updated);

					System.out.println("Package updated successfully: " + result);
				} 
				else
				{
					System.out.println("Package ID not found");
				}

				break;

			case 5:
				sc.nextLine();

				System.out.println("Enter Package ID to delete:");
				int pkgId = sc.nextInt();

				String msg = bookingService.deleteBooking(pkgId);
				System.out.println(msg);
				break;

			case 6:
				mainOps();
				break;
			}
		}
	}


	// HOTEL CRUD

	public static void hotelOperations()
	{
		HotelService hotelService = new HotelServiceIMPL();
		while (true) 
		{
			System.out.println("\n--- Hotel Menu ---");
			System.out.println("1. Add Hotel");
			System.out.println("2. View Hotel by ID");
			System.out.println("3. View All Hotels");
			System.out.println("4. Update Hotel");
			System.out.println("5. Delete Hotel");
			System.out.println("6. Back");

			int input = sc.nextInt();

			switch(input)
			{
			case 1:
				Hotel hotel = hotelInputs();
				Hotel savedHotel = hotelService.createHotel(hotel);
				System.out.println("Hotel saved successfully: " + savedHotel);
				break;

			case 2:
				System.out.println("Enter Hotel Id: ");
				int hotelId = sc.nextInt();

				Hotel getHotel = hotelService.getHotel(hotelId);
				System.out.println("View Hotels By ID: "+getHotel);
				break;

			case 3:
				List<Hotel> hotels = hotelService.getAllHotels();
				for (Hotel h : hotels)
				{
					System.out.println(h);
				}
				break;

			case 4:
				sc.nextLine();

				System.out.println("Enter Hotel ID to update:");
				int hId = sc.nextInt();

				Hotel existHotel = hotelService.getHotel(hId);

				if (existHotel != null)
				{
					Hotel updatedHotel = hotelInputs();
					Hotel res = hotelService.updateHotel(hId, updatedHotel);

					System.out.println("Hotel updated successfully: " + res);
				} 
				else
				{
					System.out.println("Hotel ID not found");
				}
				break;

			case 5:
				sc.nextLine();

				System.out.println("Enter Hotel ID to delete:");
				int hotelid = sc.nextInt();

				String msg = hotelService.deleteHotel(hotelid);
				System.out.println(msg);
				break;

			case 6:
				mainOps();
				break;  
			}
		}
	}


	// PAYMENT CRUD


	public static void paymentOperations()
	{
		PaymentService paymentService = new PaymentServiceIMPL();

		while (true)
		{
			System.out.println("\n--- Payment Menu ---");
			System.out.println("1. Add Payment");
			System.out.println("2. View Payment by ID");
			System.out.println("3. View All Payments");
			System.out.println("4. View Payments by Mode");
			System.out.println("5. Update Payment");
			System.out.println("6. Delete Payment");
			System.out.println("7. Back");

			int input = sc.nextInt();

			switch(input)
			{
			case 1:
				Payment payment = paymentInputs();

				if (payment == null) 
				{
					System.out.println("Payment creation aborted due to invalid Booking ID.");
					break; // stop here
				}

				Payment savedPayment = paymentService.createPayment(payment);
				System.out.println("Payment saved successfully: " + savedPayment);
				break;

			case 2:
				System.out.println("Enter Payment Id: ");
				int PaymentId = sc.nextInt();

				Payment getPayment = paymentService.getPayment(PaymentId);
				System.out.println("View Payments By ID: "+getPayment);
				break;

			case 3:
				List<Payment> payments = paymentService.getAllPayments();
				for (Payment p : payments)
				{
					System.out.println(p);
				}
				break;

			case 4:
				sc.nextLine();

				System.out.println("Enter Mode (CASH / CARD / ONLINE): ");
				Payment.Mode mode = Payment.Mode.valueOf(sc.nextLine().toUpperCase());

				List<Payment> payment1 = paymentService.getPaymentByMode(mode);
				for(Payment p1 : payment1)
				{
					System.out.println(p1);
				}
				break;

			case 5:
				sc.nextLine();

				System.out.println("Enter Payment ID to update:");
				int pId = sc.nextInt();

				Payment existPayment = paymentService.getPayment(pId);

				if (existPayment != null)
				{
					Payment updatedPayment = paymentInputs();
					Payment res = paymentService.updatePayment(pId, updatedPayment);

					System.out.println("Payment updated successfully: " + res);
				} 
				else
				{
					System.out.println("Payment ID not found");
				}
				break;

			case 6:
				sc.nextLine();

				System.out.println("Enter Payment ID to delete:");
				int paymentid = sc.nextInt();

				String msg = paymentService.deletePayment(paymentid);
				System.out.println(msg);
				break;

			case 7:
				mainOps();
				break;	
			}
		}
	}

	// CANCELLATION CRUD

	public static void cancellationOperations() 
	{
		CancellationService cancellationService = new CancellationServiceIMPL();

		while (true)
		{
			System.out.println("\n--- Cancellation Menu ---");
			System.out.println("1. Add Cancellation");
			System.out.println("2. View Cancellation by ID");
			System.out.println("3. View All Cancellations");
			System.out.println("4. View Cancellation by Booking ID");
			System.out.println("5. Update Cancellation");
			System.out.println("6. Delete Cancellation");
			System.out.println("7. Back");

			int input = sc.nextInt();

			switch(input)
			{
			case 1:
				Cancellation cancellation = cancellationInputs();

				Cancellation savedCancellation = cancellationService.createCancellation(cancellation);
				System.out.println("Cancellation saved successfully: " + savedCancellation);
				break;

			case 2:
				System.out.println("Enter Cancellation Id: ");
				int CancellationId = sc.nextInt();

				Cancellation getCancellation = cancellationService.getCancellation(CancellationId);
				System.out.println("View Cancellation By ID: "+getCancellation);
				break;

			case 3:
				List<Cancellation> cancellations = cancellationService.getAllCancellatoins();
				for (Cancellation c : cancellations)
				{
					System.out.println(c);
				}
				break;

			case 4:
				System.out.println("Enter Booking ID: ");
				int bid = sc.nextInt();

				Cancellation cancelbyBooking = cancellationService.getCancellationByBookingId(bid);
				System.out.println(cancelbyBooking);

				break;

			case 5:
				sc.nextLine();

				System.out.println("Enter Cancellation ID to update:");
				int cId = sc.nextInt();

				Cancellation existCancellation = cancellationService.getCancellation(cId);

				if (existCancellation != null)
				{
					Cancellation updatedCancellation = cancellationInputs();
					Cancellation res = cancellationService.updateCancellation(cId, updatedCancellation);

					System.out.println("Cancellation updated successfully: " + res);
				} 
				else
				{
					System.out.println("Cancellation ID not found");
				}
				break;

			case 6:
				sc.nextLine();

				System.out.println("Enter Cancellation ID to delete:");
				int cancellationid = sc.nextInt();

				String msg = cancellationService.deleteCancellation(cancellationid);
				System.out.println(msg);
				break;

			case 7:
				mainOps();
				break;	

			}
		}
	}
}