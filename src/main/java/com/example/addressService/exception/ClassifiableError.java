package com.example.addressService.exception;

import com.example.addressService.domain.enumeration.Outcome;

public interface ClassifiableError  {
    Outcome getOutcome();
}
