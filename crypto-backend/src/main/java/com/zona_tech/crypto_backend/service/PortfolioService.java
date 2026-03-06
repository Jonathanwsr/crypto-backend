package com.zona_tech.crypto_backend.service;


import com.zona_tech.crypto_backend.dto.PortfolioDTO;
import com.zona_tech.crypto_backend.entity.Portfolio;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.repository.PortfolioRepository;
import com.zona_tech.crypto_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final UserRepository userRepository;

    public PortfolioService(PortfolioRepository portfolioRepository, UserRepository userRepository) {
        this.portfolioRepository = portfolioRepository;
        this.userRepository = userRepository;
    }

    // Pega o portfólio do usuário
    public List<PortfolioDTO> getUserPortfolio(String uid) {
        // Validação de segurança: este usuário é premium?
        User user = getUserOrThrow(uid);

        // Descomente a linha abaixo se quiser forçar Premium
        // if (!"premium".equals(user.getSubscriptionStatus())) { throw ... }

        List<Portfolio> portfolios = portfolioRepository.findByFirebaseUid(uid);
        return portfolios.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Adiciona um item ao portfólio
    public PortfolioDTO addPortfolioItem(String uid, PortfolioDTO dto) {
        User user = getUserOrThrow(uid);

        // Descomente a linha abaixo se quiser forçar Premium
        // if (!"premium".equals(user.getSubscriptionStatus())) { throw ... }

        Portfolio portfolio = new Portfolio();
        portfolio.setUser(user);
        portfolio.setCoinId(dto.getCoinId());
        portfolio.setAmountOwned(dto.getAmountOwned());
        portfolio.setTotalInvestedBrl(dto.getTotalInvestedBrl());

        Portfolio saved = portfolioRepository.save(portfolio);
        return convertToDTO(saved);
    }

    private User getUserOrThrow(String uid) {
        return userRepository.findById(uid)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + uid));
    }

    private PortfolioDTO convertToDTO(Portfolio portfolio) {
        PortfolioDTO dto = new PortfolioDTO();
        dto.setCoinId(portfolio.getCoinId());
        dto.setAmountOwned(portfolio.getAmountOwned());
        dto.setTotalInvestedBrl(portfolio.getTotalInvestedBrl());
        return dto;
    }
}