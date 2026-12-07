package com.cdac.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import com.cdac.entities.Category;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.cdac.entities.Product;
import com.cdac.utils.HibernateUtils;

class TestProductDao {

	private static SessionFactory sf;
	private ProductDao dao;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		sf = HibernateUtils.getFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		sf.close();
	}

	@BeforeEach
	void setUp() throws Exception {
		dao = new ProductDaoImpl();
	}

	@Test
	void testAddProduct() {

	    Product p = new Product(
	        "Laptop",
	        "Dell Inspiron Laptop",
	        LocalDate.of(2026, 7, 12),
	        500.0,
	        5,
	        Category.STATIONARY
	    );

	    String result = dao.addProduct(p);

	    System.out.println(result);
	}

}
