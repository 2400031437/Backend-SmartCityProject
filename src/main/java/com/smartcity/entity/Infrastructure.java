package com.smartcity.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "infrastructure")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Infrastructure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String type;
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "infra_condition")
    private InfraCondition infraCondition;

    public enum InfraCondition {
        EXCELLENT, GOOD, FAIR, POOR
    }

    @Column(name = "last_inspected")
    private LocalDate lastInspected;

    @Column(columnDefinition = "TEXT")
    private String details;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.infraCondition == null)
            this.infraCondition = InfraCondition.GOOD;
    }
}