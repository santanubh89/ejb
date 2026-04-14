package com.prodman.mdb;

import java.io.Serializable;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.jms.Topic;
import javax.jms.TopicConnection;
import javax.jms.TopicConnectionFactory;
import javax.jms.TopicPublisher;
import javax.jms.TopicSession;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.application.constants.ApplicationConstants;

public class JmsTransmitter {


	public static void transmitQueueData(Serializable messageObject) throws JMSException, NamingException{

		InitialContext ctx = new InitialContext();
		QueueConnectionFactory queueConnectionFactory = (QueueConnectionFactory) ctx.lookup(ApplicationConstants.JMS_FACTORY);
		QueueConnection queueConnection = queueConnectionFactory.createQueueConnection();
		QueueSession queueSession = queueConnection.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
		Queue queue = (Queue) ctx.lookup(ApplicationConstants.QUEUE);
		QueueSender queueSender = queueSession.createSender(queue);
		ObjectMessage message = queueSession.createObjectMessage();
		queueConnection.start();
		message.setObject(messageObject);
		queueSender.send(message);
		queueSender.close();
		queueSession.close();
		queueConnection.close();
	}
	
	public static void transmitTopicData(Serializable messageObject) throws JMSException, NamingException{

		InitialContext ctx = new InitialContext();
		TopicConnectionFactory topicConnectionFactory = (TopicConnectionFactory) ctx.lookup(ApplicationConstants.JMS_FACTORY);
		TopicConnection topicConnection = topicConnectionFactory.createTopicConnection();
		TopicSession topicSession = topicConnection.createTopicSession(false, Session.AUTO_ACKNOWLEDGE);
		Topic topic = (Topic) ctx.lookup(ApplicationConstants.TOPIC);
		TopicPublisher topicPublisher = topicSession.createPublisher(topic);
		ObjectMessage message = topicSession.createObjectMessage();
		topicConnection.start();
		message.setObject(messageObject);
		topicPublisher.send(message);
		topicPublisher.close();
		topicSession.close();
		topicConnection.close();
	}
}
