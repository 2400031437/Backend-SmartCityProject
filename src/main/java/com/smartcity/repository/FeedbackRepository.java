package com.smartcity.repository;

import com.smartcity.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByAmenityId(Long amenityId);
    List<Feedback> findAllByOrderByCreatedAtDesc();
}
