package com.ipo.ipomanagementplatform.dto;

import com.ipo.ipomanagementplatform.entity.IpoStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IpoResponseDto {

    private Long id;

    private Long companyId;

    private String companyName;

    private BigDecimal issuePrice;

    private Long totalShares;

    private LocalDate openDate;

    private LocalDate closeDate;

    private IpoStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
