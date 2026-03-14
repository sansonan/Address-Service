package com.example.addressService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RowError {
    private int line;
    private String code;
    private String message;
}
