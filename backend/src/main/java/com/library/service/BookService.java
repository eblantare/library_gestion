package com.library.service;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    
    @Transactional
    public Book createBook(Book book) {
        System.out.println("Service: Sauvegarde du livre " + book.getNom());
        return bookRepository.save(book);
    }
    
    public List<Book> getAllBooks() {
        System.out.println("Service: Récupération de tous les livres");
        return bookRepository.findAll();
    }
    
    public List<Book> getAvailableBooks() {
        return bookRepository.findAll().stream()
            .filter(book -> "DISPONIBLE".equals(book.getStatut()))
            .toList();
    }
    
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Livre non trouvé"));
    }
    
    @Transactional
    public Book updateBook(Long id, Book bookDetails) {
        Book book = getBookById(id);
        book.setNumero(bookDetails.getNumero());
        book.setNom(bookDetails.getNom());
        book.setType(bookDetails.getType());
        book.setNiveau(bookDetails.getNiveau());
        return bookRepository.save(book);
    }
    
    @Transactional
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}