package com.product.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
	
	@Bean
	public WebClient getProductUrl(WebClient.Builder builder) {
		return builder.baseUrl("https://fakestoreapi.com/products").build();
	}

}
