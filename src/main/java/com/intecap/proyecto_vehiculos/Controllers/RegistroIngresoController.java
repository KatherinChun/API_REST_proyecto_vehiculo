package com.intecap.proyecto_vehiculos.Controllers;

import com.intecap.proyecto_vehiculos.Exceptions.ResourceNotFoundException;
import com.intecap.proyecto_vehiculos.Models.RegistroIngreso;
import com.intecap.proyecto_vehiculos.Repository.RegistroIngresoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registros-ingreso")
public class RegistroIngresoController {

    @Autowired
    private RegistroIngresoRepository registroIngresoRepository;


    @GetMapping
    public List<RegistroIngreso> getAllRegistros() {
        return registroIngresoRepository.findAll();
    }


    @PostMapping
    public RegistroIngreso createRegistroIngreso(@RequestBody RegistroIngreso registroIngreso) {
        return registroIngresoRepository.save(registroIngreso);
    }


    @GetMapping("/{id}")
    public RegistroIngreso getRegistroById(@PathVariable Long id) {
        return registroIngresoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro con ID " + id + " no encontrado."));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRegistro(@PathVariable Long id) {
        RegistroIngreso registro = registroIngresoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro con ID " + id + " no encontrado."));
        registroIngresoRepository.deleteById(id);
        return ResponseEntity.ok("Registro eliminado correctamente.");
    }
}

