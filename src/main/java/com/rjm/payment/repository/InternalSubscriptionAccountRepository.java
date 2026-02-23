package com.rjm.payment.repository;

import com.rjm.payment.model.InternalSubscriptionAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InternalSubscriptionAccountRepository extends JpaRepository<InternalSubscriptionAccount, Long> {
    Optional<InternalSubscriptionAccount> findByIsDefaultTrue();
}
