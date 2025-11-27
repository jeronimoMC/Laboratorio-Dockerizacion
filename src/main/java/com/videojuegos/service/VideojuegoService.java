package com.videojuegos.service;

import com.videojuegos.model.Videojuego;
import com.videojuegos.repository.VideojuegoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VideojuegoService {

    private final VideojuegoRepository videojuegoRepository;

    public VideojuegoService(VideojuegoRepository videojuegoRepository) {
        this.videojuegoRepository = videojuegoRepository;
    }

    // Obtener todos los videojuegos
    public List<Videojuego> obtenerTodos() {
        return videojuegoRepository.findAll();
    }

    // Obtener videojuego por ID
    public Optional<Videojuego> obtenerPorId(Long id) {
        return videojuegoRepository.findById(id);
    }

    // Crear nuevo videojuego
    public Videojuego crear(Videojuego videojuego) {
        return videojuegoRepository.save(videojuego);
    }

    // Actualizar videojuego existente
    public Videojuego actualizar(Long id, Videojuego videojuegoActualizado) {
        Optional<Videojuego> videojuegoExistente = videojuegoRepository.findById(id);
        
        if (videojuegoExistente.isPresent()) {
            Videojuego videojuego = videojuegoExistente.get();
            videojuego.setTitulo(videojuegoActualizado.getTitulo());
            videojuego.setGenero(videojuegoActualizado.getGenero());
            videojuego.setPlataforma(videojuegoActualizado.getPlataforma());
            videojuego.setPrecio(videojuegoActualizado.getPrecio());
            videojuego.setFechaLanzamiento(videojuegoActualizado.getFechaLanzamiento());
            videojuego.setStock(videojuegoActualizado.getStock());
            return videojuegoRepository.save(videojuego);
        }
        return null;
    }

    // Eliminar videojuego
    public boolean eliminar(Long id) {
        if (videojuegoRepository.existsById(id)) {
            videojuegoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Buscar por título
    public List<Videojuego> buscarPorTitulo(String titulo) {
        return videojuegoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    // Buscar por género
    public List<Videojuego> buscarPorGenero(String genero) {
        return videojuegoRepository.findByGenero(genero);
    }

    // Buscar por plataforma
    public List<Videojuego> buscarPorPlataforma(String plataforma) {
        return videojuegoRepository.findByPlataforma(plataforma);
    }
}

