package com.isil.pe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class PedidoRevisionConflictException extends RuntimeException {
    public PedidoRevisionConflictException(String message) {
        super(message);
    }
}
