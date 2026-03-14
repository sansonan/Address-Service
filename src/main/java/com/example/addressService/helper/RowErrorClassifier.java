package com.example.addressService.helper;

import com.example.addressService.domain.enumeration.Outcome;
import com.example.addressService.exception.ClassifiableError;
import jakarta.validation.ConstraintViolationException;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebExchangeBindException;

@Component
public class RowErrorClassifier {

    public String safeMessage(final Throwable ex){
        if(ex == null){
            return  "Unknow Error";
        } else  if(ex.getMessage() != null){
            return ex.getMessage();
        }else {
            return ex.getClass().getSimpleName();
        }
    }

    public Outcome classify(final Throwable ex) {

        if(ex == null){
            return Outcome.OTHER;
        }
        if(ex instanceof ClassifiableError classifiableError){
            return classifiableError.getOutcome();
        }
        if(ex instanceof ConstraintViolationException){
            return Outcome.VALIDATION;
        }
        if (ex instanceof WebExchangeBindException) {
            return Outcome.VALIDATION;
        }

        return Outcome.OTHER;
    }
}
