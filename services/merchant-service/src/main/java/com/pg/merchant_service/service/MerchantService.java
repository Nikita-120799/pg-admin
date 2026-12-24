package com.pg.merchant_service.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.pg.merchant_service.client.AuthClient;
import com.pg.merchant_service.constants.MerchantConstants;
import com.pg.merchant_service.dto.MerchantRequestDTO;
import com.pg.merchant_service.dto.MerchantResponseDTO;
import com.pg.merchant_service.entity.Merchant;
import com.pg.merchant_service.enums.MerchantStatus;
import com.pg.merchant_service.exception.InvalidDirectionException;
import com.pg.merchant_service.exception.InvalidPageNumberException;
import com.pg.merchant_service.exception.InvalidPageSizeException;
import com.pg.merchant_service.exception.InvalidSortFieldException;
import com.pg.merchant_service.exception.MerchantAlreadyActiveException;
import com.pg.merchant_service.exception.MerchantAlreadyExistsException;
import com.pg.merchant_service.exception.MerchantInvalidStatusException;
import com.pg.merchant_service.exception.MerchantNotFoundException;
import com.pg.merchant_service.mapper.MerchantMapper;
import com.pg.merchant_service.repository.MerchantRepository;

@Service
public class MerchantService {

	private final MerchantRepository merchantRepository;

	public MerchantService(MerchantRepository merchantRepository) {
		this.merchantRepository = merchantRepository;
	}


	public List<MerchantResponseDTO> getAllMerchants() {
		List<Merchant> merchants = merchantRepository.findAll();
		return MerchantMapper.toResponseList(merchants);
	}

	public MerchantResponseDTO getMerchantById(Long id) {

		Merchant merchant = merchantRepository.findById(id)
				.orElseThrow(() -> new MerchantNotFoundException("Merchant Not Found " + id));
		/*
		 * try {
		 *  Thread.sleep(7000);
		 *  }catch (InterruptedException e)
		 *  {
		 * Thread.currentThread().interrupt(); throw new RuntimeException(e); }
		 */
		return MerchantMapper.toResponse(merchant);
	}

	public MerchantResponseDTO updateMerchantById(Long id, MerchantRequestDTO request) {
		Merchant existingMerchant = merchantRepository.findById(id)
				.orElseThrow(() -> new MerchantNotFoundException("Merchant not found"));

		existingMerchant.setEmail(request.getEmail());
		existingMerchant.setName(request.getName());

		Merchant updatedMerchant = merchantRepository.save(existingMerchant);

		return MerchantMapper.toResponse(updatedMerchant);

	}

	public MerchantResponseDTO createMerchant(MerchantRequestDTO request) {

		if (merchantRepository.existsByEmail(request.getEmail())) {
			throw new MerchantAlreadyExistsException(
					"Merchant with this mail " + request.getEmail() + " is already exists");
		}

		Merchant merchant = MerchantMapper.toEntity(request);

		Merchant savedMerchant = merchantRepository.save(merchant);
		savedMerchant
				.setMerchantCode(String.format(MerchantConstants.MERCHANT_CODE_PREFIX + "%06d", savedMerchant.getId()));
		savedMerchant = merchantRepository.save(savedMerchant);
		return MerchantMapper.toResponse(savedMerchant);
	}

	public void deleteById(Long id) {
		merchantRepository.deleteById(id);
	}

	public MerchantResponseDTO activateMerchantById(Long id) {
		Merchant merchant = merchantRepository.findById(id).orElseThrow(
				() -> new MerchantNotFoundException("Merchant with id " + id + " does not exist to activate"));

		if (!"ACTIVE".equals(merchant.getStatus())) {
			merchant.setStatus(MerchantStatus.ACTIVE.name());
		} else {
			throw new MerchantAlreadyActiveException("Merchant with id " + id + "is already active");
		}

		Merchant activatedMerchant = merchantRepository.save(merchant);
		return MerchantMapper.toResponse(activatedMerchant);
	}

	public MerchantResponseDTO getMerchantByEmail(String email) {
		Merchant merchant = merchantRepository.findByEmail(email).orElseThrow(
				() -> new MerchantNotFoundException("Merchant with this email id " + email + " does not exists"));
		return MerchantMapper.toResponse(merchant);
	}

	public MerchantResponseDTO getMerchantByMerchantCode(String merchantCode) {
		Merchant merchant = merchantRepository.findByMerchantCode(merchantCode).orElseThrow(
				() -> new MerchantNotFoundException("Merchant with this id " + merchantCode + " does not exists"));

		return MerchantMapper.toResponse(merchant);
	}

	public MerchantResponseDTO suspendMerchantById(Long id) {
		Merchant merchant = merchantRepository.findById(id)
				.orElseThrow(() -> new MerchantNotFoundException("Merchnat not found with this given id: " + id));

		if (!merchant.getStatus().equals(MerchantStatus.ACTIVE.name())) {
			throw new MerchantInvalidStatusException("Only Active merchants can be suspended");
		}
		merchant.setStatus(MerchantStatus.SUSPENDED.name());

		Merchant suspendedMerchant = merchantRepository.save(merchant);

		return MerchantMapper.toResponse(suspendedMerchant);
	}

	public List<MerchantResponseDTO> searchMerchantByName(String name) {
		List<Merchant> merchants = merchantRepository.findByNameContainingIgnoreCase(name);
		return MerchantMapper.toResponseList(merchants);
	}

	public List<MerchantResponseDTO> searchMerchantByEmail(String email) {
		List<Merchant> merchants = merchantRepository.findByEmailContainingIgnoreCase(email);
		return MerchantMapper.toResponseList(merchants);
	}

	public Page<MerchantResponseDTO> getAllMerchants(int page, int size, String sortBy, String direction) {

		List<String> list = Arrays.asList("id", "name", "email", "status", "createdTime", "updatedAt", "merchantCode");

		if (!list.contains(sortBy)) {
			throw new InvalidSortFieldException("Invalid sorting field");
		}

		if (!direction.equalsIgnoreCase("asc") && (!direction.equalsIgnoreCase("desc"))) {
			throw new InvalidDirectionException("Invalid direction exception");
		}
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		if (size < 1 || size > 100) {
			throw new InvalidPageSizeException("Page size must be between 1 and 100");
		}

		if (page < 0) {
			throw new InvalidPageNumberException("Invalid number should not less than 0");
		}

		Pageable pagable = PageRequest.of(page, size, sort);
		Page<Merchant> merchants = merchantRepository.findAll(pagable);
		return merchants.map(MerchantMapper::toResponse);
	}

}
