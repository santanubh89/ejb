package com.ws.client;

import com.ws.gen.ProductModel;
import com.ws.gen.ProductService;
import com.ws.gen.ProductService_Service;

public class JAXWSClient {

	public static void main(String args[]) {
		ProductService_Service service = new ProductService_Service();
		ProductService port = service.getProductPort();
		ProductModel product = port.getProductByProductCode("Prod61");
		System.out.println("product: " + product);

	}
}
