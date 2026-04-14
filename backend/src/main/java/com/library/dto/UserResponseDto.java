package com.library.dto;

import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String username;
    private String nom;
    private String prenom;
    private String sexe;
    private String contact;
    private String poste;
    private String email;
    private String role;
}