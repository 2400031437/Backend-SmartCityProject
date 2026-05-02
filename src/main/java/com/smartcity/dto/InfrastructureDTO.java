package com.smartcity.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class InfrastructureDTO {
    private Long id;
    private String name;
    private String type;
    private String location;
    private String condition;
    private String lastInspected;
    private String details;
}
