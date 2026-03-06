package com.zona_tech.crypto_backend.controller;

import com.zona_tech.crypto_backend.dto.PriceAlertDTO;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.service.PriceAlertService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class PriceAlertController {

    private final PriceAlertService alertService;

    public PriceAlertController(PriceAlertService alertService) {
        this.alertService = alertService;
    }

    // LISTA ALERTAS DO USUÁRIO LOGADO
    @GetMapping
    public ResponseEntity<List<PriceAlertDTO>> getMyAlerts(@AuthenticationPrincipal User user) {
        if (user == null)
            return ResponseEntity.status(401).build();

        return ResponseEntity.ok(alertService.getUserAlerts(user.getFirebaseUid()));
    }

    // CRIA UM ALERTA PARA O USUÁRIO
    @PostMapping
    public ResponseEntity<PriceAlertDTO> createAlert(
            @AuthenticationPrincipal User user,
            @RequestBody PriceAlertDTO alertDTO) {

        if (user == null)
            return ResponseEntity.status(401).build();

        PriceAlertDTO created = alertService.createAlert(user.getFirebaseUid(), alertDTO);
        return ResponseEntity.ok(created);
    }
}
