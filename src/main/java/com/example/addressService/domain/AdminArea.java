package com.example.addressService.domain;

import com.example.addressService.domain.enumeration.AdminLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;
@Document("AdminAreas")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class AdminArea {
    @Id
    private String code;
    private AdminLevel level;
    private String parentCode;
    private String nameKh;
    private String nameEn;
    private List<String> path;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    @Version
    private Long version;


}
