package com.example.addressService.exception;


import com.example.addressService.domain.enumeration.Outcome;

public class DuplicateAdminAreaException extends AdminAreaException {

    public DuplicateAdminAreaException(String code) {
        super(Outcome.DUPLICATE, "AdminArea already exists: " + code);
    }

}
