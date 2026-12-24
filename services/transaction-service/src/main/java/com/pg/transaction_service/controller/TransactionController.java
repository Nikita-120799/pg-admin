package com.pg.transaction_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pg.transaction_service.dto.TransactionRequestDTO;
import com.pg.transaction_service.dto.TransactionResponseDTO;
import com.pg.transaction_service.dto.TransactionStatusUpdateDTO;
import com.pg.transaction_service.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

	private final TransactionService transactionService;

	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}

	@GetMapping
	public ResponseEntity<List<TransactionResponseDTO>> getAllTransactions() {
		List<TransactionResponseDTO> transactions = transactionService.getAllTransactions();
		return ResponseEntity.status(HttpStatus.OK).body(transactions);
	}

	@GetMapping("/{id}")
	public ResponseEntity<TransactionResponseDTO> getTransactionById(@PathVariable Long id) {
		TransactionResponseDTO transaction = transactionService.getTransactionById(id);
		return ResponseEntity.status(HttpStatus.OK).body(transaction);
	}

	@PostMapping
	public ResponseEntity<TransactionResponseDTO> createTransaction(@Valid @RequestBody TransactionRequestDTO requestDTO) {
		TransactionResponseDTO createdTxn =  transactionService.createTransaction(requestDTO);
		return  ResponseEntity.status(HttpStatus.CREATED).body(createdTxn);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		transactionService.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<TransactionResponseDTO> updateTransactionStatus(@PathVariable Long id, @Valid @RequestBody TransactionStatusUpdateDTO transactionStatusUpdateDTO)
	{
	TransactionResponseDTO updatedTransaction = transactionService.updateTransactionStatus(id, transactionStatusUpdateDTO);
	return  ResponseEntity.status(HttpStatus.OK).body(updatedTransaction);
	}
}
