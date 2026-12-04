package com.alpha.customerService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class SeatDto {

	@Positive(message = "Seat ID is required and must be a positive number")
	private int id;

	@NotBlank(message = "Seat number is required")
	@Pattern(regexp = "^[A-Z]{1,2}\\d{1,3}$", message = "Invalid seat format (e.g., A1, B12)")
	private String seatno;

	@NotBlank(message = "Seat category is required")
	@Size(max = 50, message = "Seat category cannot exceed 50 characters")
	private String category;

	@NotBlank(message = "Seat status is required")
	@Pattern(regexp = "^(AVAILABLE|BOOKED|LOCKED|RESERVED)$", message = "Status must be AVAILABLE, BOOKED, LOCKED, or RESERVED")
	private String status;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSeatno() {
		return seatno;
	}

	public void setSeatno(String seatno) {
		this.seatno = seatno;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}	
}
