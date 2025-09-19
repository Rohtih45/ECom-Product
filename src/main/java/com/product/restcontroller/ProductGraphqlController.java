package com.product.restcontroller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;

import org.springframework.stereotype.Controller;

import com.product.dto.ProductCategoryDto;
import com.product.dto.ProductDto;

import com.product.service.ProductService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class ProductGraphqlController {

	private ProductService productservice;

	@QueryMapping
	public List<ProductCategoryDto> getProductCategories() {

		return productservice.getProductCategoryNames();

	}

	@QueryMapping
	public List<ProductDto> getProductCategoriesById(@Argument Integer categoryId) {

		return productservice.getProductsByCategoryId(categoryId);

	}

	@QueryMapping
	public List<ProductDto> getProductByName(@Argument String name) {

		return productservice.getProductsByName(name);

	}

	@QueryMapping
	public ProductDto getProducts(@Argument Integer productId) {

		return productservice.getProductById(productId);

	}
}
