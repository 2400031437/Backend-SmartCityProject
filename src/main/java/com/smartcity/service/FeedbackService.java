package com.smartcity.service;

import com.smartcity.dto.FeedbackDTO;
import java.util.List;

public interface FeedbackService {
    List<FeedbackDTO> getAllFeedback();
    FeedbackDTO createFeedback(FeedbackDTO dto);
    List<FeedbackDTO> getFeedbackByAmenity(Long amenityId);
}
