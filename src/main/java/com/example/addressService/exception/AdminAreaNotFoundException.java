package com.example.addressService.exception;

import com.example.addressService.domain.enumeration.Outcome;

public class AdminAreaNotFoundException extends AdminAreaException{

    public AdminAreaNotFoundException(String code) {
        super(Outcome.OTHER, "Admin area not found: " + code);
    }
}
