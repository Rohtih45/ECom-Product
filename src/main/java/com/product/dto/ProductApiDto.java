package com.product.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductApiDto {

	private Integer id;

	private String title;

	private Float price;

	private String description;

	private String category;

	private String image;

	private ProductRatingDto rating;

}
