package com.alpha.theaterService.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateMovieDto {
    
	@Positive(message = "Movie ID must be a positive number")
	private Long id;

	@NotBlank(message = "Movie title is required")
	@Size(min = 1, max = 150, message = "Title must be between 1 and 150 characters")
	private String title;

	@NotBlank(message = "Movie description is required")
	@Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
	private String description;

	@NotBlank(message = "Movie cast is required")
	@Size(max = 500, message = "Movie cast cannot exceed 500 characters")
	private String movieCast;

	@DecimalMin(value = "0.5", message = "Duration must be at least 0.5 hours (30 mins)")
	@DecimalMax(value = "6.0", message = "Duration cannot exceed 6 hours")
	private double duration;

	@NotBlank(message = "At least one language is required")
	@Size(max = 100, message = "Languages cannot exceed 100 characters")
	private String languages;
	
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
	public String getMovieCast() {
		return movieCast;
	}
	public void setMovieCast(String movieCast) {
		this.movieCast = movieCast;
	}
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	public String getLanguages() {
		return languages;
	}
	public void setLanguages(String languages) {
		this.languages = languages;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
}
