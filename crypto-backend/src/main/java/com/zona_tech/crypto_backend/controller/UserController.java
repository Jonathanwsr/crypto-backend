package com.zona_tech.crypto_backend.controller;

import com.zona_tech.crypto_backend.dto.UserTermsDTO;
import com.zona_tech.crypto_backend.entity.User;
import com.zona_tech.crypto_backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // --- MÉTODO MÁGICO para pegar o ID com segurança ---
    private String getAuthenticatedUid() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getPrincipal() == null) {
            throw new RuntimeException("Usuário não autenticado no contexto de segurança!");
        }
        // O principal foi definido no FirebaseJwtFilter como uma String (UID)
        return (String) authentication.getPrincipal();
    }

    @PostMapping("/accept-terms")
    public ResponseEntity<User> acceptTerms(@RequestBody UserTermsDTO termsDTO) {
        // Pega o ID manualmente em vez de usar @AuthenticationPrincipal
        String uid = getAuthenticatedUid();

        System.out.println(">>> CONTROLLER: Aceitando termos para UID: " + uid); // Log de depuração

        User user = userService.acceptTerms(uid);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/fcm-token")
    public ResponseEntity<User> updateFcmToken(@RequestParam String token) {
        String uid = getAuthenticatedUid();
        User user = userService.updateFcmToken(uid, token);
        return ResponseEntity.ok(user);
    }

    // Endpoint para o Flutter buscar o perfil e status da assinatura
    @GetMapping("/me")
    public ResponseEntity<User> getMyProfile() {
        String uid = getAuthenticatedUid();
        // Podemos usar o mesmo método de updateFcmToken ou criar um findById no service
        // Vou reutilizar o update apenas para retornar o user atualizado,
        // mas o ideal é ter um método 'getUser(uid)' no service.
        // Como o acceptTerms busca o usuário, vamos usar a lógica do getUserOrThrow via reflexo
        // Mas para simplificar agora, vamos assumir que o acceptTerms já foi chamado.
        // Vamos criar um endpoint simples no futuro.
        return ResponseEntity.ok().build();
    }
}