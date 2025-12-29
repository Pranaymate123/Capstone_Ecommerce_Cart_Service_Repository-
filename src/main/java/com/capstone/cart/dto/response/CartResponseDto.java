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
public class CartResponseDto {
	 private Long id;
	 private String cartId;
	 private List<CartItemResponseDto> items;
	 private Double cartTotalAmount;

}
