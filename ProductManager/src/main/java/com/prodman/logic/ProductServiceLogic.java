package com.prodman.logic;

import java.util.List;

import javax.ejb.SessionContext;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.w3c.dom.Element;

import com.model.entity.ProductModel;
import com.model.vo.AddProductResponse;
import com.model.vo.PersonData;
import com.model.vo.UpdateAndDeleteProductRequest;
import com.prodman.mdb.JmsTransmitter;
import com.util.hibernate.HibernateUtil;

public class ProductServiceLogic {

	public ProductModel getProductByProductCode(String productCode) {

		Session session = HibernateUtil.getSession();
		Transaction txn = session.beginTransaction();
		ProductModel product = new ProductModel();
		try {
			product = (ProductModel) session.get(ProductModel.class,
					productCode);
		} catch (Exception e) {
		} finally {
			txn.commit();
			HibernateUtil.closeResources(session);
		}
		if (null != product)
			return product;
		else
			throw new RuntimeException("Product Not Found!");
	}

	public AddProductResponse addProduct(ProductModel product) {
		product.setProductCode(null);
		Session session = HibernateUtil.getSession();
		Transaction txn = session.beginTransaction();
		AddProductResponse response = new AddProductResponse();
		List<Object> freeTextList = product.getFreeTexts();
		if(null!=freeTextList){
			for(Object obj : freeTextList){
				 Element elem=(Element)obj;
				    System.out.println(elem.getNodeName() + " : " + elem.getTextContent());
			}
		}
		
		try {
			session.persist(product);
			response.setProductId(product.getProductCode());
			response.setStatusCode(0);
			response.setStatusMessage("Product Added Successfully");
		} catch (Exception e) {
			e.printStackTrace();
			response.setStatusCode(-10);
			response.setStatusMessage("Could not add product");
		} finally {
			txn.commit();
			HibernateUtil.closeResources(session);
		}

		return response;

	}

	public void updateAndDeleteProduct(UpdateAndDeleteProductRequest request) {

		Session session = HibernateUtil.getSession();
		Transaction txn = session.beginTransaction();
		ProductModel product = new ProductModel();
		String productCode = request.getProductCode();
		if (request == null || productCode == null || productCode.isEmpty()) {
			throw new IllegalArgumentException("Enter a valid product code");
		}

		// Update First
		product = (ProductModel) session.get(ProductModel.class, productCode);
		System.out.println("Product Found While Updating: " + product);
		product.setProductName(request.getNewProductName());
		System.out.println("Caught while updating product..");
		txn.commit();
		HibernateUtil.closeResources(session);

		// Then Delete
		session = HibernateUtil.getSession();
		txn = session.beginTransaction();
		product = (ProductModel) session.get(ProductModel.class, productCode);
		System.out.println("Product Found While Deleting: " + product);
		if (request.isThrowException())
			throw new RuntimeException("We won't let you delete");
		session.delete(product);
		System.out.println("Caught while deleting product..");
		txn.commit();
		HibernateUtil.closeResources(session);
	}

	public void sendPersonToJms(PersonData person) {
		try {
			// JmsTransmitter.transmitQueueData(person);
			JmsTransmitter.transmitTopicData(person);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void validateRequest(SessionContext context) {
		System.out.println("Caller Name: "
				+ context.getCallerPrincipal().getName());
	}

}
