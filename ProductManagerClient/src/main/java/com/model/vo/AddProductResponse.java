package com.model.vo;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class AddProductResponse extends ResponseStatus {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String productId;

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String toString() {
		return "AddProductResponse [productId=" + productId + "]";
	}

	public AddProductResponse(String statusMessage, int statusCode,
			String productId) {
		super(statusMessage, statusCode);
		this.productId = productId;
	}

	public AddProductResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AddProductResponse(String statusMessage, int statusCode) {
		super(statusMessage, statusCode);
		// TODO Auto-generated constructor stub
	}
	

	
}
