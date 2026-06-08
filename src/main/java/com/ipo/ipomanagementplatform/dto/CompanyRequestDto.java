package com.ipo.ipomanagementplatform.dto;

import com.ipo.ipomanagementplatform.entity.CompanySector;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyRequestDto {

    @NotBlank(message = "Company name is required")
    private String name;

    @NotBlank(message = "Company description is required")
    private String description;

    @NotBlank(message = "Company website is required")
    private String website;

    @NotNull(message = "Founded year is required")
    @Min(value = 1800, message = "Founded year must be greater than 1800")
    private Integer foundedYear;

    @NotNull(message = "Company sector is required")
    private CompanySector sector;
}
