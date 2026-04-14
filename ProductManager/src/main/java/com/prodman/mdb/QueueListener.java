package com.prodman.mdb;

import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.ejb.MessageDrivenContext;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.ObjectMessage;
import javax.jms.TextMessage;

import com.application.constants.ApplicationConstants;
import com.model.vo.PersonData;

@MessageDriven(name = "QueueListener", mappedName = ApplicationConstants.QUEUE, activationConfig = { @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue") })
@TransactionManagement(TransactionManagementType.BEAN)
@TransactionAttribute(TransactionAttributeType.NEVER)
public class QueueListener implements MessageListener {
	
	@Resource
	private MessageDrivenContext mdctx;  

	public QueueListener() {
	}

	@Override
	public void onMessage(Message jmsMessage) {
		try {
			String msgText;
			if (jmsMessage instanceof TextMessage) {
				msgText = ((TextMessage) jmsMessage).getText();
			} else {
				msgText = jmsMessage.toString();
				ObjectMessage obj = (ObjectMessage) jmsMessage;
				if (obj.getObject() instanceof PersonData) {
					PersonData person = (PersonData) obj.getObject();
					System.out.println("Person Name: " + person.getFirstName());
				}
			}
			System.out.println("Object Message Received: " + msgText + " "
					+ jmsMessage.getJMSCorrelationID());

		} catch (JMSException jmse) {
		}
	}

}
