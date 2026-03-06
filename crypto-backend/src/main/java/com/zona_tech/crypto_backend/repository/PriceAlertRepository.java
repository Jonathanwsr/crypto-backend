package com.zona_tech.crypto_backend.repository;

import com.zona_tech.crypto_backend.entity.PriceAlert;
import com.zona_tech.crypto_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PriceAlertRepository extends JpaRepository<PriceAlert, Long> {
    List<PriceAlert> findByUser(User user);
}
