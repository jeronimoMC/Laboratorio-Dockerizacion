package com.videojuegos.controller;

import com.videojuegos.model.Videojuego;
import com.videojuegos.service.VideojuegoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/videojuegos")
@CrossOrigin(origins = "*")
public class VideojuegoController {

    private final VideojuegoService videojuegoService;

    public VideojuegoController(VideojuegoService videojuegoService) {
        this.videojuegoService = videojuegoService;
    }

    // GET - Obtener todos los videojuegos
    @GetMapping
    public ResponseEntity<List<Videojuego>> obtenerTodos() {
        List<Videojuego> videojuegos = videojuegoService.obtenerTodos();
        return ResponseEntity.ok(videojuegos);
    }

    // GET - Obtener videojuego por ID
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> obtenerPorId(@PathVariable Long id) {
        Optional<Videojuego> videojuego = videojuegoService.obtenerPorId(id);
        return videojuego.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Crear nuevo videojuego
    @PostMapping
    public ResponseEntity<Videojuego> crear(@Valid @RequestBody Videojuego videojuego) {
        Videojuego nuevoVideojuego = videojuegoService.crear(videojuego);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVideojuego);
    }

    // PUT - Actualizar videojuego existente
    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> actualizar(@PathVariable Long id, 
                                                   @Valid @RequestBody Videojuego videojuego) {
        Videojuego videojuegoActualizado = videojuegoService.actualizar(id, videojuego);
        if (videojuegoActualizado != null) {
            return ResponseEntity.ok(videojuegoActualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE - Eliminar videojuego
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = videojuegoService.eliminar(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET - Buscar por título
    @GetMapping("/buscar/titulo")
    public ResponseEntity<List<Videojuego>> buscarPorTitulo(@RequestParam String titulo) {
        List<Videojuego> videojuegos = videojuegoService.buscarPorTitulo(titulo);
        return ResponseEntity.ok(videojuegos);
    }

    // GET - Buscar por género
    @GetMapping("/buscar/genero")
    public ResponseEntity<List<Videojuego>> buscarPorGenero(@RequestParam String genero) {
        List<Videojuego> videojuegos = videojuegoService.buscarPorGenero(genero);
        return ResponseEntity.ok(videojuegos);
    }

    // GET - Buscar por plataforma
    @GetMapping("/buscar/plataforma")
    public ResponseEntity<List<Videojuego>> buscarPorPlataforma(@RequestParam String plataforma) {
        List<Videojuego> videojuegos = videojuegoService.buscarPorPlataforma(plataforma);
        return ResponseEntity.ok(videojuegos);
    }
}

