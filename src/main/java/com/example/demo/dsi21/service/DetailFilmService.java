package com.example.demo.dsi21.service;
 
import com.example.demo.dsi21.model.DetailFilm;
import com.example.demo.dsi21.repository.DetailFilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.Optional;
 
@Service
public class DetailFilmService {
 
    @Autowired
    private DetailFilmRepository detailFilmRepository;
 
    public List<DetailFilm> findAll() {
        return detailFilmRepository.findAll();
    }
 
    public Optional<DetailFilm> findById(Long id) {
        return detailFilmRepository.findById(id);
    }
 
    public DetailFilm save(DetailFilm detailFilm) {
        return detailFilmRepository.save(detailFilm);
    }
 
    public void deleteById(Long id) {
        detailFilmRepository.deleteById(id);
    }
    
}