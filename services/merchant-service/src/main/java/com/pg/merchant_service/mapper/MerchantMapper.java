package com.pg.merchant_service.mapper;

import java.util.List;

import com.pg.merchant_service.dto.MerchantRequestDTO;
import com.pg.merchant_service.dto.MerchantResponseDTO;
import com.pg.merchant_service.entity.Merchant;
import com.pg.merchant_service.enums.MerchantStatus;

//Mapper ka single responsibility hai:
//Entity ko DTO mein aur DTO ko Entity mein convert karna.

/*We use a Mapper class to convert Entity objects into DTO objects and DTO objects into Entity objects.
It avoids duplicate mapping code and keeps the service layer clean.*/
public class MerchantMapper {

	private MerchantMapper() {
	}


	public static Merchant toEntity(MerchantRequestDTO request) {

		Merchant merchant = new Merchant();

		merchant.setName(request.getName());
		merchant.setEmail(request.getEmail());
		merchant.setStatus(MerchantStatus.PENDING.name());

		return merchant;
	}

	public static MerchantResponseDTO toResponse(Merchant merchant) {
		return new MerchantResponseDTO(merchant.getId(), merchant.getName(),
									   merchant.getEmail(), merchant.getStatus(),
									   merchant.getMerchantCode());
	}

	public static List<MerchantResponseDTO> toResponseList(List<Merchant> merchants) {
	// map converts the 'Merchant Entity' to 'MerchantResponseDTO' and toList() return the converted entity
		return merchants.stream().map(MerchantMapper::toResponse).toList();
	}

}
