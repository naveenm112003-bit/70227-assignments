package com.nano.transportspboot;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.nano.transportspboot.entity.Vehicle;
import com.nano.transportspboot.repository.VehicleRepository;

@SpringBootTest
public class VechicleRepositoryTest {

	@Autowired
	VehicleRepository repository;

	@Test
	void saveVehicle() {

		Vehicle vehicle = new Vehicle();

		vehicle.setVehicleNumber("TN01AB1234");
		vehicle.setManufacturer("Toyota");
		vehicle.setModel("Innova");
		vehicle.setModelYear(2023);
		vehicle.setVehicleType("SUV");

		Vehicle saved = repository.save(vehicle);

		assertNotNull(saved.getId());
	}

	@Test
	void saveVehicleWithoutNumber() {

		Vehicle vehicle = new Vehicle();

		vehicle.setManufacturer("Toyota");

		assertThrows(Exception.class, () -> {
			repository.save(vehicle);
		});
	}

	@Test
	void saveInvalidVehicle() {

		Vehicle vehicle = new Vehicle();

		vehicle.setVehicleNumber(null);

		assertThrows(Exception.class, () -> {
			repository.saveAndFlush(vehicle);
		});
	}

	@Test
	void findVehicleByInvalidId() {

		Optional<Vehicle> vehicle = repository.findById(999L);

		assertFalse(vehicle.isEmpty());
	}

}