package com.Travel.Entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "customer")
public class Customer 
{
	@Id		//Primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(unique = true)
	private int customerId;

	@Column(nullable = false, length=100)
	private String name;

	@Column(nullable = false, length=100, unique = true)
	private String email;

	@Column(nullable = false, length=10)
	private String phoneNo;

	@Column(nullable = false, length=20, unique = true)
	private String passportNo;

	@Column(nullable = false, length=255)
	private String address;

	@OneToMany(mappedBy = "customerId" ,cascade  = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<Booking> bookings;


	//Default Constructor
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	//Parameterized constructor

	public Customer(int customerId, String name, String email, String phoneNo, String passportNo, String address,
			List<Booking> bookings) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.phoneNo = phoneNo;
		this.passportNo = passportNo;
		this.address = address;
		this.bookings = bookings;
	}

	
	//Getter & Setter

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getPassportNo() {
		return passportNo;
	}

	public void setPassportNo(String passportNo) {
		this.passportNo = passportNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	//toString

	@Override
	public String toString() {
		return "CustomerEntity [customerId=" + customerId + ", name=" + name + ", email=" + email + ", phoneNo="
				+ phoneNo + ", passportNo=" + passportNo + ", address=" + address + "]";
	}






}
