package com.smartcity.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IssueDTO {

    private Long id;
    private String type;
    private String title;
    private String location;
    private String description;
    private String reportedBy;

    // keep as string for frontend
    private String status;

    private String date;
}