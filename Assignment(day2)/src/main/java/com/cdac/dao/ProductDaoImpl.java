package com.cdac.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.cdac.entities.Product;
import com.cdac.utils.HibernateUtils;

public class ProductDaoImpl implements ProductDao {

	@Override
	public String addProduct(Product product) {
		Session session = HibernateUtils.getFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			session.persist(product);
			tx.commit();
			return "product added successfully";
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw e;
		}
	}

}

//		String message = null;
//		return message;