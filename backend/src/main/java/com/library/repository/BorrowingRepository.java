// BorrowingRepository.java - Version complète
package com.library.repository;

import com.library.entity.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    
    // Récupérer les emprunts actifs d'un livre (non retournés)
    List<Borrowing> findByBookIdAndDateRetourIsNull(Long bookId);
    
    // Récupérer les emprunts actifs d'un enfant (non retournés)
    List<Borrowing> findByChildIdAndDateRetourIsNull(Long childId);
    
    // Récupérer tous les emprunts d'un livre
    List<Borrowing> findByBookId(Long bookId);
    
    // Récupérer tous les emprunts d'un enfant
    List<Borrowing> findByChildId(Long childId);
    
    // Récupérer les emprunts entre deux dates
    List<Borrowing> findByDateEmpruntBetween(LocalDate startDate, LocalDate endDate);
    
    // Récupérer les emprunts en retard (si vous avez une durée d'emprunt maximale)
    @Query("SELECT b FROM Borrowing b WHERE b.dateRetour IS NULL AND b.dateEmprunt < :date")
    List<Borrowing> findLateBorrowings(LocalDate date);
    
    // Compter les emprunts actifs d'un enfant
    long countByChildIdAndDateRetourIsNull(Long childId);
    
    // Compter les emprunts actifs d'un livre
    long countByBookIdAndDateRetourIsNull(Long bookId);
}