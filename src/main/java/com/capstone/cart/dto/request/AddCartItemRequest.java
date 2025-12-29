package com.capstone.cart.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddCartItemRequest {
	
	@NotBlank(message = "Product Id Cannot be empty")
	private Long productId;
	
	@Positive(message = "Quantity of the produc must be greater than zero")
	private Integer quantity;

}
