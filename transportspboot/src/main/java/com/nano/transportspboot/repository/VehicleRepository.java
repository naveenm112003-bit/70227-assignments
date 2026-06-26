package com.nano.transportspboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nano.transportspboot.entity.Vehicle;
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
	@Query("SELECT v FROM Vehicle v WHERE v.manufacturer=?1")
	List<Vehicle> findByManufacturer(String manufacturer);
	@Query("SELECT v FROM Vehicle v WHERE v.modelYear=?1")
	List<Vehicle> findByModelYear(int modelYear);
	
}
