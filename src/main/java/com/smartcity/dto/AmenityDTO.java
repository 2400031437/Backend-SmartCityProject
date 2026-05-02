package com.smartcity.dto;

import lombok.*;

@Data 
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AmenityDTO {
    private Long id;
    private String name;
    private String category;
    private String description;
    private String address;
    private Double rating;
    private Boolean accessible;
}
