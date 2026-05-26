package com.library.service;

import com.library.entity.Borrowing;
import com.library.entity.Book;
import com.library.entity.Child;
import com.library.repository.BorrowingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowingService {
    private final BorrowingRepository borrowingRepository;
    private final BookService bookService;
    private final ChildService childService;
    
    public List<Borrowing> getAllBorrowings() {
        return borrowingRepository.findAll();
    }
    
    @Transactional
    public Borrowing borrowBook(Long bookId, Long childId, String signature, LocalDate dateRetourPrevue) {
        Book book = bookService.getBookById(bookId);
        Child child = childService.getChildById(childId);
        
        if (!"DISPONIBLE".equals(book.getStatut())) {
            throw new RuntimeException("Le livre n'est pas disponible");
        }
        
        // Pas besoin de setStatut ici ! Le getStatut() calculé gère tout seul
        
        Borrowing borrowing = new Borrowing();
        borrowing.setBook(book);
        borrowing.setChild(child);
        borrowing.setSignature(signature);
        borrowing.setDateEmprunt(LocalDate.now());
        borrowing.setDateRetourPrevue(dateRetourPrevue);
        
        return borrowingRepository.save(borrowing);
    }
    
    @Transactional
    public Borrowing returnBook(Long borrowingId) {
        Borrowing borrowing = borrowingRepository.findById(borrowingId)
            .orElseThrow(() -> new RuntimeException("Emprunt non trouvé"));
        
        borrowing.setDateRetour(LocalDate.now());
        
        // Pas besoin de setStatut ici non plus ! Le getStatut() calculé utilisera dateRetour
        
        return borrowingRepository.save(borrowing);
    }
    
    @Transactional
    public Borrowing updateBorrowing(Long id, LocalDate dateEmprunt, LocalDate dateRetourPrevue, LocalDate dateRetour, String signature) {
        Borrowing borrowing = borrowingRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Emprunt non trouvé"));
        
        if (dateEmprunt != null) {
            borrowing.setDateEmprunt(dateEmprunt);
        }
        if (dateRetourPrevue != null) {
            borrowing.setDateRetourPrevue(dateRetourPrevue);
        }
        if (dateRetour != null) {
            borrowing.setDateRetour(dateRetour);
        } else if (dateRetour == null && borrowing.getDateRetour() != null) {
            // Si on efface la date de retour, le livre redevient emprunté
            borrowing.setDateRetour(null);
        }
        
        if (signature != null && !signature.isEmpty()) {
            borrowing.setSignature(signature);
        }
        
        return borrowingRepository.save(borrowing);
    }
    
    public List<Borrowing> getActiveBorrowings() {
        return borrowingRepository.findAll().stream()
            .filter(borrowing -> borrowing.getDateRetour() == null)
            .toList();
    }
    
    public List<Borrowing> getBorrowingsByBook(Long bookId) {
        return borrowingRepository.findByBookId(bookId);
    }
    
    public List<Borrowing> getBorrowingsByChild(Long childId) {
        return borrowingRepository.findByChildId(childId);
    }
    
    public boolean isBookBorrowed(Long bookId) {
        return !borrowingRepository.findByBookIdAndDateRetourIsNull(bookId).isEmpty();
    }
    
    public List<Borrowing> getActiveBorrowingsByChild(Long childId) {
        return borrowingRepository.findByChildIdAndDateRetourIsNull(childId);
    }
}