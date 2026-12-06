package com.alpha.theaterService.dto;

import com.alpha.theaterService.entity.Adress;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateTheaterDto {

    @NotBlank(message = "Theater name is required")
    @Size(min = 2, max = 150, message = "Theater name must be between 2 and 150 characters")
    private String name;

    @NotBlank(message = "Theater description is required")
    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    private String description;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    private String city;

    @Min(value = 6000000000L, message = "Contact number must be a valid 10-digit number")
    @Max(value = 9999999999L, message = "Contact number must be a valid 10-digit number")
    private long contactNum;

    @NotBlank(message = "Email ID is required")
    @Email(message = "Please provide a valid email address")
    private String mailid;

    @Min(value = 1, message = "Theater must have at least 1 screen")
    @Max(value = 50, message = "Total screens cannot exceed 50")
    private int totalscreens;

    @NotNull(message = "Address is required")
    @Valid
    private Adress address;

    public CreateTheaterDto() {
        super();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public long getContactNum() {
        return contactNum;
    }

    public void setContactNum(long contactNum) {
        this.contactNum = contactNum;
    }

    public String getMailid() {
        return mailid;
    }

    public void setMailid(String mailid) {
        this.mailid = mailid;
    }

    public int getTotalscreens() {
        return totalscreens;
    }

    public void setTotalscreens(int totalscreens) {
        this.totalscreens = totalscreens;
    }

    public Adress getAddress() {
        return address;
    }

    public void setAddress(Adress address) {
        this.address = address;
    }
}
