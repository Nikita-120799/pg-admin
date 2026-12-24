package com.pg.transaction_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pg.transaction_service.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction,Long>{

	boolean existsByTransactionReference(String transactionReference) ;
}
