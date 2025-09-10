package com.playstore.owner.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="applications")
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ownerId;
    @Column(unique = true)
    private String name;
    private String description;
    private String genre;
    private boolean visible = true;
    private Double avgRatingCached = 0.0;
    private Instant createdAt = Instant.now();

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }
    public Double getAvgRatingCached() { return avgRatingCached; }
    public void setAvgRatingCached(Double avgRatingCached) { this.avgRatingCached = avgRatingCached; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
