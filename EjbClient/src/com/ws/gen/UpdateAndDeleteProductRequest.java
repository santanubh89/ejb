
package com.ws.gen;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for updateAndDeleteProductRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="updateAndDeleteProductRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="newProductName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="productCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="throwException" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "updateAndDeleteProductRequest", propOrder = {
    "newProductName",
    "productCode",
    "throwException"
})
public class UpdateAndDeleteProductRequest {

    protected String newProductName;
    protected String productCode;
    protected boolean throwException;

    /**
     * Gets the value of the newProductName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewProductName() {
        return newProductName;
    }

    /**
     * Sets the value of the newProductName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewProductName(String value) {
        this.newProductName = value;
    }

    /**
     * Gets the value of the productCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductCode() {
        return productCode;
    }

    /**
     * Sets the value of the productCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductCode(String value) {
        this.productCode = value;
    }

    /**
     * Gets the value of the throwException property.
     * 
     */
    public boolean isThrowException() {
        return throwException;
    }

    /**
     * Sets the value of the throwException property.
     * 
     */
    public void setThrowException(boolean value) {
        this.throwException = value;
    }

}
