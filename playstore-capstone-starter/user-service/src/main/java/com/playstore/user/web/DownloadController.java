package com.playstore.user.web;

import com.playstore.user.model.Download;
import com.playstore.user.repo.DownloadRepo;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/downloads")
public class DownloadController {
    private final DownloadRepo repo;
    public DownloadController(DownloadRepo repo) { this.repo = repo; }

    @PostMapping("/{appId}")
    public Download download(@PathVariable Long appId, @RequestBody(required = false) Map<String, String> body) {
        Download d = new Download();
        d.setAppId(appId);
        d.setUserId(1L); // demo user id
        d.setVersion(body != null ? body.getOrDefault("version", "1.0.0") : "1.0.0");
        return repo.save(d);
    }

    @GetMapping("/me")
    public List<Download> myDownloads() {
        return repo.findByUserId(1L);
    }
}
