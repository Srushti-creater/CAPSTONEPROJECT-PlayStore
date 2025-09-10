package com.playstore.user.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="downloads")
public class Download {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long appId;
    private Long userId;
    private String version;
    private Instant downloadedAt = Instant.now();

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAppId() { return appId; }
    public void setAppId(Long appId) { this.appId = appId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    public Instant getDownloadedAt() { return downloadedAt; }
    public void setDownloadedAt(Instant downloadedAt) { this.downloadedAt = downloadedAt; }
}
