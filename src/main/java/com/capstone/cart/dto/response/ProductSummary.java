package com.capstone.cart.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductSummary {
	
	private Long id;
	private String productId;
	private String title;
	private String imageUrl;
	private Double currentPrice;
	private boolean available;

}
