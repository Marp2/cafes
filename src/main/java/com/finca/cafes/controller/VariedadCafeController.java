package com.finca.cafes.controller;

import com.finca.cafes.entity.VariedadCafe;
import com.finca.cafes.service.VariedadCafeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cafes")
public class VariedadCafeController {

    private final VariedadCafeService service;

    public VariedadCafeController(VariedadCafeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VariedadCafe> crear(@RequestBody VariedadCafe variedad) {
        VariedadCafe guardado = service.guardar(variedad);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping
    public ResponseEntity<List<VariedadCafe>> obtenerTodos() {
        List<VariedadCafe> lista = service.obtenerTodos();
        return ResponseEntity.ok(lista);
    }
}