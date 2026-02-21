package com.example.addressService.dto;

import com.example.addressService.domain.enumeration.AdminLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminAreaCreateRequest {

    @NotBlank
    @Pattern(regexp = "^\\d{2}(?:\\d{2}){0,3}$", message = "code must be look like 12 or 1203 ,120307")
    private String code;

    @NotNull
    private AdminLevel level;

    private String parentCode;

    @NotBlank
    private String nameKh;

    @NotBlank
    private String nameEn;
}
