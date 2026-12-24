package com.pg.transaction_service.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.pg.transaction_service.client.MerchantClient;
import com.pg.transaction_service.dto.TransactionMerchantResponseDTO;
import com.pg.transaction_service.dto.TransactionRequestDTO;
import com.pg.transaction_service.dto.TransactionResponseDTO;
import com.pg.transaction_service.dto.TransactionStatusUpdateDTO;
import com.pg.transaction_service.entity.Transaction;
import com.pg.transaction_service.enums.TransactionStatus;
import com.pg.transaction_service.exception.InvalidTransactionStatusException;
import com.pg.transaction_service.exception.MerchantNotActiveException;
import com.pg.transaction_service.exception.MerchantServiceTimeoutException;
import com.pg.transaction_service.exception.MerchantServiceUnavailableException;
import com.pg.transaction_service.exception.ResourceNotFoundException;
import com.pg.transaction_service.mapper.TransactionMapper;
import com.pg.transaction_service.repository.TransactionRepository;

import feign.FeignException;
import feign.RetryableException;

@Service
public class TransactionService {

	private final TransactionRepository transactionRepository;

	private final TransactionMapper transactionMapper;

	private final MerchantClient merchantClient;

	public TransactionService(TransactionRepository transactionRepository, TransactionMapper transactionMapper,
			MerchantClient merchantClient) {
		this.transactionRepository = transactionRepository;
		this.transactionMapper = transactionMapper;
		this.merchantClient = merchantClient;
	}


	/*- Purpose of try -catch block = Feign normally 404 response par null return nahi karta. Woh FeignException.NotFound throw karta hai.
	  - Agar merchantStatus null hua bhi, toh merchantStatus.getId() call karne se NullPointerException aayega.*/

	public TransactionResponseDTO createTransaction(TransactionRequestDTO transactionRequestDTO) {

		TransactionMerchantResponseDTO merchantStatus;

		try {
			merchantStatus = merchantClient.getMerchantById(transactionRequestDTO.getMerchantId());
		} catch (FeignException.NotFound ex) {
			throw new ResourceNotFoundException(
					"Merchant not found with this id: " + transactionRequestDTO.getMerchantId());
		} catch (FeignException.ServiceUnavailable ex) {
			throw new MerchantServiceUnavailableException("Merchant Service is not available. Please try again later");

		}	catch (RetryableException ex) {
		    throw new MerchantServiceTimeoutException( "Merchant Service response timed out. Please try again later");
		}

		if (!"ACTIVE".equals(merchantStatus.getStatus())) {
			throw new MerchantNotActiveException("Transactions can only be created for active merchants");
		}

		String uuid = UUID.randomUUID().toString();

		Transaction transaction = transactionMapper.toEntity(transactionRequestDTO);
		transaction.setStatus(TransactionStatus.INITIATED);
		transaction.setTransactionReference(uuid);

		Transaction savedTransaction = transactionRepository.save(transaction);
		return transactionMapper.toResponse(savedTransaction);
	}

	public List<TransactionResponseDTO> getAllTransactions() {
		List<Transaction> list = transactionRepository.findAll();
		return list.stream().map(transactionMapper::toResponse).toList();
	}

	public TransactionResponseDTO getTransactionById(Long id) {
		Transaction transaction = transactionRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Transaction not found with this id - " + id));
		return transactionMapper.toResponse(transaction);
	}

	public TransactionResponseDTO updateTransactionStatus(Long id,
			TransactionStatusUpdateDTO transactionStatusUpdateDTO) {
		Transaction transaction = transactionRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Transaction not found with this id - " + id));
		TransactionStatus currentStatus = transaction.getStatus();
		TransactionStatus newStatus = transactionStatusUpdateDTO.getStatus();

		if (currentStatus.equals(TransactionStatus.SUCCESS) || currentStatus.equals(TransactionStatus.FAILED)) {
			throw new InvalidTransactionStatusException("Final transaction status cannot be changed");
		}

		if (currentStatus.equals(TransactionStatus.INITIATED) && newStatus.equals(TransactionStatus.INITIATED)) {
			throw new InvalidTransactionStatusException("Can not initiate transaction twice");
		}

		if ((currentStatus.equals(TransactionStatus.PROCESSING) && newStatus.equals(TransactionStatus.INITIATED))
				|| (currentStatus.equals(TransactionStatus.PROCESSING)
						&& newStatus.equals(TransactionStatus.PROCESSING))) {

			throw new InvalidTransactionStatusException("Invalid status transition from PROCESSING to " + newStatus);
		}

		transaction.setStatus(newStatus);
		Transaction savedTransaction = transactionRepository.save(transaction);
		return transactionMapper.toResponse(savedTransaction);

	}

	public void deleteById(Long id) {
		getTransactionById(id);
		transactionRepository.deleteById(id);
	}
}
