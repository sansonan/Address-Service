package com.example.addressService.exception;

public class AdminAreaNotFoundException extends AdminAreaException{

    public AdminAreaNotFoundException(String code) {
        super("Admin area not found: " + code);
    }
}
