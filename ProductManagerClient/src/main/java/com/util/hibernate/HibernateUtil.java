package com.util.hibernate;

import java.util.Properties;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

	private static SessionFactory sessionFactory;
	
	private static SessionFactory getSessionFactory(){
		return sessionFactory;
	}

	public static Session getSession(){
		if(sessionFactory == null)
			buildSessionFactory();
		return getSessionFactory().openSession();
	}

	public static void closeResources(Session session) {
		if (session.isOpen())
			session.close();
		if (session.isConnected())
			session.disconnect();
	}
	
	private static void buildSessionFactory() {
		System.out.println("Building Session Factory");
		Configuration config = new Configuration().configure();
		Properties props = config.getProperties();
		StandardServiceRegistryBuilder builder;
		builder = new StandardServiceRegistryBuilder().applySettings(props);
		ServiceRegistry serviceRegistry = builder.build();
		sessionFactory = config.buildSessionFactory(serviceRegistry);
	}

}