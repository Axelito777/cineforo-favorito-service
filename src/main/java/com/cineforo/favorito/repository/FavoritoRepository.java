package com.cineforo.favorito.repository;

import com.cineforo.favorito.model.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FavoritoRepository extends JpaRepository<Favorito, UUID> {
    List<Favorito> findByUserId(UUID userId);
    Optional<Favorito> findByUserIdAndMovieId(UUID userId, Integer movieId);
    void deleteByUserIdAndMovieId(UUID userId, Integer movieId);
    long countByUserId(UUID userId);
}