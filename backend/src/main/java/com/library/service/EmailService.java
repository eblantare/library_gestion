package com.library.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    
    public void sendPasswordResetEmail(String to, String token) {
        // Version simplifiée - affiche juste le lien dans la console
        String resetLink = "http://localhost:4200/reset-password?token=" + token;
        
        System.out.println("\n========================================");
        System.out.println("📧 EMAIL DE RÉINITIALISATION");
        System.out.println("========================================");
        System.out.println("À: " + to);
        System.out.println("Sujet: Réinitialisation de votre mot de passe");
        System.out.println("\n🔗 LIEN DE RÉINITIALISATION:");
        System.out.println(resetLink);
        System.out.println("\n⏰ Ce lien est valable 1 heure");
        System.out.println("========================================\n");
    }
}