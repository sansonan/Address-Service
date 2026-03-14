package com.example.addressService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UploadSummary {
    private int totalRows;
    private int inserted;
    private int duplicate;
    private int validationErrors;
    private int parentMissing;
    private int otherErrors;
    private List<RowError> errors;

}
