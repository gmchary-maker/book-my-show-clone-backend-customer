package com.alpha.customerService.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class ConfirmTicketDto {

    @NotBlank(message = "Movie name is required")
    @Size(max = 150, message = "Movie name cannot exceed 150 characters")
    private String moviename;

    @NotNull(message = "Show date is required")
    @FutureOrPresent(message = "Show date cannot be in the past")
    private LocalDate date;

    @NotNull(message = "Show time is required")
    private LocalTime time;

    @NotBlank(message = "Language is required")
    @Size(max = 50, message = "Language cannot exceed 50 characters")
    private String language;

    @Min(value = 1, message = "Number of seats must be at least 1")
    @Max(value = 10, message = "Number of seats cannot exceed 10")
    private int noOfSeats;

    @NotBlank(message = "Seat numbers are required")
    @Size(max = 100, message = "Seat numbers cannot exceed 100 characters")
    private String seatno;

    @Positive(message = "Ticket price must be greater than 0")
    private double ticketPrice;

    @PositiveOrZero(message = "Convenience fees cannot be negative")
    private double convenienceFees;

    @NotBlank(message = "Theatre name is required")
    @Size(max = 150, message = "Theatre name cannot exceed 150 characters")
    private String theatreName;

    @Min(value = 1, message = "Screen number must be at least 1")
    @Max(value = 50, message = "Screen number cannot exceed 50")
    private int screenNo;

    @Positive(message = "Total price must be greater than 0")
    private double totalPrice;

    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 100, message = "Customer name must be between 2 and 100 characters")
    private String customer;

    @NotNull(message = "Customer phone number is required")
    @Min(value = 6000000000L, message = "Customer phone number must be a valid 10-digit number")
    @Max(value = 9999999999L, message = "Customer phone number must be a valid 10-digit number")
    private Long customerNo;

    @Positive(message = "Show ID is required and must be a positive number")
    private long showId;

    public long getShowId() {
        return showId;
    }

    public void setShowId(long showId) {
        this.showId = showId;
    }

    public String getMoviename() {
        return moviename;
    }

    public void setMoviename(String moviename) {
        this.moviename = moviename;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getNoOfSeats() {
        return noOfSeats;
    }

    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    public String getSeatno() {
        return seatno;
    }

    public void setSeatno(String seatno) {
        this.seatno = seatno;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public double getConvenienceFees() {
        return convenienceFees;
    }

    public void setConvenienceFees(double convenienceFees) {
        this.convenienceFees = convenienceFees;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public int getScreenNo() {
        return screenNo;
    }

    public void setScreenNo(int screenNo) {
        this.screenNo = screenNo;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public Long getCustomerNo() {
        return customerNo;
    }

    public void setCustomerNo(Long customerNo) {
        this.customerNo = customerNo;
    }
}
