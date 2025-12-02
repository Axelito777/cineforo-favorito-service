package com.cineforo.favorito.service;

import com.cineforo.favorito.model.Favorito;
import com.cineforo.favorito.repository.FavoritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class FavoritoService {
    
    @Autowired
    private FavoritoRepository favoritoRepository;
    
    public List<Favorito> getFavoritosByUser(UUID userId) {
        return favoritoRepository.findByUserId(userId);
    }
    
    public Favorito addFavorito(Favorito favorito) {
        favoritoRepository.findByUserIdAndMovieId(favorito.getUserId(), favorito.getMovieId())
            .ifPresent(existing -> {
                throw new RuntimeException("Este favorito ya existe");
            });
        return favoritoRepository.save(favorito);
    }
    
    @Transactional
    public void removeFavorito(UUID userId, Integer movieId) {
        Favorito favorito = favoritoRepository.findByUserIdAndMovieId(userId, movieId)
            .orElseThrow(() -> new RuntimeException("Favorito no encontrado"));
        favoritoRepository.delete(favorito);
    }
    
    public boolean isFavorito(UUID userId, Integer movieId) {
        return favoritoRepository.findByUserIdAndMovieId(userId, movieId).isPresent();
    }
    
    public long countFavoritos(UUID userId) {
        return favoritoRepository.countByUserId(userId);
    }
}