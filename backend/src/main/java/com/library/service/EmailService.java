package com.library.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    
    public void sendPasswordResetEmail(String to, String token) {
        String resetLink = "http://localhost:4200/reset-password?token=" + token;
        
        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         📧 RÉINITIALISATION DE MOT DE PASSE 📧                 ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                              ║");
        System.out.println("║  Destinataire : " + to);
        System.out.println("║                                                                              ║");
        System.out.println("║  🔗 LIEN DE RÉINITIALISATION :                                                ║");
        System.out.println("║  " + resetLink);
        System.out.println("║                                                                              ║");
        System.out.println("║  ⏰ Ce lien expirera dans 1 heure                                             ║");
        System.out.println("║                                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════╝\n");
    }
}