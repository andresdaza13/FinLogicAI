package com.samart.finance_api.mapper;

import com.samart.finance_api.dto.TransactionResponseDTO;
import com.samart.finance_api.entity.Transaction;

public class TransactionMapper {

    public static TransactionResponseDTO toDTO(Transaction transaction) {
        return TransactionResponseDTO.builder()
                .id(transaction.getId())
                .description(transaction.getDescription())
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .category(transaction.getCategory().getName())
                .date(transaction.getDate())
                .build();
    }
}