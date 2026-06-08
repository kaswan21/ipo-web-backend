package com.ipo.ipomanagementplatform.service.impl;

import com.ipo.ipomanagementplatform.dto.CompanyRequestDto;
import com.ipo.ipomanagementplatform.dto.CompanyResponseDto;
import com.ipo.ipomanagementplatform.entity.Company;
import com.ipo.ipomanagementplatform.exception.ResourceNotFoundException;
import com.ipo.ipomanagementplatform.mapper.CompanyMapper;
import com.ipo.ipomanagementplatform.repository.CompanyRepository;
import com.ipo.ipomanagementplatform.service.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    public CompanyServiceImpl(CompanyRepository companyRepository, CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }

    @Override
    public CompanyResponseDto createCompany(CompanyRequestDto requestDto) {
        Company company = companyMapper.toEntity(requestDto);
        Company savedCompany = companyRepository.save(company);
        return companyMapper.toResponseDto(savedCompany);
    }

    @Override
    public CompanyResponseDto getCompanyById(Long id) {
        Company company = findCompanyById(id);
        return companyMapper.toResponseDto(company);
    }

    @Override
    public List<CompanyResponseDto> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toResponseDto)
                .toList();
    }

    @Override
    public CompanyResponseDto updateCompany(Long id, CompanyRequestDto requestDto) {
        Company company = findCompanyById(id);
        company.setName(requestDto.getName());
        company.setDescription(requestDto.getDescription());
        company.setWebsite(requestDto.getWebsite());
        company.setFoundedYear(requestDto.getFoundedYear());
        company.setSector(requestDto.getSector());

        Company updatedCompany = companyRepository.save(company);
        return companyMapper.toResponseDto(updatedCompany);
    }

    @Override
    public void deleteCompany(Long id) {
        Company company = findCompanyById(id);
        companyRepository.delete(company);
    }

    private Company findCompanyById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
    }
}
