package com.intecap.proyecto_vehiculos.Controllers;

import com.intecap.proyecto_vehiculos.Exceptions.ResourceNotFoundException;
import com.intecap.proyecto_vehiculos.Models.Vehiculo;
import com.intecap.proyecto_vehiculos.Repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @GetMapping
    public List<Vehiculo> getAllVehiculos() {
        return vehiculoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Vehiculo getVehiculoById(@PathVariable Long id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo con ID " + id + " no encontrado"));
    }

    @PostMapping
    public ResponseEntity<?> createVehiculo(@RequestBody Vehiculo vehiculo) {
        LocalTime ahora = LocalTime.now();
        LocalTime horaInicio = LocalTime.of(9, 0);
        LocalTime horaFin = LocalTime.of(22, 0);

        if (ahora.isBefore(horaInicio) || ahora.isAfter(horaFin)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Registro no permitido fuera del horario (9:00 a 22:00)");
        }

        Vehiculo nuevoVehiculo = vehiculoRepository.save(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVehiculo);
    }

    @PutMapping("/{id}")
    public Vehiculo updateVehiculo(@PathVariable Long id, @RequestBody Vehiculo datosNuevos) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo con ID " + id + " no encontrado"));

        vehiculo.setPlaca(datosNuevos.getPlaca());
        vehiculo.setMarca(datosNuevos.getMarca());
        vehiculo.setColor(datosNuevos.getColor());
        vehiculo.setTipo(datosNuevos.getTipo());
        vehiculo.setFechaRegistro(datosNuevos.getFechaRegistro());

        return vehiculoRepository.save(vehiculo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVehiculo(@PathVariable Long id) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo con ID " + id + " no encontrado"));

        vehiculoRepository.deleteById(id);
        return ResponseEntity.ok("Vehículo eliminado correctamente");
    }
}

