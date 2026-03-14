package com.example.addressService.exception;

import com.example.addressService.domain.enumeration.Outcome;

public class ChildrenExistException extends AdminAreaException{
    public ChildrenExistException(String code) {
        super(Outcome.VALIDATION, "Has Children : Cannot delete Area: {} "+ code);
    }
}
