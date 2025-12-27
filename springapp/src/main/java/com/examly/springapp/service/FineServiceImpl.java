package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Fine;

@Service
public class FineServiceImpl {

    private List<Fine> fines = new ArrayList<>();

    public Fine addFine(Fine fine) {
        fines.add(fine);
        return fine;
    }

    public List<Fine> getAllFines() {
        return fines;
    }
}
