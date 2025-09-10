package com.playstore.owner.web;

import com.playstore.owner.model.Application;
import com.playstore.owner.repo.ApplicationRepo;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/apps")
public class ApplicationController {
    private final ApplicationRepo apps;
    public ApplicationController(ApplicationRepo apps) { this.apps = apps; }

    @PostMapping
    public Application create(@RequestBody Application a) {
        return apps.save(a);
    }

    @GetMapping("/{id}")
    public Application get(@PathVariable Long id) {
        return apps.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Application update(@PathVariable Long id, @RequestBody Application b) {
        Application a = apps.findById(id).orElseThrow();
        a.setName(b.getName());
        a.setDescription(b.getDescription());
        a.setGenre(b.getGenre());
        a.setVisible(b.isVisible());
        a.setAvgRatingCached(b.getAvgRatingCached());
        return apps.save(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        apps.deleteById(id);
    }

    @PatchMapping("/{id}/visibility")
    public Application visibility(@PathVariable Long id, @RequestBody Visibility v) {
        Application a = apps.findById(id).orElseThrow();
        a.setVisible(v.visible());
        return apps.save(a);
    }
    record Visibility(boolean visible) {}

    // Public endpoints for user-service
    @GetMapping("/public")
    public List<Application> publicList(@RequestParam(required = false) String q) {
        if (q != null && !q.isBlank()) return apps.findByNameContainingIgnoreCaseAndVisibleTrue(q);
        return apps.findByVisibleTrue();
    }
}
