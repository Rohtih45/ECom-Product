package com.product.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Setter
@Getter
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer product_id;

	private String name;

	@Column(length = 2000) 
	private String description;

	private String title;

	private Float unit_price;

	private String image;

	private String active;

	private Integer units_stock;
	@CreationTimestamp
	private LocalDate date_created;

	@UpdateTimestamp
	private LocalDate last_updated;

	@ManyToOne
	@JoinColumn(name = "category_id")
	private ProductCategory productcatogery;

}
