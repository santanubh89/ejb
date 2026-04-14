package com.model.entity;

import java.io.Serializable;

public class MessageModel implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String messageId;
	private String messageValue;
	private String author;
	public String getMessageId() {
		return messageId;
	}
	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}
	public String getMessageValue() {
		return messageValue;
	}
	public void setMessageValue(String messageValue) {
		this.messageValue = messageValue;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	@Override
	public String toString() {
		return "MessageModel [messageId=" + messageId + ", messageValue="
				+ messageValue + ", author=" + author + "]";
	}
	public MessageModel(String messageId, String messageValue, String author) {
		super();
		this.messageId = messageId;
		this.messageValue = messageValue;
		this.author = author;
	}
	public MessageModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
