package com.product.service.impl;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.product.dto.ProductCategoryDto;
import com.product.dto.ProductDto;
import com.product.entity.Product;
import com.product.entity.ProductCategory;
import com.product.repo.ProductCategoryRepository;
import com.product.repo.ProductRepository;
import com.product.service.ProductService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

	private ProductRepository productrepo;

	private ProductCategoryRepository productcategoryrepo;

	private ModelMapper modelmapper;

	@Override
	public List<ProductCategoryDto> getProductCategoryNames() {

		return productcategoryrepo.findAll().stream()
				.map(productcatedory -> modelmapper.map(productcatedory, ProductCategoryDto.class)).toList();
	}

	@Override
	public List<ProductDto> getProductsByCategoryId(Integer categoryId) {

		Optional<ProductCategory> OptProductCategory = productcategoryrepo.findById(categoryId);
		ProductCategory productCategory = null;
		if (OptProductCategory.isPresent()) {
			productCategory = OptProductCategory.get();
		}

		Product entity = new Product();
		entity.setProductcatogery(productCategory);

		return productrepo.findAll(Example.of(entity)).stream()
				.map(product -> modelmapper.map(product, ProductDto.class)).toList();

	}

	@Override
	public List<ProductDto> getProductsByName(String name) {
		// TODO Auto-generated method stub
		return productrepo.findByNameContainingIgnoreCase(name).stream().map(product -> modelmapper.map(product, ProductDto.class))
				.toList();
	}

	@Override
	public ProductDto getProductById(Integer productId) {
		// TODO Auto-generated method stub

		return productrepo.findById(productId).map(product -> modelmapper.map(product, ProductDto.class)).orElse(null);
	}

}
