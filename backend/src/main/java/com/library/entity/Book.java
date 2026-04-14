package com.library.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String numero;
    
    @Column(nullable = false)
    private String nom;
    
    @Column(nullable = false)
    private String type;
    
    @Column(nullable = false)
    private String niveau;
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Borrowing> borrowings = new ArrayList<>();
    
    public String getStatut() {
        if (borrowings != null && !borrowings.isEmpty()) {
            for (Borrowing borrowing : borrowings) {
                if (borrowing.getDateRetour() == null) {
                    return "EMPRUNTE";
                }
            }
        }
        return "DISPONIBLE";
    }
}