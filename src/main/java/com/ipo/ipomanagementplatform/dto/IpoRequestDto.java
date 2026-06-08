package com.ipo.ipomanagementplatform.dto;

import com.ipo.ipomanagementplatform.entity.IpoStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IpoRequestDto {

    @NotNull
    private Long companyId;

    @NotNull
    private BigDecimal issuePrice;

    @NotNull
    private Long totalShares;

    @NotNull
    private LocalDate openDate;

    @NotNull
    private LocalDate closeDate;

    @NotNull
    private IpoStatus status;
}
