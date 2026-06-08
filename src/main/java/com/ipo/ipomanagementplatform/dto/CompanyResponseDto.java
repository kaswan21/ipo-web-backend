package com.ipo.ipomanagementplatform.dto;

import com.ipo.ipomanagementplatform.entity.CompanySector;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyResponseDto {

    private Long id;

    private String name;

    private String description;

    private String website;

    private Integer foundedYear;

    private CompanySector sector;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
