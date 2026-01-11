package com.gametracker.gametracker.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String entity, Long id) {
        super("Entity: " + entity + " with id: " + id +  " not found.");
    }
}
