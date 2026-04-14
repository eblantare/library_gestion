package com.library.controller;

import com.library.dto.BorrowRequest;
import com.library.dto.ReturnRequest;
import com.library.entity.Borrowing;
import com.library.service.BorrowingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrowings")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class BorrowingController {
    private final BorrowingService borrowingService;
    
    @GetMapping
    public ResponseEntity<List<Borrowing>> getAllBorrowings() {
        System.out.println("=== Récupération de tous les emprunts ===");
        List<Borrowing> borrowings = borrowingService.getAllBorrowings();
        System.out.println("Nombre d'emprunts trouvés: " + borrowings.size());
        borrowings.forEach(b -> {
            System.out.println("  - ID: " + b.getId() + 
                ", Livre: " + (b.getBook() != null ? b.getBook().getNom() : "null") + 
                ", Lecteur: " + (b.getChild() != null ? b.getChild().getNom() : "null") +
                ", Date retour: " + b.getDateRetour());
        });
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Borrowing>> getActiveBorrowings() {
        System.out.println("=== Récupération des emprunts actifs ===");
        List<Borrowing> borrowings = borrowingService.getActiveBorrowings();
        System.out.println("Nombre d'emprunts actifs: " + borrowings.size());
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByBook(@PathVariable Long bookId) {
        System.out.println("=== Récupération des emprunts du livre ID: " + bookId);
        List<Borrowing> borrowings = borrowingService.getBorrowingsByBook(bookId);
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/child/{childId}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByChild(@PathVariable Long childId) {
        System.out.println("=== Récupération des emprunts de l'enfant ID: " + childId);
        List<Borrowing> borrowings = borrowingService.getBorrowingsByChild(childId);
        return ResponseEntity.ok(borrowings);
    }
    
    @PostMapping("/borrow")
    public ResponseEntity<?> borrowBook(@RequestBody BorrowRequest borrowRequest) {
        try {
            System.out.println("=== Nouvel emprunt ===");
            System.out.println("Livre ID: " + borrowRequest.getBookId());
            System.out.println("Enfant ID: " + borrowRequest.getChildId());
            System.out.println("Signature: " + (borrowRequest.getSignature() != null ? "présente" : "absente"));
            
            Borrowing borrowing = borrowingService.borrowBook(
                borrowRequest.getBookId(),
                borrowRequest.getChildId(),
                borrowRequest.getSignature()
            );
            System.out.println("Emprunt créé avec succès, ID: " + borrowing.getId());
            return new ResponseEntity<>(borrowing, HttpStatus.CREATED);
        } catch (Exception e) {
            System.err.println("Erreur lors de l'emprunt: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PostMapping("/return")
    public ResponseEntity<?> returnBook(@RequestBody ReturnRequest returnRequest) {
        try {
            System.out.println("=== Retour de livre ===");
            System.out.println("Emprunt ID: " + returnRequest.getBorrowingId());
            
            Borrowing borrowing = borrowingService.returnBook(returnRequest.getBorrowingId());
            System.out.println("Retour effectué avec succès");
            return ResponseEntity.ok(borrowing);
        } catch (Exception e) {
            System.err.println("Erreur lors du retour: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}