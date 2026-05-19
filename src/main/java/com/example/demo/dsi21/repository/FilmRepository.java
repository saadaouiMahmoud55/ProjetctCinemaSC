package com.example.demo.dsi21.repository;
 
import com.example.demo.dsi21.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    // JpaRepository donne déjà : findAll, findById, save, deleteById, count
}