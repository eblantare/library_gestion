package com.library.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    public void sendPasswordResetEmail(String to, String token) {
        // Le frontend gère la redirection automatiquement
        // Cette méthode est vide car nous n'avons pas besoin d'email
        System.out.println("Token généré pour: " + to);
        System.out.println("Redirection automatique vers: http://localhost:4200/reset-password?token=" + token);
    }
}