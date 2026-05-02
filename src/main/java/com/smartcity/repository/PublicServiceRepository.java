package com.smartcity.repository;

import com.smartcity.entity.PublicService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PublicServiceRepository extends JpaRepository<PublicService, Long> {
    List<PublicService> findByCategory(String category);
    List<PublicService> findByStatus(PublicService.Status status);
    List<PublicService> findByNameContainingIgnoreCase(String name);
}
