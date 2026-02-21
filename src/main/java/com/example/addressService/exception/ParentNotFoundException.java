package com.example.addressService.exception;

public class ParentNotFoundException extends AdminAreaException{

    public ParentNotFoundException(String parentCode) {
        super("Parent not found: "+ parentCode);
    }
}
