package com.example.demo.dsi21.controller;
 
import com.example.demo.dsi21.model.Reservation;
import com.example.demo.dsi21.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {
 
    @Autowired
    private ReservationService reservationService;
 
    // ── GET toutes les réservations ─────────────────
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.findAll();
    }
 
    // ── GET réservation par ID ──────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        return reservationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    // ── POST créer réservation ──────────────────────
    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return reservationService.save(reservation);
    }
 
    // ── PUT modifier réservation ────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long id,
                                                          @RequestBody Reservation details) {
        return reservationService.findById(id).map(r -> {
            r.setNomClient(details.getNomClient());
            r.setNombrePlaces(details.getNombrePlaces());
            r.setSeance(details.getSeance());
            return ResponseEntity.ok(reservationService.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }
 
    // ── DELETE annuler réservation ──────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        if (reservationService.findById(id).isEmpty())
            return ResponseEntity.notFound().build();
        reservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
 
    // ── GET nombre de réservations ──────────────────
    @GetMapping("/count")
    public long countReservations() {
        return reservationService.count();
    }
}