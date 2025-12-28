package com.electronicStore.dtos;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {

	private String productId;
	@NotBlank(message = "name is required!!!")
	private String name;
	@NotBlank(message = "name is required!!!")
	private String description;
	private int price;
	private int disscountedPrice;
	private String quantity;
	private boolean inStock;
	private Date addedDate;
	private Date lastUpdate;
	private String productImage;
	private CategoryDto categories;
}
