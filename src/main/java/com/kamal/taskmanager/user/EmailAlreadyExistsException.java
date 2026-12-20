package com.kamal.taskmanager.user;

import jakarta.validation.constraints.Email;

public class EmailAlreadyExistsException extends RuntimeException{
    public EmailAlreadyExistsException(String email) {
        super("Email already exists: " + email);
    }
}

// Why: as with TaskNotFoundException, a named exception makes the failure explicit and lets one handler turn it into a status code.