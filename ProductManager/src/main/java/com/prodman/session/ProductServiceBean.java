package com.prodman.session;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.Remote;
import javax.ejb.SessionContext;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.interceptor.Interceptors;
import javax.jws.HandlerChain;
import javax.jws.WebService;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.stream.StreamResult;
import javax.xml.ws.handler.MessageContext;
import javax.xml.ws.handler.soap.SOAPMessageContext;

import com.ejb.service.MessageService;
import com.ejb.service.ProductService;
import com.model.entity.ProductModel;
import com.model.vo.AddProductResponse;
import com.model.vo.PersonData;
import com.model.vo.UpdateAndDeleteProductRequest;
import com.prodman.logic.ProductServiceLogic;
import com.util.logging.ServiceInterceptor;

@Stateless(name = "ProductService", mappedName = "ProductService")
@Remote(ProductService.class)
@TransactionManagement(TransactionManagementType.CONTAINER)
@TransactionAttribute(TransactionAttributeType.NEVER)
@Interceptors(ServiceInterceptor.class)
@WebService(endpointInterface = "com.ejb.service.ProductService", name = "ProductWebService", portName = "ProductPort", serviceName = "ProductService")
@HandlerChain(file="./META-INF/productServiceHandler.xml")
public class ProductServiceBean implements ProductService {

	ProductServiceLogic service;

	@Resource
	private SessionContext context;
	
	@Resource(name = "jdbc/appDataSource", mappedName = "jdbc/appDataSource")
	private DataSource appDataSource;

	@EJB
	MessageService messageService;
	
	@PostConstruct
	private void initEjb() {
		service = new ProductServiceLogic();
		Properties props = new Properties();
		try {
			props.load(new FileInputStream(new File("./properties/app_config.properties")));
		} catch (Exception e) {
		}
		System.out.println("Loaded properties are: ");
		System.out.println(props);
		Context environment = (Context) context.lookup("java:comp/env");
		System.out.println(environment);
		InitialContext ic = null;
		try {
			ic = new InitialContext();
			messageService = (MessageService) ic
					.lookup("MessageService#com.ejb.service.MessageService");
		} catch (NamingException e) {
		}
	}

	@PreDestroy
	private void destroyEjb() {
		messageService = null;
	}

	@Override
	public ProductModel getProduct(String productCode) {
		return service.getProductByProductCode(productCode);
	}

	public boolean handleMessage(SOAPMessageContext soapContext) {
		//Set<String> keys = soapContext.keySet();
		SOAPMessage message = soapContext.getMessage();
		Boolean outboundProperty = (Boolean) soapContext.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);
		
		if (outboundProperty.booleanValue()) {
			System.out.println("Response::::");
		} else {
			/*for (String key : keys) {
				System.out.println("Value of Key [" + key + "] is ::" + context.get(key));
			}*/
			System.out.println("Request::::");
		}
		try {
			if (message.getSOAPHeader() != null)
				message.getSOAPHeader().detachNode();
			Source source = message.getSOAPPart().getContent();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			getTransformer().transform(source, new StreamResult(baos));
			System.out.println(baos.toString());
		} catch (Exception e) {
		}

		return true;
	}
	
	private static Transformer getTransformer() throws TransformerConfigurationException, TransformerFactoryConfigurationError{
		Transformer transformer = TransformerFactory.newInstance().newTransformer();
		transformer.setOutputProperty(OutputKeys.INDENT, "yes");
		transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "3");
		transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
		transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
		
		return transformer;
	}

	@Override
	public AddProductResponse addProduct(ProductModel product) {
		return service.addProduct(product);
	}

	@Override
	public void sendPersonToJms(PersonData person) {
		service.sendPersonToJms(person);
	}

	@Override
	public void printMessage(String message) {
		messageService.printInputMessage2(message);

	}

	@Override
	public void getMessageAuthor() {
		try {
			System.out.println(appDataSource.getConnection().getSchema());
			Connection connection = appDataSource.getConnection();
			Statement statement = connection
					.prepareStatement("SELECT AUTHOR FROM MESSAGES");
			ResultSet resultset = statement.getResultSet();
			while (resultset.next()) {
				String author = resultset.getString("AUTHOR");
				System.out.println("Author: " + author);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	//These methods are for transaction purpose
	
	@Override
	@TransactionAttribute(TransactionAttributeType.MANDATORY)
	public void updateAndDeleteProduct(UpdateAndDeleteProductRequest request){
		service.updateAndDeleteProduct(request);
	}
	
	//These methods are for transaction purpose

}
