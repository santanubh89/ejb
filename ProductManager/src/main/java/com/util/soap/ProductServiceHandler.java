package com.util.soap;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.namespace.QName;
import javax.xml.soap.SOAPMessage;
import javax.xml.ws.handler.MessageContext;
import javax.xml.ws.handler.soap.SOAPHandler;
import javax.xml.ws.handler.soap.SOAPMessageContext;

public class ProductServiceHandler implements SOAPHandler<SOAPMessageContext> {

	@SuppressWarnings("unchecked")
	@Override
	public boolean handleMessage(SOAPMessageContext context) {
		Boolean outboundProperty = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);
		SOAPMessage msg = context.getMessage();
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		try {
			msg.writeTo(out);
		} catch (Exception e) {
			e.printStackTrace();
		}
		String strMsg = new String(out.toByteArray());
		if (!outboundProperty) {
			System.out.println("-----REQUEST-----");
		} else {
			System.out.println("-----RESPONSE-----");
		}
		System.out.println(strMsg); // The raw XML Response

		// Authentication
		Map<String, List<String>> http_headers = (Map<String, List<String>>) context
				.get(MessageContext.HTTP_REQUEST_HEADERS);
		List<String> userList = http_headers.get("Username");
		//List<String> passList = http_headers.get("Password");
		if (null == userList || userList.size() == 0
				|| !userList.get(0).equalsIgnoreCase("myusername")) {
			throw new RuntimeException("Unauthorized: you don't have access to this data!!");
		}
		// Authentication
		return true;
	}

	@Override
	public boolean handleFault(SOAPMessageContext context) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void close(MessageContext context) {
		// TODO Auto-generated method stub

	}

	@Override
	public Set<QName> getHeaders() {
		// TODO Auto-generated method stub
		return null;
	}

}
