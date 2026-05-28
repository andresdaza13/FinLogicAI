package com.samart.finance_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samart.finance_api.entity.Transaction;

import java.time.LocalDate;
import java.util.List;





public interface TransactionRespository extends JpaRepository<Transaction, Long> {

    List<Transaction>  findByDateBetween(LocalDate start, LocalDate end,com.samart.finance_api.entity.TransactionType type);
    List<Transaction> findByType(com.samart.finance_api.entity.TransactionType type);
    List<Transaction> findByCategoryId(Long categoryId);

    
}
