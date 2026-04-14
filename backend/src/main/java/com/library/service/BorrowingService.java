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
    public Borrowing borrowBook(Long bookId, Long childId, String signature) {
        Book book = bookService.getBookById(bookId);
        Child child = childService.getChildById(childId);
        
        if (!"DISPONIBLE".equals(book.getStatut())) {
            throw new RuntimeException("Le livre n'est pas disponible");
        }
        
        Borrowing borrowing = new Borrowing();
        borrowing.setBook(book);
        borrowing.setChild(child);
        borrowing.setSignature(signature);
        borrowing.setDateEmprunt(LocalDate.now());
        
        return borrowingRepository.save(borrowing);
    }
    
    @Transactional
    public Borrowing returnBook(Long borrowingId) {
        Borrowing borrowing = borrowingRepository.findById(borrowingId)
            .orElseThrow(() -> new RuntimeException("Emprunt non trouvé"));
        
        borrowing.setDateRetour(LocalDate.now());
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