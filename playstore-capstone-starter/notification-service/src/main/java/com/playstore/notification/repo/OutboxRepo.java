package com.playstore.notification.repo;

import com.playstore.notification.model.Outbox;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OutboxRepo extends JpaRepository<Outbox, Long> {
    List<Outbox> findByStatus(String status);
}
