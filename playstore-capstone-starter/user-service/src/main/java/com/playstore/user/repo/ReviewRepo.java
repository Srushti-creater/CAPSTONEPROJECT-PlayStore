package com.playstore.user.repo;

import com.playstore.user.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepo extends JpaRepository<Review, Long> {
    List<Review> findByAppId(Long appId);
}
