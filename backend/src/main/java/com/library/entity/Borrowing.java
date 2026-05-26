package com.library.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "borrowings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Borrowing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    @JsonIgnoreProperties({"borrowings"})
    private Book book;
    
    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
    @JsonIgnoreProperties({"borrowings"})
    private Child child;
    
    @Column(name = "date_emprunt", nullable = false)
    private LocalDate dateEmprunt;
    
    @Column(name = "date_retour_prevue")
    private LocalDate dateRetourPrevue;
    
    @Column(name = "date_retour")
    private LocalDate dateRetour;
    
    @Column(nullable = false, length = 10000)
    private String signature;
    
    @PrePersist
    protected void onCreate() {
        dateEmprunt = LocalDate.now();
    }
}