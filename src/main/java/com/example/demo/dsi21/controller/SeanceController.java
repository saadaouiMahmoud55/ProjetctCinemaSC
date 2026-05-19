package com.example.demo.dsi21.controller;
 
import com.example.demo.dsi21.model.Seance;
import com.example.demo.dsi21.service.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/seances")
@CrossOrigin(origins = "*")
public class SeanceController {
 
    @Autowired
    private SeanceService seanceService;
 
    // ── GET toutes les séances ──────────────────────
    @GetMapping
    public List<Seance> getAllSeances() {
        return seanceService.findAll();
    }
 
    // ── GET séance par ID ───────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Seance> getSeanceById(@PathVariable Long id) {
        return seanceService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    // ── POST créer séance ───────────────────────────
    @PostMapping
    public Seance createSeance(@RequestBody Seance seance) {
        return seanceService.save(seance);
    }
 
    // ── PUT modifier séance ─────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<Seance> updateSeance(@PathVariable Long id,
                                                @RequestBody Seance details) {
        return seanceService.findById(id).map(s -> {
            s.setDateSeance(details.getDateSeance());
            s.setHeure(details.getHeure());
            s.setPlacesDisponibles(details.getPlacesDisponibles());
            s.setFilm(details.getFilm());
            s.setSalle(details.getSalle());
            return ResponseEntity.ok(seanceService.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }
 
    // ── DELETE supprimer séance ─────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeance(@PathVariable Long id) {
        if (seanceService.findById(id).isEmpty())
            return ResponseEntity.notFound().build();
        seanceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
 
    // ── GET nombre de séances ───────────────────────
    @GetMapping("/count")
    public long countSeances() {
        return seanceService.count();
    }
}
 