package com.videojuegos.repository;

import com.videojuegos.model.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {
    
    // Buscar por título (case-insensitive)
    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);
    
    // Buscar por género
    List<Videojuego> findByGenero(String genero);
    
    // Buscar por plataforma
    List<Videojuego> findByPlataforma(String plataforma);
    
    // Buscar por título exacto
    Optional<Videojuego> findByTitulo(String titulo);
}

