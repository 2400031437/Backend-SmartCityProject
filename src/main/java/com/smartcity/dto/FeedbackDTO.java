package com.smartcity.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class FeedbackDTO {
    private Long id;
    private Long amenityId;
    private String amenityName;
    private Integer rating;
    private String comment;
    private String name;
    private String date;
}
