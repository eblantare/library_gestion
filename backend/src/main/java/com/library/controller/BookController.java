package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class BookController {
    private final BookService bookService;
    
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        System.out.println("=== Récupération de tous les livres ===");
        List<Book> books = bookService.getAllBooks();
        System.out.println("Nombre de livres trouvés: " + books.size());
        books.forEach(book -> System.out.println("  - ID: " + book.getId() + ", Nom: " + book.getNom() + ", Statut: " + book.getStatut()));
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Book>> getAvailableBooks() {
        System.out.println("=== Récupération des livres disponibles ===");
        List<Book> books = bookService.getAvailableBooks();
        System.out.println("Nombre de livres disponibles: " + books.size());
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        System.out.println("=== Récupération du livre ID: " + id);
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
    
    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book) {
        try {
            System.out.println("=== Création d'un livre ===");
            System.out.println("Nom: " + book.getNom());
            System.out.println("Numéro: " + book.getNumero());
            System.out.println("Type: " + book.getType());
            System.out.println("Niveau: " + book.getNiveau());
            Book savedBook = bookService.createBook(book);
            System.out.println("Livre créé avec succès, ID: " + savedBook.getId());
            return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
        } catch (Exception e) {
            System.err.println("Erreur création livre: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book book) {
        try {
            System.out.println("=== Mise à jour du livre ID: " + id);
            Book updatedBook = bookService.updateBook(id, book);
            return ResponseEntity.ok(updatedBook);
        } catch (Exception e) {
            System.err.println("Erreur mise à jour: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        System.out.println("=== Suppression du livre ID: " + id);
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}