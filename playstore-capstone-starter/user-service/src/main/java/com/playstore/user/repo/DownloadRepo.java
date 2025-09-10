package com.playstore.user.repo;

import com.playstore.user.model.Download;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DownloadRepo extends JpaRepository<Download, Long> {
    List<Download> findByUserId(Long userId);
}
