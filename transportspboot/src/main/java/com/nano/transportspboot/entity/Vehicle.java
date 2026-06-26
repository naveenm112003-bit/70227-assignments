package com.nano.transportspboot.entity;

import org.hibernate.validator.constraints.NotBlank;
import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain.Strategy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Vehicle {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY )
	 private Long id;
	 
	 @NotNull
	 @Column(nullable = false)
	 @NotBlank(message="Vehicle Number Required")
	 private String vehicleNumber;
	 
	 @NotBlank(message="Manufacturer Required")
	 private String manufacturer;
	 
	 @NotBlank(message="Model Required")
	 private String model;
	 
	 @Min(value=2000,
			 message="Year must be greater than 2000")
	 
	 @Max(value=2026,
			 message="Year must be less than 2035")
	 private Integer modelYear;
	 
	 @NotBlank(message="Vehicle Type Required")
	 private String vehicleType;
}
