package com.pg.transaction_service.mapper;

import org.springframework.stereotype.Component;

import com.pg.transaction_service.dto.TransactionRequestDTO;
import com.pg.transaction_service.dto.TransactionResponseDTO;
import com.pg.transaction_service.entity.Transaction;

@Component
public class TransactionMapper {

	public Transaction toEntity(TransactionRequestDTO transactionRequestDTO) {

		Transaction transaction = new Transaction();

		transaction.setMerchantId(transactionRequestDTO.getMerchantId());
		transaction.setAmount(transactionRequestDTO.getAmount());
		transaction.setCurrency(transactionRequestDTO.getCurrency());
		transaction.setPaymentMethod(transactionRequestDTO.getPaymentMethod());

		return transaction;
	}

	// I need to set the parameters from transaction entity to responseDTO to send
	// the response to the client
	public TransactionResponseDTO toResponse(Transaction transaction) {
		TransactionResponseDTO transactionResponseDTO = new TransactionResponseDTO();
		transactionResponseDTO.setId(transaction.getId());
		transactionResponseDTO.setTransactionReference(transaction.getTransactionReference());
		transactionResponseDTO.setMerchantId(transaction.getMerchantId());
		transactionResponseDTO.setAmount(transaction.getAmount());
		transactionResponseDTO.setCurrency(transaction.getCurrency());
		transactionResponseDTO.setStatus(transaction.getStatus());
		transactionResponseDTO.setPaymentMethod(transaction.getPaymentMethod());
		transactionResponseDTO.setCreatedAt(transaction.getCreatedAt());

		return transactionResponseDTO;

	}
}