package com.ipo.ipomanagementplatform.mapper;

import com.ipo.ipomanagementplatform.dto.CompanyRequestDto;
import com.ipo.ipomanagementplatform.dto.CompanyResponseDto;
import com.ipo.ipomanagementplatform.entity.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public Company toEntity(CompanyRequestDto dto) {
        Company company = new Company();
        company.setName(dto.getName());
        company.setDescription(dto.getDescription());
        company.setWebsite(dto.getWebsite());
        company.setFoundedYear(dto.getFoundedYear());
        company.setSector(dto.getSector());
        return company;
    }

    public CompanyResponseDto toResponseDto(Company company) {
        CompanyResponseDto dto = new CompanyResponseDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setDescription(company.getDescription());
        dto.setWebsite(company.getWebsite());
        dto.setFoundedYear(company.getFoundedYear());
        dto.setSector(company.getSector());
        dto.setCreatedAt(company.getCreatedAt());
        dto.setUpdatedAt(company.getUpdatedAt());
        return dto;
    }
}
