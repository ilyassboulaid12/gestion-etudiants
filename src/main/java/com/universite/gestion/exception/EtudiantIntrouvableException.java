package com.universite.gestion.exception;

public class EtudiantIntrouvableException extends RuntimeException {

    public EtudiantIntrouvableException(Long id) {
        super("Étudiant introuvable : " + id);
    }
}
