// BookRepository.java
package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByNumero(String numero);
    
    @Query("SELECT b FROM Book b WHERE b.type = :type")
    List<Book> findByType(String type);
    
    List<Book> findByNiveau(String niveau);
}