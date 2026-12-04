package com.alpha.customerService.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BookSeatDto {

	@Positive(message = "Customer ID is required and must be a positive number")
	private long customerid;

	@Positive(message = "Show ID is required and must be a positive number")
	private long showid;

	@NotEmpty(message = "At least one seat must be selected")
	@Size(max = 10, message = "You can book a maximum of 10 seats per transaction")
	private List<
		@NotBlank(message = "Seat number cannot be blank")
		@Pattern(regexp = "^[A-Z]{1,2}\\d{1,3}$", message = "Invalid seat format (e.g., A1, B12)")
		String> seat;
    
	public long getCustomerid() {
		return customerid;
	}
	public void setCustomerid(long customerid) {
		this.customerid = customerid;
	}
	public long getShowid() {
		return showid;
	}
	public void setShowid(long showid) {
		this.showid = showid;
	}
	public List<String> getSeat() {
		return seat;
	}
	public void setSeat(List<String> seat) {
		this.seat = seat;
	}
}
