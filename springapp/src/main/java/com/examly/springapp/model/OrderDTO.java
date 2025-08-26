package com.examly.springapp.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    
	private Long orderId;
	private UserDTO user;
	List<ProductDTO> product;
	@NotBlank(message = "Address should not be blank")
	private String shippingAddress;
	private Double totalAmount;
	@Min(value = 0, message="Quantity should not be negative")
	private Integer quantity;
	private OrderStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
