package com.zona_tech.crypto_backend.controller;

import com.zona_tech.crypto_backend.dto.SubscriptionWebhookDTO;
import com.zona_tech.crypto_backend.service.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/webhooks")
public class WebhookController {

    private final SubscriptionService subscriptionService;

    public WebhookController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/assas")
    public ResponseEntity<String> handleAssasWebhook(@RequestBody SubscriptionWebhookDTO webhook) {
        try {
            System.out.println("Recebido webhook do Asaas: " + webhook.getEvent());
            subscriptionService.handleAssasWebhook(webhook);
            return ResponseEntity.ok("WEBHOOK_RECEIVED");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("ERROR_PROCESSING");
        }
    }
}
