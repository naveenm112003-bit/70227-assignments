package com.nano.transportspboot.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.nano.transportspboot.entity.Vehicle;
import com.nano.transportspboot.repository.VehicleRepository;
import com.nano.transportspboot.service.VehicleService;

public class VehicleServiceTest {

    @Mock
    private VehicleRepository repository;

    @InjectMocks
    private VehicleService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveVehicle() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber("TN01AB1234");
        vehicle.setManufacturer("Toyota");

        // Mock repository save behavior
        when(repository.save(any(Vehicle.class))).thenAnswer(invocation -> {
            Vehicle v = invocation.getArgument(0);
            v.setId(1L); // simulate DB auto-generated ID
            return v;
        });

        Vehicle saved = service.addVehicle(vehicle);

        assertEquals(1L, saved.getId());
        assertEquals("Toyota", saved.getManufacturer());
    }

    @Test
    void testGetVehicleByIdSuccess() {
        Vehicle vehicle = new Vehicle();
        vehicle.setId(1L);
        vehicle.setVehicleNumber("TN01AB1234");

        // Mock repository findById
        when(repository.findById(1L)).thenReturn(Optional.of(vehicle));

        Vehicle result = service.getVehicle(1L);
        assertEquals("TN01AB1234", result.getVehicleNumber());
    }

    @Test
    void testGetVehicleByIdNotFound() {
        // Mock repository to return empty
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> service.getVehicle(99L));

        assertEquals("Vehicle Not Found", exception.getMessage());
    }
}