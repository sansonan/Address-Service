package com.example.addressService.dto;

import com.example.addressService.domain.enumeration.AdminLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AdminAreaResponse {
    private String code;
    private AdminLevel level;
    private String parentCode;
    private String nameKh;
    private String nameEn;
    private List<String> path;
    private Instant createdAt;
    private Instant updatedAt;
}
