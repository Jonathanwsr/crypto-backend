package com.zona_tech.crypto_backend.service;

import com.zona_tech.crypto_backend.dto.PriceAlertDTO;
import com.zona_tech.crypto_backend.entity.PriceAlert;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.repository.PriceAlertRepository;
import com.zona_tech.crypto_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PriceAlertService {

    private final PriceAlertRepository alertRepository;
    private final UserRepository userRepository;

    public PriceAlertService(PriceAlertRepository alertRepository, UserRepository userRepository) {
        this.alertRepository = alertRepository;
        this.userRepository = userRepository;
    }

    // 📌 LISTA ALERTAS DO USUÁRIO
    public List<PriceAlertDTO> getUserAlerts(String firebaseUid) {
        User user = getUserOrThrow(firebaseUid);

        return alertRepository.findByUser(user).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 📌 CRIA ALERTA
    public PriceAlertDTO createAlert(String firebaseUid, PriceAlertDTO dto) {
        User user = getUserOrThrow(firebaseUid);

        PriceAlert alert = new PriceAlert();
        alert.setUser(user);
        alert.setCoinId(dto.getCoinId());
        alert.setTargetPrice(dto.getTargetPrice());
        alert.setConditionType(dto.getConditionType());
        alert.setActive(true);

        PriceAlert saved = alertRepository.save(alert);
        return convertToDTO(saved);
    }

    // 📌 BUSCA USUÁRIO
    private User getUserOrThrow(String uid) {
        return userRepository.findById(uid)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + uid));
    }

    // 📌 CONVERSÃO ENTITY ⟶ DTO
    private PriceAlertDTO convertToDTO(PriceAlert alert) {
        PriceAlertDTO dto = new PriceAlertDTO();
        dto.setId(alert.getId());
        dto.setCoinId(alert.getCoinId());
        dto.setTargetPrice(alert.getTargetPrice());
        dto.setConditionType(alert.getConditionType());
        dto.setActive(alert.isActive());
        return dto;
    }
}
