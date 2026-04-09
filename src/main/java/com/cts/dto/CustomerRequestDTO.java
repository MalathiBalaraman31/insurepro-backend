package com.cts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public class CustomerRequestDTO {

    @NotBlank(message = "Customer name is mandatory")
    private String name;

    @Past(message = "DOB must be in the past")
    private LocalDate dob;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Contact info is mandatory")
    private String contactInfo;

    // getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
}
