package com.ipo.ipomanagementplatform.service;

import com.ipo.ipomanagementplatform.dto.IpoRequestDto;
import com.ipo.ipomanagementplatform.dto.IpoResponseDto;
import com.ipo.ipomanagementplatform.entity.IpoStatus;

import java.util.List;

public interface IpoService {

    IpoResponseDto createIpo(IpoRequestDto requestDto);

    IpoResponseDto getIpoById(Long id);

    List<IpoResponseDto> getAllIpos();

    List<IpoResponseDto> getIposByStatus(IpoStatus status);

    List<IpoResponseDto> getIposByCompanyId(Long companyId);

    IpoResponseDto updateIpo(Long id, IpoRequestDto requestDto);

    void deleteIpo(Long id);
}
