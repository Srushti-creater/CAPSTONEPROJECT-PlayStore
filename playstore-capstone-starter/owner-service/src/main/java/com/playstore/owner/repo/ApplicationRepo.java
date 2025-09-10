package com.playstore.owner.repo;

import com.playstore.owner.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepo extends JpaRepository<Application, Long> {
    List<Application> findByVisibleTrue();
    List<Application> findByNameContainingIgnoreCaseAndVisibleTrue(String q);
}
