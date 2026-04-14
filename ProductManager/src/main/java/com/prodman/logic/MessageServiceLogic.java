package com.prodman.logic;

import com.model.entity.MessageModel;

public class MessageServiceLogic {

	public MessageModel getMessage(String messageId) {
		MessageModel message = new MessageModel();
		message.setMessageId("M01");
		message.setMessageValue("You have a new message: "+messageId);
		message.setAuthor("Santanu");
		return message;
		
	}

}
