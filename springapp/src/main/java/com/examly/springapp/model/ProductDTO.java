package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
	
    private Long productId;
	@NotBlank(message = "Name is required")
	private String name;
	@NotBlank(message = "Description should not be blank")
	private String description;
	@Min(value = 0, message = "Price should not be negative")
	private Double price;
	@Min(value = 0, message="Stock should not be negative")
	private Integer stock;
	@NotBlank(message="Category should not be blank")
	private String category;
	private String photoImage;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private UserDTO user;
}
