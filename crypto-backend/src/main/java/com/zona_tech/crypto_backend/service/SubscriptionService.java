package com.zona_tech.crypto_backend.service;

import com.zona_tech.crypto_backend.dto.SubscriptionWebhookDTO;
import com.zona_tech.crypto_backend.entity.Subscription;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.repository.SubscriptionRepository;
import com.zona_tech.crypto_backend.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository, UserRepository userRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void handleAssasWebhook(SubscriptionWebhookDTO webhook) {

        if (!"PAYMENT_CONFIRMED".equals(webhook.getEvent()) &&
                !"PAYMENT_RECEIVED".equals(webhook.getEvent())) {
            return;
        }

        SubscriptionWebhookDTO.Payment paymentData = webhook.getPayment();

        // Evita duplicidade
        if (subscriptionRepository.existsByAssasPaymentId(paymentData.getId())) {
            System.out.println("Pagamento já processado: " + paymentData.getId());
            return;
        }

        String uid = paymentData.getExternalReference();

        if (uid == null || uid.isEmpty()) {
            System.err.println("Pagamento sem externalReference (UID).");
            return;
        }

        User user = userRepository.findById(uid)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + uid));

        // Atualiza usuário
        user.setSubscriptionStatus("premium");
        userRepository.save(user);

        // Cria assinatura
        Subscription subscription = new Subscription();
        subscription.setUser(user);
        subscription.setAssasPaymentId(paymentData.getId());
        subscription.setAmount(paymentData.getValue());
        subscription.setPaymentAt(LocalDateTime.now());
        subscription.setPlanStartDate(LocalDate.now());
        subscription.setPlanEndDate(LocalDate.now().plusDays(30));

        subscriptionRepository.save(subscription);

        System.out.println("Assinatura ativada para usuário: " + uid);
    }
}
