package com.samart.finance_api.dto;


import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.samart.finance_api.entity.TransactionType;

@Data
public class TransactionRequestDTO {

    private String description;
    private TransactionType type;
    private BigDecimal amount;
    private Long categoryId;
    private LocalDate date;
}