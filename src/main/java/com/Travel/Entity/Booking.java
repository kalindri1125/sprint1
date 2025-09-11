package com.Travel.Entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int bookingId;

	@ManyToOne
	@JoinColumn(name = "customerId")
	private Customer customerId;

	@ManyToOne
	@JoinColumn(name = "packageId")
	private Package packageId;

	@Column(nullable = false)	
	private Date bookingDate;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private Status status = Status.PENDING;

	@Column(nullable = false)
	private int travelersCount;
	
	public enum Status 
	{
		CONFIRMED, CANCELLED, PENDING 
	}

	//Default constructor
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}


	//Parameterized Constructor

	public Booking(int bookingId, Customer customerEntity, Package packageEntity, Date bookingDate,
			Status status, int travelersCount) {
		super();
		this.bookingId = bookingId;
		this.customerId = customerEntity;
		this.packageId = packageEntity;
		this.bookingDate = bookingDate;
		this.status = status;
		this.travelersCount = travelersCount;
	}

	//Getter & Setter

	public int getBookingId() {
		return bookingId;
	}

	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}

	public Customer getCustomerEntity() {
		return customerId;
	}

	public void setCustomerEntity(Customer customerEntity) {
		this.customerId = customerEntity;
	}

	public Package getPackageEntity() {
		return packageId;
	}

	public void setPackageEntity(Package packageEntity) {
		this.packageId = packageEntity;
	}

	public Date getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(Date bookingDate) {
		this.bookingDate = bookingDate;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public int getTravelersCount() {
		return travelersCount;
	}

	public void setTravelersCount(int travelersCount) {
		this.travelersCount = travelersCount;
	}


	//ToString

	@Override
	public String toString() {
		return "BookingEntity [bookingId=" + bookingId +
				", customerEntity=" + (customerId != null ? customerId.getCustomerId() : "null" ) +
				", packageEntity=" + (packageId != null ? packageId.getPackageId() : "null") +
				", bookingDate=" + bookingDate +
				", status=" + status +
				", travelersCount=" + travelersCount + "]";
	}


}
