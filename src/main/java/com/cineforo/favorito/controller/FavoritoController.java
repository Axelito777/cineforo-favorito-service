package com.cineforo.favorito.controller;

import com.cineforo.favorito.model.Favorito;
import com.cineforo.favorito.service.FavoritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/favoritos")
@CrossOrigin(origins = "*")
public class FavoritoController {
    
    @Autowired
    private FavoritoService favoritoService;
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Favorito>> getFavoritosByUser(@PathVariable UUID userId) {
        try {
            List<Favorito> favoritos = favoritoService.getFavoritosByUser(userId);
            return ResponseEntity.ok(favoritos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Favorito> addFavorito(@RequestBody Favorito favorito) {
        try {
            Favorito nuevoFavorito = favoritoService.addFavorito(favorito);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoFavorito);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/{userId}/{movieId}")
    public ResponseEntity<Void> removeFavorito(@PathVariable UUID userId, @PathVariable Integer movieId) {
        try {
            favoritoService.removeFavorito(userId, movieId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/{userId}/{movieId}/check")
    public ResponseEntity<Boolean> isFavorito(@PathVariable UUID userId, @PathVariable Integer movieId) {
        try {
            boolean esFavorito = favoritoService.isFavorito(userId, movieId);
            return ResponseEntity.ok(esFavorito);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> countFavoritos(@PathVariable UUID userId) {
        try {
            long count = favoritoService.countFavoritos(userId);
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}