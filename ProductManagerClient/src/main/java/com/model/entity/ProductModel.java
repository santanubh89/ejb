package com.model.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAnyElement;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.GenericGenerator;

@XmlRootElement
@Entity(name="productModel")
//@Table(name="PRODUCT_CATALOG")
public class ProductModel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(generator="IdGenerator")
	@GenericGenerator(name = "IdGenerator", strategy = "com.util.hibernate.ProductCodeGenerator")
	@Column(name="PRODUCT_CODE",nullable=false)
	@XmlElement(name="productCode")
	private String productCode;
	@Column(name="PRODUCT_NAME")
	@XmlElement(name = "prodName")
	private String productName;
	@Column(name="PRODUCT_CATEGORY")
	@XmlElement(name = "prodCategory")
	private String productCategory;
	@XmlElement(name = "prodModel")
	@Column(name="PRODUCT_MODEL")
	private String productModel;
	@XmlElement(name = "prodPrice")
	@Column(name="PRODUCT_PRICE")
	private int productPrice;
	@Lob
	@Column(name = "PRODUCT_URL")
	@XmlTransient
	private String productUrl;
	
	@Transient
	@XmlTransient
	private String productDocumentation;
	
    @XmlAnyElement(lax = true)
    @Transient
    protected List<Object> freeTexts;

	public String getProductUrl() {
		return productUrl;
	}

	public void setProductUrl(String productUrl) {
		this.productUrl = productUrl;
	}

	public String getProductDocumentation() {
		return productDocumentation;
	}

	public void setProductDocumentation(String productDocumentation) {
		this.productDocumentation = productDocumentation;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}

	public String getProductModel() {
		return productModel;
	}

	public void setProductModel(String productModel) {
		this.productModel = productModel;
	}

	public int getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}

	public List<Object> getFreeTexts() {
		return freeTexts;
	}

	public void setFreeTexts(List<Object> freeTexts) {
		this.freeTexts = freeTexts;
	}


	@Override
	public String toString() {
		return "ProductModel [productCode=" + productCode + ", productName="
				+ productName + ", productCategory=" + productCategory
				+ ", productModel=" + productModel + ", productPrice="
				+ productPrice + ", productUrl=" + productUrl
				+ ", productDocumentation=" + productDocumentation
				+ ", freeTexts=" + freeTexts + "]";
	}
	
	public ProductModel(String productCode, String productName,
			String productCategory, String productModel, int productPrice,
			String productUrl, String productDocumentation,
			List<Object> freeTexts) {
		super();
		this.productCode = productCode;
		this.productName = productName;
		this.productCategory = productCategory;
		this.productModel = productModel;
		this.productPrice = productPrice;
		this.productUrl = productUrl;
		this.productDocumentation = productDocumentation;
		this.freeTexts = freeTexts;
	}

	public ProductModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

}
