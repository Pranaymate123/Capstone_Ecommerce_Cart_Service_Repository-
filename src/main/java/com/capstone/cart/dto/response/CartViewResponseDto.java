package com.capstone.cart.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartViewResponseDto {

	private Long id;
	private String cartItemId;
	private Long productId;
	private Double totolPrice;
	private List<CartItemViewResponseDto> items;
}
