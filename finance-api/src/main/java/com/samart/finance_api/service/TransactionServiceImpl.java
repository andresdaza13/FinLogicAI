package com.samart.finance_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.samart.finance_api.entity.Transaction;
import com.samart.finance_api.repository.TransactionRespository;

@Service
public class TransactionServiceImpl implements TransactionService {
   private final TransactionRespository transactionRepository;

    public TransactionServiceImpl(TransactionRespository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction saveTransaction(Transaction transaction) {
       
        //validacion 
        if(transaction.getAmount() == null || transaction.getAmount().doubleValue() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (transaction.getType()==null) {
            throw new IllegalArgumentException("Type is required");
        }
        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> findAllTransactions() {
       
        return transactionRepository.findAll();
     
    }

    @Override
    public void deleteTransaction(Long id) {
        if(!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction not found");
        }
        transactionRepository.deleteById(id);
    }

 @Override
public Transaction updateTransaction(Long id, Transaction transaction) {

    Transaction existing = transactionRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Transaction not found"));

    existing.setDescription(transaction.getDescription());
    existing.setAmount(transaction.getAmount());
    existing.setType(transaction.getType());
    existing.setDate(transaction.getDate());
    existing.setCategory(transaction.getCategory());

    return transactionRepository.save(existing);
}



}
