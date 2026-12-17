package com.isil.pe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class RevisionBadRequestException extends RuntimeException {
    public RevisionBadRequestException(String message) {
        super(message);
    }
}
