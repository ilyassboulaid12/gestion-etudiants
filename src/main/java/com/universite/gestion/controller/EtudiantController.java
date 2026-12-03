package com.universite.gestion.controller;

import com.universite.gestion.exception.EmailDejaUtiliseException;
import com.universite.gestion.exception.EtudiantIntrouvableException;
import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Etudiant> lister() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Etudiant trouver(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new EtudiantIntrouvableException(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Etudiant ajouter(@Valid @RequestBody Etudiant etudiant) {
        if (repository.existsByEmail(etudiant.getEmail())) {
            throw new EmailDejaUtiliseException();
        }
        etudiant.setId(null);
        return repository.save(etudiant);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new EtudiantIntrouvableException(id);
        }
        repository.deleteById(id);
    }
}
