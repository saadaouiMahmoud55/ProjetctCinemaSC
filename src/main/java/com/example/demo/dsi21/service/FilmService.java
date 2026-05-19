package com.example.demo.dsi21.service;

import com.example.demo.dsi21.model.Film;
import com.example.demo.dsi21.repository.FilmRepository;
import com.example.demo.dsi21.repository.SeanceRepository;
import com.example.demo.dsi21.repository.DetailFilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private SeanceRepository seanceRepository;

    @Autowired
    private DetailFilmRepository detailFilmRepository;

    public List<Film> findAll() {
        return filmRepository.findAll();
    }

    public Optional<Film> findById(Long id) {
        return filmRepository.findById(id);
    }

    public Film save(Film film) {
        return filmRepository.save(film);
    }

    @Transactional
    public void deleteById(Long id) {
        detailFilmRepository.deleteByFilmId(id);
        seanceRepository.deleteByFilmId(id);
        filmRepository.deleteById(id);
    }

    public long count() {
        return filmRepository.count();
    }
}