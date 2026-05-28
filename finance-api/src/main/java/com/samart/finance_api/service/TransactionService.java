package com.samart.finance_api.service;

import java.util.List;

import com.samart.finance_api.entity.Transaction;

public interface TransactionService {

    Transaction saveTransaction(Transaction transaction);
    List<Transaction> findAllTransactions();
    //para eliminar una transaccion se puede usar el metodo deleteById del repository
    void deleteTransaction(Long id);
    //update
    Transaction updateTransaction(Long id, Transaction transaction);



}
