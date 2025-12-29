package com.capstone.cart.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//basic response dto after add/update/delete 

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemResponseDto {
	
	private Long id;
	private String cartItemId;
	private Long productId;
	private Double totolPrice;
	private List<CartItemResponseDto> items;
	
}
