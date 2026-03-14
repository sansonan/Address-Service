package com.example.addressService.dto;

import com.example.addressService.domain.enumeration.Outcome;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RowResult {
    private Outcome outcome;
    private RowError Error;

    public static RowResult inserted(){
        return new RowResult(Outcome.INSERTED, null);
    }
    public static RowResult error(final Outcome outcome, final RowError error)
    {
        return new RowResult(outcome, error);
    }

    public boolean isInserted(){
        return this.outcome == Outcome.INSERTED;
    }
}
