package com.capstone.cart.entity;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
 
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="carts")
public class Cart {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,unique = true , updatable = false)
	private String cartId;
	
	@Column(nullable = false)
	private Timestamp createdAt;
	
	private Long userId;
	
	@OneToMany(mappedBy = "cart" , cascade = CascadeType.ALL , fetch = FetchType.EAGER ,
			orphanRemoval = true)
	private List<CartItem> cartItems=new ArrayList<>();
}
 