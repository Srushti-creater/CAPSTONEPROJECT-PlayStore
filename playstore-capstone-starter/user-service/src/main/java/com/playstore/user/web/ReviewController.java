package com.playstore.user.web;

import com.playstore.user.model.Review;
import com.playstore.user.repo.ReviewRepo;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/apps")
public class ReviewController {
    private final ReviewRepo reviews;
    public ReviewController(ReviewRepo reviews) { this.reviews = reviews; }

    @PostMapping("/{appId}/reviews")
    public Review add(@PathVariable Long appId, @RequestBody Review r) {
        r.setAppId(appId);
        return reviews.save(r);
    }

    @GetMapping("/{appId}/reviews")
    public List<Review> list(@PathVariable Long appId) {
        return reviews.findByAppId(appId);
    }
}
