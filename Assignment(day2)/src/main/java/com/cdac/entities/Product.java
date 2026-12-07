package com.cdac.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "Ecommerce")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_id")
	private Long productId;
	@Column(name = "product_name", unique = true, nullable = false, length = 50)
	private String name;
	@Column(name = "product_description", nullable = false, length = 300)
	private String productDescription;
	@Column(name = "manufacture_date", nullable = false)
	private LocalDate manufactureDate;
	@Column(name = "product_price", nullable = false)
	private double productPrice;
	@Column(name = "product_qty", nullable = false)
	private Integer productQty;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Category category;
	@UpdateTimestamp
	@Column(name = "last_updated")
	private LocalDateTime lastUpdated;
	@CreationTimestamp
	@Column(name = "created_on", nullable = false, updatable = false)
	private LocalDate createdOn;

	public Product(String name, String productDescription, LocalDate manufactureDate, double productPrice,
			Integer productQty, Category category) {
		super();
		this.name = name;
		this.productDescription = productDescription;
		this.manufactureDate = manufactureDate;
		this.productPrice = productPrice;
		this.productQty = productQty;
		this.category = category;
	}
}