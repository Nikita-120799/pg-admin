package com.pg.merchant_service.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pg.merchant_service.client.AuthClient;
import com.pg.merchant_service.dto.MerchantRequestDTO;
import com.pg.merchant_service.dto.MerchantResponseDTO;
import com.pg.merchant_service.service.MerchantService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/merchants")
public class MerchantController {

	private final MerchantService merchantService;
	private final AuthClient authClient;

	public MerchantController(MerchantService merchantService, AuthClient authClient) {
		this.merchantService = merchantService;
		this.authClient = authClient;
	}

	@GetMapping("/auth-test")
	public String test() {
		return authClient.test();
	}

	@PostMapping
	public MerchantResponseDTO createMerchant(@Valid @RequestBody MerchantRequestDTO request) {
		return merchantService.createMerchant(request);
	}

	/*
	 * @GetMapping public List<MerchantResponseDTO> getAllMerchants() { return
	 * merchantService.getAllMerchants(); }
	 */

	@GetMapping
	public Page<MerchantResponseDTO> getAllMerchants(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "asc") String direction) {

		return merchantService.getAllMerchants(page, size, sortBy, direction);
	}

	@GetMapping("/{id}")
	public MerchantResponseDTO getMerchantById(@PathVariable Long id) {
		return merchantService.getMerchantById(id);
	}

	@PutMapping("/{id}")
	public MerchantResponseDTO updateMerchant(@PathVariable Long id, @Valid @RequestBody MerchantRequestDTO request) {
		return merchantService.updateMerchantById(id, request);
	}

	@DeleteMapping("/{id}")
	public void deleteMerchantById(@PathVariable Long id) {
		merchantService.deleteById(id);
	}

	@PutMapping("/{id}/activate")
	public MerchantResponseDTO activateMerchant(@PathVariable Long id) {
		return merchantService.activateMerchantById(id);
	}

	@GetMapping("/email/{email}")
	public MerchantResponseDTO getMerchantByEmail(@PathVariable String email) {
		return merchantService.getMerchantByEmail(email);
	}

	@GetMapping("/merchantCode/{merchantCode}")
	public MerchantResponseDTO getMerchantByMerchantCode(@PathVariable String merchantCode) {
		return merchantService.getMerchantByMerchantCode(merchantCode);
	}

	@PutMapping("/{id}/suspend")
	public MerchantResponseDTO suspendMerchantById(@PathVariable Long id) {
		return merchantService.suspendMerchantById(id);
	}

	@GetMapping("/search/name/{name}")
	public List<MerchantResponseDTO> searchMerchantByName(@PathVariable String name) {
		return merchantService.searchMerchantByName(name);
	}

	@GetMapping("/search/email/{email}")
	public List<MerchantResponseDTO> searchMerchantByEmail(@PathVariable String email) {
		return merchantService.searchMerchantByEmail(email);
	}

}
