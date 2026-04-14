// ChildRepository.java
package com.library.repository;

import com.library.entity.Child;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChildRepository extends JpaRepository<Child, Long> {
    Optional<Child> findByNumeroTG(String numeroTG);
    List<Child> findByClasse(String classe);
}
