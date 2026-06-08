package com.ipo.ipomanagementplatform.service.impl;

import com.ipo.ipomanagementplatform.dto.IpoRequestDto;
import com.ipo.ipomanagementplatform.dto.IpoResponseDto;
import com.ipo.ipomanagementplatform.entity.Company;
import com.ipo.ipomanagementplatform.entity.Ipo;
import com.ipo.ipomanagementplatform.entity.IpoStatus;
import com.ipo.ipomanagementplatform.exception.ResourceNotFoundException;
import com.ipo.ipomanagementplatform.mapper.IpoMapper;
import com.ipo.ipomanagementplatform.repository.CompanyRepository;
import com.ipo.ipomanagementplatform.repository.IpoRepository;
import com.ipo.ipomanagementplatform.service.IpoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IpoServiceImpl implements IpoService {

    private final IpoRepository ipoRepository;
    private final CompanyRepository companyRepository;
    private final IpoMapper ipoMapper;

    public IpoServiceImpl(
            IpoRepository ipoRepository,
            CompanyRepository companyRepository,
            IpoMapper ipoMapper
    ) {
        this.ipoRepository = ipoRepository;
        this.companyRepository = companyRepository;
        this.ipoMapper = ipoMapper;
    }

    @Override
    public IpoResponseDto createIpo(IpoRequestDto requestDto) {
        Company company = findCompanyById(requestDto.getCompanyId());

        Ipo ipo = new Ipo();
        ipo.setCompany(company);
        ipo.setIssuePrice(requestDto.getIssuePrice());
        ipo.setTotalShares(requestDto.getTotalShares());
        ipo.setOpenDate(requestDto.getOpenDate());
        ipo.setCloseDate(requestDto.getCloseDate());
        ipo.setStatus(requestDto.getStatus());

        Ipo savedIpo = ipoRepository.save(ipo);
        return ipoMapper.toResponseDto(savedIpo);
    }

    @Override
    public IpoResponseDto getIpoById(Long id) {
        Ipo ipo = findIpoById(id);
        return ipoMapper.toResponseDto(ipo);
    }

    @Override
    public List<IpoResponseDto> getAllIpos() {
        return ipoRepository.findAll()
                .stream()
                .map(ipoMapper::toResponseDto)
                .toList();
    }

    @Override
    public List<IpoResponseDto> getIposByStatus(IpoStatus status) {
        return ipoRepository.findByStatus(status)
                .stream()
                .map(ipoMapper::toResponseDto)
                .toList();
    }

    @Override
    public List<IpoResponseDto> getIposByCompanyId(Long companyId) {
        return ipoRepository.findByCompanyId(companyId)
                .stream()
                .map(ipoMapper::toResponseDto)
                .toList();
    }

    @Override
    public IpoResponseDto updateIpo(Long id, IpoRequestDto requestDto) {
        Ipo ipo = findIpoById(id);
        Company company = findCompanyById(requestDto.getCompanyId());

        ipo.setCompany(company);
        ipo.setIssuePrice(requestDto.getIssuePrice());
        ipo.setTotalShares(requestDto.getTotalShares());
        ipo.setOpenDate(requestDto.getOpenDate());
        ipo.setCloseDate(requestDto.getCloseDate());
        ipo.setStatus(requestDto.getStatus());

        Ipo updatedIpo = ipoRepository.save(ipo);
        return ipoMapper.toResponseDto(updatedIpo);
    }

    @Override
    public void deleteIpo(Long id) {
        Ipo ipo = findIpoById(id);
        ipoRepository.delete(ipo);
    }

    private Ipo findIpoById(Long id) {
        return ipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("IPO not found with id: " + id));
    }

    private Company findCompanyById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
    }
}
