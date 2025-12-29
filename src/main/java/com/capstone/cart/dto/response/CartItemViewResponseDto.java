package com.capstone.cart.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemViewResponseDto {
	
	private Long id;
	private String cartItemId;
	private Long productId;
	private Integer quantity;
	private Double totolPrice;
	
	private ProductSummary productSummary;

}
