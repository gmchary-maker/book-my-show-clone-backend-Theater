package com.alpha.theaterService.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateShowdto {

	@NotBlank(message = "Show title is required")
	@Size(min = 1, max = 150, message = "Title must be between 1 and 150 characters")
	private String title;

	@NotBlank(message = "Show description is required")
	@Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
	private String description;

	@NotNull(message = "Show date is required")
	@FutureOrPresent(message = "Show date cannot be in the past")
	private LocalDate date;

	@NotNull(message = "Show time is required")
	private LocalTime time;

	@NotBlank(message = "Show language is required")
	@Size(max = 50, message = "Language cannot exceed 50 characters")
	private String language;

	@DecimalMin(value = "0.5", message = "Duration must be at least 0.5 hours (30 mins)")
	@DecimalMax(value = "6.0", message = "Duration cannot exceed 6 hours")
	private double duration;

	@Min(value = 1, message = "Screen number must be at least 1")
	@Max(value = 50, message = "Screen number cannot exceed 50")
	private int screenno;

	@NotNull(message = "Movie ID is required")
	@Positive(message = "Movie ID must be a positive number")
	private Long movieid;

	@NotNull(message = "Ticket price is required")
	@Positive(message = "Ticket price must be greater than 0")
	private Double price;

	@Min(value = 10, message = "Screen capacity must be at least 10 seats")
	@Max(value = 1000, message = "Screen capacity cannot exceed 1000 seats")
	private int capacity;
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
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
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	public int getScreenno() {
		return screenno;
	}
	public void setScreenno(int screenno) {
		this.screenno = screenno;
	}
	public Long getMovieid() {
		return movieid;
	}
	public void setMovieid(Long movieid) {
		this.movieid = movieid;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
}
