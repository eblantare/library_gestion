package com.library.controller;

import com.library.entity.Child;
import com.library.service.ChildService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/children")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ChildController {
    private final ChildService childService;
    
    @GetMapping
    public ResponseEntity<List<Child>> getAllChildren() {
        System.out.println("=== Récupération de tous les enfants ===");
        List<Child> children = childService.getAllChildren();
        System.out.println("Nombre d'enfants trouvés: " + children.size());
        children.forEach(child -> System.out.println("  - ID: " + child.getId() + ", Nom: " + child.getNom() + ", Prénom: " + child.getPrenom()));
        return ResponseEntity.ok(children);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Child> getChildById(@PathVariable Long id) {
        System.out.println("=== Récupération de l'enfant ID: " + id);
        Child child = childService.getChildById(id);
        return ResponseEntity.ok(child);
    }
    
    @GetMapping("/classe/{classe}")
    public ResponseEntity<List<Child>> getChildrenByClasse(@PathVariable String classe) {
        System.out.println("=== Récupération des enfants de la classe: " + classe);
        List<Child> children = childService.getChildrenByClasse(classe);
        return ResponseEntity.ok(children);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Child> getChildByNumeroTG(@RequestParam String numeroTG) {
        System.out.println("=== Recherche enfant par numéro TG: " + numeroTG);
        Child child = childService.getChildByNumeroTG(numeroTG);
        return ResponseEntity.ok(child);
    }
    
    @PostMapping
    public ResponseEntity<?> createChild(@RequestBody Child child) {
        try {
            System.out.println("=== Création d'un enfant ===");
            System.out.println("Nom: " + child.getNom());
            System.out.println("Prénom: " + child.getPrenom());
            System.out.println("Numéro TG: " + child.getNumeroTG());
            System.out.println("Classe: " + child.getClasse());
            Child savedChild = childService.createChild(child);
            System.out.println("Enfant créé avec succès, ID: " + savedChild.getId());
            return new ResponseEntity<>(savedChild, HttpStatus.CREATED);
        } catch (Exception e) {
            System.err.println("Erreur création enfant: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateChild(@PathVariable Long id, @RequestBody Child child) {
        try {
            System.out.println("=== Mise à jour de l'enfant ID: " + id);
            Child updatedChild = childService.updateChild(id, child);
            return ResponseEntity.ok(updatedChild);
        } catch (Exception e) {
            System.err.println("Erreur mise à jour: " + e.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChild(@PathVariable Long id) {
        System.out.println("=== Suppression de l'enfant ID: " + id);
        childService.deleteChild(id);
        return ResponseEntity.noContent().build();
    }
}