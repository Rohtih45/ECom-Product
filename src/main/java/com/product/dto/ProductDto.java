package com.product.dto;

import java.time.LocalDate;

import com.product.entity.ProductCategory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {

	private Integer product_id;

	private String name;

	private String description;

	private String title;

	private Integer unit_price;
	
	private String image;

	private String active;

	private Integer units_stock;

	private LocalDate date_created;

	private LocalDate last_updated;

	private ProductCategory productcatogery;

}



