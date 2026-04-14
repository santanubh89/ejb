package com.ejb.client;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import com.ejb.service.MessageService;
import com.ejb.service.ProductService;

public class EjbClient {
	static ProductService productService;
	static MessageService messageService;
	static DataSource dataSource;
	
	static {
		final String MESSAGE_SERVICE_JNDI_NAME = "MessageService#com.ejb.service.MessageService";
		final String PRODUCT_SERVICE_JNDI_NAME = "ProductService#com.ejb.service.ProductService";
		final String INITIAL_CONTEXT_FACTORY = "weblogic.jndi.WLInitialContextFactory";
		final String PROVIDER_URL = "t3://localhost:7001";
		Properties p = new Properties();
		p.put(Context.INITIAL_CONTEXT_FACTORY, INITIAL_CONTEXT_FACTORY);
		p.put(Context.PROVIDER_URL, PROVIDER_URL);
		p.put(Context.SECURITY_PRINCIPAL, "role1");
		p.put(Context.SECURITY_CREDENTIALS,"password1");
		try {
			Context ctx = new InitialContext(p);
			messageService = (MessageService) ctx.lookup(MESSAGE_SERVICE_JNDI_NAME);
			productService = (ProductService) ctx.lookup(PRODUCT_SERVICE_JNDI_NAME);
			dataSource = (DataSource) ctx.lookup("jdbc/appDataSource");
		} catch (NamingException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String args[]) throws RemoteException,
			NamingException, SQLException {
	//	checkDataSource();
	//	productService.printMessage("Hello EJB !!");
		productService.getMessageAuthor();
	//	messageService.printInputMessage1("Hello EJB!");
		//System.out.println(prodService.getProduct("Prod1"));
	}

	private static void checkDataSource() throws SQLException {
		Connection connection = dataSource.getConnection();
		Statement statement = connection.prepareStatement("SELECT MESSAGE_ID, AUTHOR FROM MESSAGES");
		ResultSet resultset = statement.getResultSet();
		while (resultset.next()){
			String author = resultset.getString("AUTHOR");
			System.out.println("Author: "+author);
		}
		
	}
	
	
}