package com.smartcity.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PublicServiceDTO {
    private Long id;
    private String name;
    private String category;
    private String description;
    private String contact;
    private String operatingHours;
    private String status;
}
