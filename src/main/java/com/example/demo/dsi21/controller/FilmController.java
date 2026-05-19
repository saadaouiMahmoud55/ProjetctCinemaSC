package com.example.demo.dsi21.controller;
 
import com.example.demo.dsi21.model.Film;
import com.example.demo.dsi21.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/films")
@CrossOrigin(origins = "*")   // ← CORRIGE l'erreur "connexion à l'API"
public class FilmController {
 
    @Autowired
    private FilmService filmService;
 
    // ── GET tous les films ──────────────────────────
    @GetMapping
    public List<Film> getAllFilms() {
        return filmService.findAll();
    }
 
    // ── GET un film par ID ──────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        return filmService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    // ── POST créer un film ──────────────────────────
    @PostMapping
    public Film createFilm(@RequestBody Film film) {
        return filmService.save(film);
    }
 
    // ── PUT modifier un film ────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable Long id,
                                           @RequestBody Film filmDetails) {
        return filmService.findById(id).map(film -> {
            film.setTitre(filmDetails.getTitre());
            film.setAnnee(filmDetails.getAnnee());
            film.setDuree(filmDetails.getDuree());
            film.setGenre(filmDetails.getGenre());
            film.setRealisateur(filmDetails.getRealisateur());
            return ResponseEntity.ok(filmService.save(film));
        }).orElse(ResponseEntity.notFound().build());
    }
 
    // ── DELETE supprimer un film ────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFilm(@PathVariable Long id) {
        if (filmService.findById(id).isEmpty())
            return ResponseEntity.notFound().build();
        filmService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
 
    // ── GET nombre total de films ───────────────────
    @GetMapping("/count")
    public long countFilms() {
        return filmService.count();
    }
}