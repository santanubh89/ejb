
package com.ws.gen;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for updateAndDeleteProduct complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="updateAndDeleteProduct">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="udProductRequest" type="{http://service.ejb.com/}updateAndDeleteProductRequest" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "updateAndDeleteProduct", propOrder = {
    "udProductRequest"
})
public class UpdateAndDeleteProduct {

    protected UpdateAndDeleteProductRequest udProductRequest;

    /**
     * Gets the value of the udProductRequest property.
     * 
     * @return
     *     possible object is
     *     {@link UpdateAndDeleteProductRequest }
     *     
     */
    public UpdateAndDeleteProductRequest getUdProductRequest() {
        return udProductRequest;
    }

    /**
     * Sets the value of the udProductRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link UpdateAndDeleteProductRequest }
     *     
     */
    public void setUdProductRequest(UpdateAndDeleteProductRequest value) {
        this.udProductRequest = value;
    }

}
