package com.samart.finance_api.controller;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samart.finance_api.dto.TransactionRequestDTO;
import com.samart.finance_api.dto.TransactionResponseDTO;
import com.samart.finance_api.entity.Category;
import com.samart.finance_api.entity.Transaction;
import com.samart.finance_api.mapper.TransactionMapper;
import com.samart.finance_api.service.CategoryService;
import com.samart.finance_api.service.TransactionService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private final CategoryService categoryService;

    public TransactionController(TransactionService transactionService,
                                 CategoryService categoryService) {
        this.transactionService = transactionService;
        this.categoryService = categoryService;
    }

    //Post
    @PostMapping
    public ResponseEntity<TransactionResponseDTO> create(@RequestBody TransactionRequestDTO request) {

        Category category = categoryService.findByIdDCategory(request.getCategoryId());

        Transaction transaction = new Transaction();
        transaction.setDescription(request.getDescription());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDate(request.getDate());
        transaction.setCategory(category);

        Transaction saved = transactionService.saveTransaction(transaction);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(TransactionMapper.toDTO(saved));
    }

    //GET AL
    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> getAll() {

        List<TransactionResponseDTO> response = transactionService.findAllTransactions()
                .stream()
                .map(TransactionMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
public ResponseEntity<TransactionResponseDTO> update(
        @PathVariable("id") Long id,
        @RequestBody TransactionRequestDTO request){

        Category category = categoryService.findByIdDCategory(request.getCategoryId());

        Transaction transaction = new Transaction();
        transaction.setDescription(request.getDescription());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDate(request.getDate());
        transaction.setCategory(category);

        Transaction updated = transactionService.updateTransaction(id, transaction);

        return ResponseEntity.ok(TransactionMapper.toDTO(updated));
    }

    //  DELETE
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable("id") Long id) {

    transactionService.deleteTransaction(id);

    return ResponseEntity.noContent().build();
}
}