package com.rjm.payment.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_trail")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditTrail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action; // INITIATE_PAYMENT, SET_DEFAULT_ACCOUNT, etc.
    private String actor; // Username or SystemID
    private String status; // SUCCESS, FAILURE

    @Column(length = 2000)
    private String details;

    private String ipAddress;

    @CreationTimestamp
    private LocalDateTime timestamp;
}
