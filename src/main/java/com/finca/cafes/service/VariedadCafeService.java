package com.finca.cafes.service;

import com.finca.cafes.entity.VariedadCafe;
import com.finca.cafes.repository.VariedadCafeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VariedadCafeService {

    private final VariedadCafeRepository repository;

    public VariedadCafeService(VariedadCafeRepository repository) {
        this.repository = repository;
    }

    public VariedadCafe guardar(VariedadCafe variedad) {
        return repository.save(variedad);
    }

    public List<VariedadCafe> obtenerTodos() {
        return repository.findAll();
    }
}