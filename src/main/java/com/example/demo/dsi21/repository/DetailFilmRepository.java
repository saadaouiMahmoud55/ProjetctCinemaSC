package com.example.demo.dsi21.repository;
 
import com.example.demo.dsi21.model.DetailFilm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
@Repository
public interface DetailFilmRepository extends JpaRepository<DetailFilm, Long> {
	void deleteByFilmId(Long filmId);
}
 