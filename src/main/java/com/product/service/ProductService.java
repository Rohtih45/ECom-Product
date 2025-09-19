package com.product.service;

import java.util.List;

import com.product.dto.ProductCategoryDto;
import com.product.dto.ProductDto;

public interface ProductService {
	
	public List<ProductCategoryDto> getProductCategoryNames();
	
	public List<ProductDto> getProductsByCategoryId(Integer categoryId);
	
	public List<ProductDto> getProductsByName(String name);
	
	public ProductDto getProductById(Integer productId);

}
