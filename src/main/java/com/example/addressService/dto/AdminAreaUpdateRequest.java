package com.example.addressService.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminAreaUpdateRequest {

    @NotBlank
    private String nameKh;

    @NotBlank
    private String nameEn;
}
