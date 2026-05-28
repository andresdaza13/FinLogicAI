package com.samart.finance_api.dto;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.samart.finance_api.entity.TransactionType;

@Data
@Builder
public class TransactionResponseDTO {

    private Long id;
    private String description;
    private TransactionType type;
    private BigDecimal amount;
    private String category;
    private LocalDate date;
}