package com.zona_tech.crypto_backend.repository;

import com.zona_tech.crypto_backend.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {


    boolean existsByAssasPaymentId(String assasPaymentId);
}