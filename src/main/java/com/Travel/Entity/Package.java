package com.Travel.Entity;

import java.math.BigInteger;
import java.sql.Date;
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

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Entity
@Table(name = "packages")
public class Package
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(unique = true)
	private int packageId;

	@Column(nullable = false, length = 150)
	private String title;

	@Column(nullable = false, length = 150)
	private String destination;

	@Column(nullable = false)
	private Date startDate;

	@Column(nullable = false)
	private Date endDate;

	@Column(nullable = false)
	private BigInteger price;

	@Column(nullable = false, length = 255)
	private String schedule;

	@OneToMany(mappedBy = "packageId", cascade = CascadeType.ALL, fetch = FetchType.EAGER)   //LAZY (default) → children load only when accessed. EAGER → children load immediately with the parent.
	@Fetch(FetchMode.SUBSELECT)		//fixes the multiple EAGER List join error by loading parents first, then children with separate subselect queries.
	private List<Booking> bookings;

	@OneToMany(mappedBy = "hotelId", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@Fetch(FetchMode.SUBSELECT)
	private List<Hotel> hotels;

	//Default Constructor
	public Package() {
		super();
		// TODO Auto-generated constructor stub
	}


	//Parameterized constructor


	public Package(int packageId, String title, String destination, Date startDate, Date endDate, BigInteger price,
			String schedule, List<Booking> bookings, List<Hotel> hotels)
	{
		super();
		this.packageId = packageId;
		this.title = title;
		this.destination = destination;
		this.startDate = startDate;
		this.endDate = endDate;
		this.price = price;
		this.schedule = schedule;
		this.bookings = bookings;
		this.hotels = hotels;
	}



	//Getter & Setter


	public int getPackageId() {
		return packageId;
	}


	public void setPackageId(int packageId) {
		this.packageId = packageId;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDestination() {
		return destination;
	}


	public void setDestination(String destination) {
		this.destination = destination;
	}


	public Date getStartDate() {
		return startDate;
	}


	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}


	public Date getEndDate() {
		return endDate;
	}


	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}


	public BigInteger getPrice() {
		return price;
	}


	public void setPrice(BigInteger price) {
		this.price = price;
	}


	public String getSchedule() {
		return schedule;
	}


	public void setSchedule(String schedule) {
		this.schedule = schedule;
	}


	public List<Booking> getBookings() {
		return bookings;
	}


	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}


	public List<Hotel> getHotels() {
		return hotels;
	}


	public void setHotels(List<Hotel> hotels) {
		this.hotels = hotels;
	}

	//toString

	@Override
	public String toString() {
		return "Package [packageId=" + packageId + ", title=" + title + ", destination=" + destination + ", startDate="
				+ startDate + ", endDate=" + endDate + ", price=" + price + ", schedule=" + schedule + ", bookings="
				+ bookings + ", hotels=" + hotels + "]";
	}




}
