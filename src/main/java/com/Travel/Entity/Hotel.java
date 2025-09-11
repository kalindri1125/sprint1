package com.Travel.Entity;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "hotels")
public class Hotel 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(unique = true)
	private int hotelId;

	@Column(nullable = false, length = 150)
	private String name;

	@Column(nullable = false, length = 150)
	private String Location;

	@Column(nullable = false)
	private Double rating;

	@ManyToOne
	@JoinColumn(name = "packageId")
	private Package packageId;

	//Default Constructor
	public Hotel() {
		super();
		// TODO Auto-generated constructor stub
	}

	//Parameterized Constructor

	public Hotel(int hotelId, String name, String location, Double rating, Package packageEntity) {
		super();
		this.hotelId = hotelId;
		this.name = name;
		this.Location = location;
		this.rating = rating;
		this.packageId = packageEntity;
	}


	//Getter & Setter


	public int getHotelId() {
		return hotelId;
	}

	public void setHotelId(int hotelId) {
		this.hotelId = hotelId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return Location;
	}

	public void setLocation(String location) {
		Location = location;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Package getPackageEntity() {
		return packageId;
	}

	public void setPackageEntity(Package packageEntity) {
		this.packageId = packageEntity;
	}


	//ToString

	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + 
				", name=" + name + 
				", Location=" + Location +
				", rating=" + rating +
				", packageEntity=" + (packageId != null ? packageId.getPackageId() : "null") + "]";
	}


}
