package com.example.addressService.exception;

import com.example.addressService.domain.enumeration.Outcome;

public class ValidationException extends AdminAreaException{
    public ValidationException(String message) {
        super(Outcome.VALIDATION, message);
    }
}
