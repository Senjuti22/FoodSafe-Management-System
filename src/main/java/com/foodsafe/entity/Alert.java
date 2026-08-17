package com.foodsafe.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Message is required")
    @Column(length = 1000)
    private String message;

    @NotNull(message = "Alert type is required")
    @Enumerated(EnumType.STRING)
    private AlertType type;

    @NotNull(message = "Severity is required")
    @Enumerated(EnumType.STRING)
    private AlertSeverity severity;

    // Server-managed fields (set automatically on creation).
    private LocalDateTime createdAt;

    private boolean resolved;
}
