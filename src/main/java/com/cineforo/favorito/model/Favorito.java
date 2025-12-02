package com.cineforo.favorito.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "favoritos")
public class Favorito {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(name = "created_at")
    private OffsetDateTime createdAt;
    
    @Column(name = "user_id", nullable = false)
    private UUID userId;
    
    @Column(name = "movie_id", nullable = false)
    private Integer movieId;
    
    @Column(name = "movie_title")
    private String movieTitle;
    
    @Column(name = "movie_poster")
    private String moviePoster;
    
    @Column(name = "movie_rating")
    private Double movieRating;
    
    public Favorito() {
        this.createdAt = OffsetDateTime.now();
    }
    
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
    
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    
    public Integer getMovieId() { return movieId; }
    public void setMovieId(Integer movieId) { this.movieId = movieId; }
    
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    
    public String getMoviePoster() { return moviePoster; }
    public void setMoviePoster(String moviePoster) { this.moviePoster = moviePoster; }
    
    public Double getMovieRating() { return movieRating; }
    public void setMovieRating(Double movieRating) { this.movieRating = movieRating; }
}