package com.intecap.proyecto_vehiculos.Controllers;

import com.intecap.proyecto_vehiculos.Models.RegistroSalida;
import com.intecap.proyecto_vehiculos.Repository.RegistroSalidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/registros-salida")
public class RegistroSalidaController {

    @Autowired
    private RegistroSalidaRepository registroSalidaRepository;

    @GetMapping
    public List<RegistroSalida> getAllRegistros() {
        return registroSalidaRepository.findAll();
    }

    @PostMapping
    public RegistroSalida createRegistroSalida(@RequestBody RegistroSalida registroSalida) {
        return registroSalidaRepository.save(registroSalida);
    }

    @GetMapping("/{id}")
    public RegistroSalida getRegistroById(@PathVariable Long id) {
        return registroSalidaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Registro con ID " + id + " no encontrado."
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRegistro(@PathVariable Long id) {
        RegistroSalida registro = registroSalidaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Registro con ID " + id + " no encontrado."
                ));
        registroSalidaRepository.deleteById(id);
        return ResponseEntity.ok("Registro eliminado correctamente.");
    }
}


