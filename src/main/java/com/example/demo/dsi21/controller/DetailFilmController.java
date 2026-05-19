package com.example.demo.dsi21.controller;
 
import com.example.demo.dsi21.model.DetailFilm;
import com.example.demo.dsi21.service.DetailFilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/detailfilms")
@CrossOrigin(origins = "*")
public class DetailFilmController {
 
    @Autowired
    private DetailFilmService detailFilmService;
 
    // ── GET tous ────────────────────────────────────
    @GetMapping
    public List<DetailFilm> getAllDetails() {
        return detailFilmService.findAll();
    }
 
    // ── GET par ID ──────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<DetailFilm> getDetailById(@PathVariable Long id) {
        return detailFilmService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    // ── POST créer ──────────────────────────────────
    @PostMapping
    public DetailFilm createDetail(@RequestBody DetailFilm detail) {
        return detailFilmService.save(detail);
    }
 
    // ── PUT modifier ────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<DetailFilm> updateDetail(@PathVariable Long id,
                                                    @RequestBody DetailFilm details) {
        return detailFilmService.findById(id).map(d -> {
            d.setAffiche(details.getAffiche());
            d.setLangue(details.getLangue());
            d.setSynopsis(details.getSynopsis());
            return ResponseEntity.ok(detailFilmService.save(d));
        }).orElse(ResponseEntity.notFound().build());
    }
 
    // ── DELETE supprimer ────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetail(@PathVariable Long id) {
        if (detailFilmService.findById(id).isEmpty())
            return ResponseEntity.notFound().build();
        detailFilmService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}