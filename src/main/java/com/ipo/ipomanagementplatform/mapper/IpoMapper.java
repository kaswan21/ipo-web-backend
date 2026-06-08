package com.ipo.ipomanagementplatform.mapper;

import com.ipo.ipomanagementplatform.dto.IpoResponseDto;
import com.ipo.ipomanagementplatform.entity.Ipo;
import org.springframework.stereotype.Component;

@Component
public class IpoMapper {

    public IpoResponseDto toResponseDto(Ipo ipo) {
        IpoResponseDto dto = new IpoResponseDto();
        dto.setId(ipo.getId());
        dto.setCompanyId(ipo.getCompany().getId());
        dto.setCompanyName(ipo.getCompany().getName());
        dto.setIssuePrice(ipo.getIssuePrice());
        dto.setTotalShares(ipo.getTotalShares());
        dto.setOpenDate(ipo.getOpenDate());
        dto.setCloseDate(ipo.getCloseDate());
        dto.setStatus(ipo.getStatus());
        dto.setCreatedAt(ipo.getCreatedAt());
        dto.setUpdatedAt(ipo.getUpdatedAt());
        return dto;
    }
}
