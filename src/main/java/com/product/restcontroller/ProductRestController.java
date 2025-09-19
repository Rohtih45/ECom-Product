package com.product.restcontroller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.product.dto.ProductApiDto;
import com.product.dto.ProductCategoryDto;
import com.product.dto.ProductDto;
import com.product.entity.Product;

import com.product.repo.ProductRepository;
import com.product.service.ProductService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/")
@AllArgsConstructor
public class ProductRestController {

	private ProductService productservice;

	private ProductRepository repo;

	private WebClient webclient;

	public List<Product> loadproducts() {

		List<Product> entities = new ArrayList<>();
		for (int id = 1; id <= 20; id++) {
			try {
				ProductApiDto block = webclient.get().uri("/{id}", id).retrieve().bodyToMono(ProductApiDto.class)
						.block();
				Product entity = new Product();
				entity.setTitle(block.getTitle());
				entity.setDescription(block.getDescription());
				entity.setImage(block.getImage());
				entity.setUnit_price(block.getPrice());
				entity.setUnits_stock(block.getRating().getCount());
				entities.add(entity);
			} catch (Exception e) {
				System.out.println("Failed to fetch product id=" + id + " → " + e.getMessage());
			}
		}

		return repo.saveAll(entities);

	}

	@GetMapping("/get-category")
	public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> getProductCategories() {
		ApiResponse<List<ProductCategoryDto>> response = new ApiResponse<>();

		List<ProductCategoryDto> names = productservice.getProductCategoryNames();

		if (!names.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Product Categories Fetched Successfully");
			response.setData(names);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setStatus(500);
			response.setMessage("Product Categories Failed Fetched");
			response.setData(names);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/products-category/{categoryId}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> getProductCategoriesById(@PathVariable Integer categoryId) {
		ApiResponse<List<ProductDto>> response = new ApiResponse<>();

		List<ProductDto> categoryProducts = productservice.getProductsByCategoryId(categoryId);

		if (!categoryProducts.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Products Fetched Successfully");
			response.setData(categoryProducts);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setStatus(500);
			response.setMessage("Products Failed to Fetched");
			response.setData(categoryProducts);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/products/{name}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> getProductByName(@PathVariable String name) {
		ApiResponse<List<ProductDto>> response = new ApiResponse<>();

		List<ProductDto> productsByname = productservice.getProductsByName(name);

		if (!productsByname.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Products Fetched Successfully");
			response.setData(productsByname);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setStatus(500);
			response.setMessage("Products Failed to Fetched");
			response.setData(productsByname);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/product/{productId}")
	public ResponseEntity<ApiResponse<ProductDto>> getProducts(@PathVariable Integer productId) {
		ApiResponse<ProductDto> response = new ApiResponse<>();

		ProductDto names = productservice.getProductById(productId);

		if (!names.equals(null)) {
			response.setStatus(200);
			response.setMessage("Product Fetched Successfully");
			response.setData(names);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setStatus(500);
			response.setMessage("Product Failed Fetched");
			response.setData(names);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	public List<String> loadcategories() {

		List<String> entities = new ArrayList<>();
		for (int id = 1; id <= 20; id++) {
			try {
				ProductApiDto block = webclient.get().uri("/{id}", id).retrieve().bodyToMono(ProductApiDto.class)
						.block();

				entities.add(block.getCategory());
			} catch (Exception e) {
				System.out.println("Failed to fetch product id=" + id + " → " + e.getMessage());
			}
		}

		return entities;

	}

}
