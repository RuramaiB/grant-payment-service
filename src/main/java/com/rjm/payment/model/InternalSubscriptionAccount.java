package com.rjm.payment.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "internal_subscription_accounts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternalSubscriptionAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountName;

    @Column(nullable = false)
    private String accountNumber; // Will be stored encrypted

    private String provider; // e.g., EcoCash, Bank Name

    private boolean isDefault;
    private boolean enabled;
}
