package com.examly.springapp.controller;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @Autowired
    private FineRepo fineRepo;

    @PostMapping
    public ResponseEntity<Fine> addFine(@RequestBody Fine fine) {
        Fine saved = fineRepo.save(fine);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        List<Fine> fines = fineRepo.findAll();
        return ResponseEntity.ok(fines);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        return fineRepo.findById(id)
                .map(fine -> ResponseEntity.ok(fine))
                .orElse(ResponseEntity.notFound().build());
    }
}