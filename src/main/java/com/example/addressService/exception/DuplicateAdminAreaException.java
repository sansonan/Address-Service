package com.example.addressService.exception;


public class DuplicateAdminAreaException extends AdminAreaException {

    public DuplicateAdminAreaException(String code) {
        super("AdminArea already exists: " + code);
    }

}
