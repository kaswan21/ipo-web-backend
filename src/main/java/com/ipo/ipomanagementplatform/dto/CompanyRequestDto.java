package com.ipo.ipomanagementplatform.dto;

import com.ipo.ipomanagementplatform.entity.CompanySector;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyRequestDto {

    private String name;

    private String description;

    private String website;

    private Integer foundedYear;

    private CompanySector sector;
}
