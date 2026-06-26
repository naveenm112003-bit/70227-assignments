package com.nano.transportspboot.controller;

import java.lang.reflect.Method;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nano.transportspboot.entity.Vehicle;
import com.nano.transportspboot.service.VehicleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {
	@Autowired
	private VehicleService service;

	@PostMapping
	public Vehicle add(@Valid @RequestBody Vehicle vehicle) {
		return service.addVehicle(vehicle);
	}

	@GetMapping
	public List<Vehicle> getAll() {

		return service.getAllVehicles();
	}

	@GetMapping("/{id}")
	public Vehicle getById(@PathVariable Long id) {

		return service.getVehicle(id);
	}

	@PutMapping("/{id}")
	public Vehicle updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {
		return service.updateVehicle(id, vehicle);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteVehicle(id);
		return "Vehicle Deleted";
	}
	
	@GetMapping("/manufacturer/{manufacturer}")
	public List<Vehicle> getByManufacturer(@PathVariable String manufacturer){
		return service.getByManuFacturer(manufacturer);
	}
	
	@GetMapping("/year/{year}")
	public List<Vehicle> getByModelYear(@PathVariable int year){
		return service.getByModelYear(year);
	}
}
