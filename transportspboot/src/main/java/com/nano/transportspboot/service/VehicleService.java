package com.nano.transportspboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nano.transportspboot.entity.Vehicle;
import com.nano.transportspboot.exception.VehicleNotFoundException;
import com.nano.transportspboot.repository.VehicleRepository;

@Service
public class VehicleService {
	
	@Autowired
	private VehicleRepository repo;
	
	public Vehicle addVehicle(Vehicle vehicle) {
		
		return repo.save(vehicle);
	}
	
	public List<Vehicle> getAllVehicles(){
		return repo.findAll();
	}
	
	public Vehicle getVehicle(Long id) {
		return repo.findById(id)
				.orElseThrow(()->new VehicleNotFoundException("Vehicle Not Found"));
	}
	
	public Vehicle updateVehicle(Long id, Vehicle vehicle) {
		Vehicle v = getVehicle(id);
		v.setVehicleNumber(vehicle.getVehicleNumber());
		v.setManufacturer(vehicle.getManufacturer());
		v.setModel(vehicle.getModel());
		v.setModelYear(vehicle.getModelYear());
		v.setVehicleType(vehicle.getVehicleType());
		
		return repo.save(v);
	}
	
	public void deleteVehicle(Long id) {
		repo.deleteById(id);
	}
	
	public List<Vehicle> getByManuFacturer(String manufacturer){
		return repo.findByManufacturer(manufacturer);
	}
	
	public List<Vehicle> getByModelYear(int modelYear){
		return repo.findByModelYear(modelYear);
	}
}
