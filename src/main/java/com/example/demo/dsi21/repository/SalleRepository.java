package com.example.demo.dsi21.repository;
 
import com.example.demo.dsi21.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
@Repository
public interface SalleRepository extends JpaRepository<Salle, Long> {
}