package com.example.addressService.validator;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.domain.enumeration.AdminLevel;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;


@Component
public class AdminAreaValidator {

    private static final Pattern CODE_PATTERN = Pattern.compile("^[0-9]{2}(?:-[0-9]{2}){0,3}$");

    public void validateAdminArea(AdminArea request) {

        if (request == null) {
            throw new IllegalArgumentException("Request must not be null");
        }

        if (request.getLevel() == null) {
            throw new IllegalArgumentException("Level must not be null");
        }

        if (request.getCode() == null || request.getCode().isBlank()) {
            throw new IllegalArgumentException("Code must not be blank");
        }

        if (!CODE_PATTERN.matcher(request.getCode()).matches()) {
            throw new IllegalArgumentException(
                    "Code must match: 12 or 12-03 or 12-03-09 or 12-03-09-02"
            );
        }

        // 1️⃣ Validate depth matches level
        final int depth = request.getCode().split("-").length;
        final int expectedDepth = request.getLevel().depth();

        if (depth != expectedDepth) {
            throw new IllegalArgumentException(
                    "Level does not match code depth. Expected depth: " + expectedDepth
            );
        }

        // 2️⃣ Province logic
        if (request.getLevel() == AdminLevel.PROVINCE) {

            if (request.getParentCode() != null) {
                throw new IllegalArgumentException("Province must not have parent");
            }

        } else {

            // 3️⃣ Non-province must have parent
            if (request.getParentCode() == null || request.getParentCode().isBlank()) {
                throw new IllegalArgumentException(
                        request.getLevel() + " must have parent code"
                );
            }

            // 4️⃣ Parent format validation
            if (!CODE_PATTERN.matcher(request.getParentCode()).matches()) {
                throw new IllegalArgumentException("Invalid parent code format");
            }

            // 5️⃣ Parent depth must be exactly one level above
            int parentDepth = request.getParentCode().split("-").length;
            if (parentDepth != expectedDepth - 1) {
                throw new IllegalArgumentException(
                        "Parent level mismatch. Expected parent depth: " + (expectedDepth - 1)
                );
            }

            // 6️⃣ Code must start with parentCode
            if (!request.getCode().startsWith(request.getParentCode() + "-")) {
                throw new IllegalArgumentException(
                        "Code must start with parent code"
                );
            }
        }
    }
}

