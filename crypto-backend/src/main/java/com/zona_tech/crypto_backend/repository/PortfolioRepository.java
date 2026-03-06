package com.zona_tech.crypto_backend.repository;

import com.zona_tech.crypto_backend.entity.Portfolio;
import com.zona_tech.crypto_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    List<Portfolio> findByUser(User user);


    List<Portfolio> findByFirebaseUid(String uid);
}