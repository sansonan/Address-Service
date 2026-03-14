package com.example.addressService.exception;

import com.example.addressService.domain.enumeration.Outcome;

public class ParentNotFoundException extends AdminAreaException{

    public ParentNotFoundException(String parentCode) {
        super(Outcome.PARENT_MISSING, "Parent not found: "+ parentCode);
    }
}
