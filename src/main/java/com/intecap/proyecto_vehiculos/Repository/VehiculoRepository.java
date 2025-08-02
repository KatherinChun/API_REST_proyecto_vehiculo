package com.intecap.proyecto_vehiculos.Repository;

import com.intecap.proyecto_vehiculos.Models.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoRepository extends JpaRepository <Vehiculo, Long> {

}
