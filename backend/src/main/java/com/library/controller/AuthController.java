package com.library.controller;

import com.library.dto.*;
import com.library.service.EmailService;
import com.library.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AuthController {
    
    private final UserService userService;
    private final EmailService emailService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        System.out.println("Tentative de login: " + loginRequest.getUsername());
        
        // Admin par défaut (fonctionne même sans base de données)
        if ("admin".equals(loginRequest.getUsername()) && "admin123".equals(loginRequest.getPassword())) {
            LoginResponse response = new LoginResponse();
            response.setToken("fake-jwt-token-" + System.currentTimeMillis());
            response.setUsername("admin");
            response.setRole("ADMIN");
            return ResponseEntity.ok(response);
        }
        
        // Vérifier dans la base de données si l'utilisateur existe
        try {
            var userOpt = userService.findByUsername(loginRequest.getUsername());
            if (userOpt.isPresent() && userService.checkPassword(userOpt.get(), loginRequest.getPassword())) {
                var user = userOpt.get();
                LoginResponse response = new LoginResponse();
                response.setToken("fake-jwt-token-" + System.currentTimeMillis());
                response.setUsername(user.getUsername());
                response.setRole(user.getRole());
                return ResponseEntity.ok(response);
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la vérification en base: " + e.getMessage());
        }
        
        Map<String, String> error = new HashMap<>();
        error.put("message", "Identifiants invalides");
        return ResponseEntity.status(401).body(error);
    }
    
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        try {
            System.out.println("Demande de réinitialisation pour: " + request.getEmail());
            
            if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "L'email est requis");
                return ResponseEntity.badRequest().body(error);
            }
            
            String token = userService.generatePasswordResetToken(request.getEmail());
            
            Map<String, Object> response = new HashMap<>();
            if (token == null) {
                response.put("success", false);
                response.put("message", "Aucun compte n'est associé à cet email");
            } else {
                // Retourner le token directement pour redirection automatique
                response.put("success", true);
                response.put("token", token);
                response.put("message", "Token généré avec succès");
                
                // Afficher le lien dans la console pour information
                String resetLink = "http://localhost:4200/reset-password?token=" + token;
                System.out.println("\n========================================");
                System.out.println("🔗 LIEN DE RÉINITIALISATION: " + resetLink);
                System.out.println("========================================\n");
            }
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Erreur technique: " + e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
    
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordRequest request) {
        try {
            System.out.println("Tentative de réinitialisation pour token: " + request.getToken());
            
            if (!request.getNewPassword().equals(request.getConfirmPassword())) {
                Map<String, String> error = new HashMap<>();
                error.put("message", "Les mots de passe ne correspondent pas");
                return ResponseEntity.badRequest().body(error);
            }
            
            userService.resetPassword(request.getToken(), request.getNewPassword());
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Mot de passe réinitialisé avec succès");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.err.println("Erreur réinitialisation: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/test-email")
    public ResponseEntity<?> testEmail() {
        try {
            System.out.println("=== TEST D'ENVOI D'EMAIL ===");
            
            emailService.sendPasswordResetEmail("blantare.essoham@gmail.com", "test-token-123");
            
            return ResponseEntity.ok(Map.of("message", "Email de test envoyé ! Vérifiez votre boîte mail."));
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}