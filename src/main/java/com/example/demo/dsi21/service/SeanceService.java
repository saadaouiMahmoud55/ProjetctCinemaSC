package com.example.demo.dsi21.service;

import com.example.demo.dsi21.model.Seance;
import com.example.demo.dsi21.repository.SeanceRepository;
import com.example.demo.dsi21.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SeanceService {

    @Autowired
    private SeanceRepository seanceRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    public List<Seance> findAll() {
        return seanceRepository.findAll();
    }

    public Optional<Seance> findById(Long id) {
        return seanceRepository.findById(id);
    }

    public Seance save(Seance seance) {
        return seanceRepository.save(seance);
    }

    @Transactional
    public void deleteById(Long id) {
        reservationRepository.deleteBySeanceId(id);
        seanceRepository.deleteById(id);
    }

    public long count() {
        return seanceRepository.count();
    }
}