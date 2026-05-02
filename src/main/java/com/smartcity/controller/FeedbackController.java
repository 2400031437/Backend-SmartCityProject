package com.smartcity.controller;

import com.smartcity.dto.ApiResponse;
import com.smartcity.dto.FeedbackDTO;
import com.smartcity.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<FeedbackDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(feedbackService.getAllFeedback(), "Fetched successfully"));
    }

    @GetMapping("/amenity/{amenityId}")
    public ResponseEntity<ApiResponse<List<FeedbackDTO>>> getByAmenity(
            @PathVariable Long amenityId) {
        return ResponseEntity.ok(
                ApiResponse.success(feedbackService.getFeedbackByAmenity(amenityId), "Fetched successfully"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<FeedbackDTO>> create(@RequestBody FeedbackDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(feedbackService.createFeedback(dto), "Feedback submitted"));
    }
}
