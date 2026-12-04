package com.alpha.customerService.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class InitiatePayment {

    @DecimalMin(value = "1.0", message = "Payment amount must be at least 1.0")
    private double amount;

    @Positive(message = "Customer ID is required and must be a positive number")
    private long customerId;

    @Positive(message = "Ticket ID is required and must be a positive number")
    private long ticketId;

    @NotBlank(message = "Payment mode is required")
    @Pattern(regexp = "^(UPI|CARD|NET_BANKING|WALLET|CASH)$", message = "Payment mode must be UPI, CARD, NET_BANKING, WALLET, or CASH")
    private String paymentMode;

    private boolean paymentStatus = false;

	public InitiatePayment() {
		super();
	}

	public InitiatePayment(double amount, long customerId, long ticketId, String paymentMode, boolean paymentStatus) {
		super();
		this.amount = amount;
		this.customerId = customerId;
		this.ticketId = ticketId;
		this.paymentMode = paymentMode;
		this.paymentStatus = paymentStatus;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}

	public long getTicketId() {
		return ticketId;
	}

	public void setTicketId(long ticketId) {
		this.ticketId = ticketId;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public boolean isPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(boolean paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
}
