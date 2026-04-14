package com.ejb.service;

import javax.ejb.Remote;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

import com.model.entity.MessageModel;

@Remote
@WebService
public interface MessageService {

	@WebMethod(operationName="getMessageByMessageId")
	@WebResult(name="MessageDetails")
	public MessageModel getMessage(@WebParam(name="messageId") String messageId);

	public void printInputMessage2(String message);

	public void printInputMessage1(String message);

	public void printInputMessage3(String message);
	
}
