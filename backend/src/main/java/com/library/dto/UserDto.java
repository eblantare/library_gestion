package com.library.dto;

import lombok.Data;

@Data
public class UserDto {
    private String username;
    private String nom;
    private String prenom;
    private String sexe;
    private String contact;
    private String poste;
    private String email;
    private String password;
    private String role;
}