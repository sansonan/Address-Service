package com.example.addressService.helper;

import com.example.addressService.dto.RowError;
import com.example.addressService.dto.RowResult;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class ImportAccumulator {
    private int totalRows;
    private int inserted;
    private int duplicate;
    private int validationErrors;
    private int parentMissing;
    private int otherErrors;

    private List<RowError> errors = new ArrayList<>();

    public ImportAccumulator accumulate(final RowResult r) {
        this.totalRows++;
        if(r.isInserted()){
            this.inserted++;
        }
        else {
            switch (r.getOutcome()){
                case DUPLICATE : this.duplicate++; break;
                case VALIDATION : this.validationErrors++; break;
                case PARENT_MISSING : this.parentMissing++; break;
                case OTHER : this.otherErrors++; break;

            }
            if (r.getError() != null) {
                errors.add(r.getError());
            }
        }
        return this;
    }
}
