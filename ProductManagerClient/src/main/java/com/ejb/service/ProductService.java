package com.ejb.service;

import javax.ejb.Remote;
import javax.jws.HandlerChain;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.ParameterStyle;
import javax.jws.soap.SOAPBinding.Style;
import javax.jws.soap.SOAPBinding.Use;
import javax.xml.ws.BindingType;
import javax.xml.ws.Service.Mode;
import javax.xml.ws.ServiceMode;

import com.model.entity.ProductModel;
import com.model.vo.AddProductResponse;
import com.model.vo.PersonData;
import com.model.vo.UpdateAndDeleteProductRequest;

@Remote
@WebService(name = "ProductWebService", portName = "ProductPort", serviceName = "ProductService")
@HandlerChain(file="./../../../META-INF/productServiceHandler.xml")
@SOAPBinding(parameterStyle=ParameterStyle.WRAPPED, style=Style.RPC, use=Use.LITERAL)
@ServiceMode(Mode.MESSAGE)
@BindingType
public interface ProductService {
	
	@WebMethod(operationName="getProductByProductCode")
	@WebResult(name="ProductDetails")
	public ProductModel getProduct(@WebParam(name="productCode") String productCode);
	
	@WebMethod(operationName="addNewProduct")
	@WebResult(name="ResponseStatus")
	public AddProductResponse addProduct(@WebParam(name="product") ProductModel product);
	
	@WebMethod(operationName="sendPersonMessage")
	@WebResult(name = "sendPersonMessage")
	public void sendPersonToJms(@WebParam(name="PersonData")PersonData person);
	
	public void printMessage(String message);

	public void getMessageAuthor();

	@WebMethod(operationName="updateAndDeleteProduct")
	@WebResult(name="udProductResponse")
	void updateAndDeleteProduct(@WebParam(name="udProductRequest")UpdateAndDeleteProductRequest request);
	
}
