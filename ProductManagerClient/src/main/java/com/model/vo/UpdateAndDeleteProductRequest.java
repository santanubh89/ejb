package com.model.vo;

import java.io.Serializable;

public class UpdateAndDeleteProductRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String productCode;
	private String newProductName;
	private boolean throwException;

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getNewProductName() {
		return newProductName;
	}

	public void setNewProductName(String newProductName) {
		this.newProductName = newProductName;
	}

	public boolean isThrowException() {
		return throwException;
	}

	public void setThrowException(boolean throwException) {
		this.throwException = throwException;
	}

	@Override
	public String toString() {
		return "UpdateAndDeleteProductRequest [productCode=" + productCode
				+ ", newProductName=" + newProductName + ", throwException="
				+ throwException + "]";
	}

	public UpdateAndDeleteProductRequest(String productCode,
			String newProductName, boolean throwException) {
		super();
		this.productCode = productCode;
		this.newProductName = newProductName;
		this.throwException = throwException;
	}

	public UpdateAndDeleteProductRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

}
