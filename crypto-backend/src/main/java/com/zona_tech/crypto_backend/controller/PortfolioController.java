package com.zona_tech.crypto_backend.controller;

import com.zona_tech.crypto_backend.dto.PortfolioDTO;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.service.PortfolioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    // @AuthenticationPrincipal injeta o usuário que foi validado pelo FirebaseJwtFilter
    @GetMapping
    public ResponseEntity<List<PortfolioDTO>> getMyPortfolio(@AuthenticationPrincipal User user) {
        // O 'user' aqui é a entidade User do *nosso* banco, já autenticado
        return ResponseEntity.ok(portfolioService.getUserPortfolio(user.getFirebaseUid()));
    }

    @PostMapping
    public ResponseEntity<PortfolioDTO> addPortfolioItem(
            @AuthenticationPrincipal User user,
            @RequestBody PortfolioDTO portfolioDTO) {
        PortfolioDTO newEntry = portfolioService.addPortfolioItem(user.getFirebaseUid(), portfolioDTO);
        return ResponseEntity.ok(newEntry);
    }
}