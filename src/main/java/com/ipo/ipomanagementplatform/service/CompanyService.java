package com.ipo.ipomanagementplatform.service;

import com.ipo.ipomanagementplatform.dto.CompanyRequestDto;
import com.ipo.ipomanagementplatform.dto.CompanyResponseDto;

import java.util.List;

public interface CompanyService {

    CompanyResponseDto createCompany(CompanyRequestDto requestDto);

    CompanyResponseDto getCompanyById(Long id);

    List<CompanyResponseDto> getAllCompanies();

    CompanyResponseDto updateCompany(Long id, CompanyRequestDto requestDto);

    void deleteCompany(Long id);
}
