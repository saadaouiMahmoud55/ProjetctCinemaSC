package com.example.demo.dsi21.repository;

import com.example.demo.dsi21.model.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Long> {

    @Modifying
    @Transactional
    void deleteByFilmId(Long filmId);

    @Modifying
    @Transactional
    void deleteBySalleId(Long salleId);

    List<Seance> findBySalleId(Long salleId);
}