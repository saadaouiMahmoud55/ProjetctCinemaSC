package com.example.demo.dsi21.service;

import com.example.demo.dsi21.model.Salle;
import com.example.demo.dsi21.model.Seance;
import com.example.demo.dsi21.repository.ReservationRepository;
import com.example.demo.dsi21.repository.SalleRepository;
import com.example.demo.dsi21.repository.SeanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SalleService {

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private SeanceRepository seanceRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    public List<Salle> findAll() {
        return salleRepository.findAll();
    }

    public Optional<Salle> findById(Long id) {
        return salleRepository.findById(id);
    }

    public Salle save(Salle salle) {
        return salleRepository.save(salle);
    }

    public long count() {
        return salleRepository.count();
    }

    @Transactional
    public void deleteById(Long id) {
        // 1. Trouver toutes les séances de cette salle
        List<Seance> seances = seanceRepository.findBySalleId(id);

        // 2. Supprimer les réservations de chaque séance
        for (Seance seance : seances) {
            reservationRepository.deleteBySeanceId(seance.getId());
        }

        // 3. Supprimer les séances
        seanceRepository.deleteBySalleId(id);

        // 4. Supprimer la salle
        salleRepository.deleteById(id);
    }
}