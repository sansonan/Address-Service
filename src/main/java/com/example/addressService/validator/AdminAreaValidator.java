package com.example.addressService.validator;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.domain.enumeration.AdminLevel;
import com.example.addressService.exception.ParentNotFoundException;
import com.example.addressService.exception.ValidationException;
import org.springframework.stereotype.Component;
import java.util.regex.Pattern;

@Component
public class AdminAreaValidator {

    private static final Pattern CODE_PATTERN = Pattern.compile("^\\d{2}(?:\\d{2}){0,3}$");

    public void validateAdminArea(AdminArea request) {

        if (request == null) {
            throw new ValidationException("Request must not be null");
        }

        if (request.getLevel() == null) {
            throw new ValidationException("Level must not be null");
        }

        if (request.getCode() == null || request.getCode().isBlank()) {
            throw new ValidationException("Code must not be blank");
        }

        if (!CODE_PATTERN.matcher(request.getCode()).matches()) {
            throw new ValidationException(
                    "Code must match: 12 or 1203 or 120309 or 12030902"
            );
        }
        // code
        final String code = request.getCode().trim();
        System.out.println("code: " + code);
        final int depth = code.length()/2;
        final int expectedDepth = request.getLevel().depth();
        if (depth != expectedDepth) {
            throw new ValidationException(
                    "Level does not match code depth. Expected depth: " + expectedDepth
            );
        }

        // 2️⃣ Province logic
        if (request.getLevel() == AdminLevel.PROVINCE) {

            if (request.getParentCode() != null) {
                throw new ValidationException("Province must not have parent");
            }

        } else {
            String parentCode = request.getParentCode();

            // 3️⃣ Non-province must have parent
            if (parentCode == null || parentCode.isBlank()) {
                throw new ParentNotFoundException(
                        request.getLevel() + " must have parent code"
                );
            }

            // 4️⃣ Parent format validation
            if (!CODE_PATTERN.matcher(parentCode).matches()) {
                throw new ParentNotFoundException("Invalid parent code format");
            }

            // 6️⃣ Code must start with parentCode
            if (!request.getCode().startsWith(parentCode)) {
                throw new ParentNotFoundException(
                        "Code must start with parent code"
                );
            }
        }
    }
}

