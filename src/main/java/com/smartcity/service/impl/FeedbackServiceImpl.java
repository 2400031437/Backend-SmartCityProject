package com.smartcity.service.impl;

import com.smartcity.dto.FeedbackDTO;
import com.smartcity.entity.Amenity;
import com.smartcity.entity.Feedback;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.AmenityRepository;
import com.smartcity.repository.FeedbackRepository;
import com.smartcity.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private AmenityRepository amenityRepository;

    @Override
    public List<FeedbackDTO> getAllFeedback() {
        return feedbackRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public FeedbackDTO createFeedback(FeedbackDTO dto) {
        Amenity amenity = amenityRepository.findById(dto.getAmenityId())
                .orElseThrow(() -> new ResourceNotFoundException("Amenity not found: " + dto.getAmenityId()));

        Feedback feedback = Feedback.builder()
                .amenity(amenity)
                .rating(dto.getRating())
                .comment(dto.getComment())
                .name(dto.getName())
                .build();

        Feedback saved = feedbackRepository.save(feedback);

        // Recalculate amenity average rating
        List<Feedback> allFeedback = feedbackRepository.findByAmenityId(amenity.getId());
        double avg = allFeedback.stream().mapToInt(Feedback::getRating).average().orElse(0.0);
        amenity.setRating(Math.round(avg * 10.0) / 10.0);
        amenityRepository.save(amenity);

        return toDTO(saved);
    }

    @Override
    public List<FeedbackDTO> getFeedbackByAmenity(Long amenityId) {
        return feedbackRepository.findByAmenityId(amenityId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private FeedbackDTO toDTO(Feedback f) {
        return FeedbackDTO.builder()
                .id(f.getId())
                .amenityId(f.getAmenity() != null ? f.getAmenity().getId() : null)
                .amenityName(f.getAmenity() != null ? f.getAmenity().getName() : null)
                .rating(f.getRating())
                .comment(f.getComment())
                .name(f.getName())
                .date(f.getCreatedAt() != null ? f.getCreatedAt().toLocalDate().toString() : null)
                .build();
    }
}
