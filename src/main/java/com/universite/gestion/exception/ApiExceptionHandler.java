package com.universite.gestion.exception;

import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validation(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().isEmpty()
                ? "Requête invalide"
                : e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity.badRequest().body(Map.of("message", message));
    }

    @ExceptionHandler({EmailDejaUtiliseException.class, DataIntegrityViolationException.class})
    public ResponseEntity<Map<String, String>> conflit() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", "Cet email est déjà utilisé"));
    }

    @ExceptionHandler(EtudiantIntrouvableException.class)
    public ResponseEntity<Map<String, String>> introuvable(EtudiantIntrouvableException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
    }
}
