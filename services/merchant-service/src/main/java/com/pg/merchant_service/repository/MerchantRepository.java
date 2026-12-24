package com.pg.merchant_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pg.merchant_service.entity.Merchant;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant,Long> {

	boolean existsByEmail(String email);

	Optional<Merchant> findByEmail(String email);

	Optional<Merchant> findByMerchantCode(String merchantCode);

	List<Merchant> findByNameContainingIgnoreCase(String name);

	List<Merchant> findByEmailContainingIgnoreCase(String email);

}
