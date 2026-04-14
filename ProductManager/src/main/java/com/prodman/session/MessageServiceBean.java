package com.prodman.session;

import javax.annotation.PostConstruct;
import javax.annotation.security.DenyAll;
import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.interceptor.Interceptors;
import javax.jws.WebService;

import com.ejb.service.MessageService;
import com.model.entity.MessageModel;
import com.prodman.logic.MessageServiceLogic;
import com.util.logging.ServiceInterceptor;

@Stateless(name = "MessageService", mappedName = "MessageService")
@Remote(MessageService.class)
@TransactionAttribute(TransactionAttributeType.NEVER)
@Interceptors(ServiceInterceptor.class)
@WebService(endpointInterface = "com.ejb.service.MessageService", name = "MessageWebService", portName = "MessagePort", serviceName = "MessageService")
public class MessageServiceBean implements MessageService{
	
	MessageServiceLogic service;
	
	@PostConstruct
	private void initEjb(){
		service = new MessageServiceLogic();
	}

	@Override
	public MessageModel getMessage(String messageId) {
		return service.getMessage(messageId);
	}
	
	@Override
	@RolesAllowed("role1")
	public void printInputMessage1(String message){
		System.out.println("Input Message: "+message);
	}
	
	@Override
	@PermitAll
	public void printInputMessage2(String message){
		System.out.println("Input Message: "+message);
	}
	
	@Override
	@DenyAll
	public void printInputMessage3(String message){
		System.out.println("Input Message: "+message);
	}

	
}
