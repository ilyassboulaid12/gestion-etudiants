package com.universite.gestion.exception;

public class EmailDejaUtiliseException extends RuntimeException {

    public EmailDejaUtiliseException() {
        super("Cet email est déjà utilisé");
    }
}
