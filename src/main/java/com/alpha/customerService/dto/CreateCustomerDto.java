package com.alpha.customerService.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class CreateCustomerDto {

	
    private String name;

    @Digits(integer = 10,fraction = 0,message = "Must be of 10 Digits")
    private long phone;
    @Email
    private String mail;
    
    @Min(value = 10)
    @Max(value = 70)
    private int age;
    private String gender;

    public CreateCustomerDto() {
        super();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}