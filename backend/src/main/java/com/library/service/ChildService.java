// ChildService.java
package com.library.service;

import com.library.entity.Child;
import com.library.repository.ChildRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChildService {
    private final ChildRepository childRepository;
    
    @Transactional
    public Child createChild(Child child) {
        return childRepository.save(child);
    }
    
    public List<Child> getAllChildren() {
        return childRepository.findAll();
    }
    
    public Child getChildById(Long id) {
        return childRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Enfant non trouvé"));
    }
    
    public Child getChildByNumeroTG(String numeroTG) {
        return childRepository.findByNumeroTG(numeroTG)
            .orElseThrow(() -> new RuntimeException("Enfant non trouvé avec ce numéro TG"));
    }
    
    public List<Child> getChildrenByClasse(String classe) {
        return childRepository.findByClasse(classe);
    }
    
    @Transactional
    public Child updateChild(Long id, Child childDetails) {
        Child child = getChildById(id);
        child.setNom(childDetails.getNom());
        child.setPrenom(childDetails.getPrenom());
        child.setNumeroTG(childDetails.getNumeroTG());
        child.setClasse(childDetails.getClasse());
        return childRepository.save(child);
    }
    
    @Transactional
    public void deleteChild(Long id) {
        childRepository.deleteById(id);
    }
}
