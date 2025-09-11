package com.Travel.Entity;

import java.math.BigInteger;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "cancellations")
public class Cancellation
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(unique = true)
	private int cancellationId;

	@OneToOne
	@JoinColumn(name = "bookingId")
	private Booking booking;

	@Column(nullable = false)
	private BigInteger refundAmount;

	@Column(nullable = false, length = 255)
	private String reason;

	//Default constructor
	public Cancellation() {
		super();
		// TODO Auto-generated constructor stub
	}

	//Parameterized Constructor
	public Cancellation(int cancellationId, Booking bookingEntity, BigInteger refundAmount, String reason) {
		super();
		this.cancellationId = cancellationId;
		this.booking = bookingEntity;
		this.refundAmount = refundAmount;
		this.reason = reason;
	}

	//Getter & Setter
	public int getCancellationId() {
		return cancellationId;
	}

	public void setCancellationId(int cancellationId) {
		this.cancellationId = cancellationId;
	}

	public Booking getBookingEntity() {
		return booking;
	}

	public void setBookingEntity(Booking bookingEntity) {
		this.booking = bookingEntity;
	}

	public BigInteger getRefundAmount() {
		return refundAmount;
	}

	public void setRefundAmount(BigInteger refundAmount) {
		this.refundAmount = refundAmount;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}



	//ToString


	@Override
	public String toString() {
		return "CancellationEntity [cancellationId=" + cancellationId + ", booking=" + (booking != null ? booking.getBookingId() : "null") + ", refundAmount="
				+ refundAmount + ", reason=" + reason + "]";
	}



}
