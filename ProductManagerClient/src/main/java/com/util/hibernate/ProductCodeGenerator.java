package com.util.hibernate;

import java.io.Serializable;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.engine.spi.SessionImplementor;
import org.hibernate.id.IdentifierGenerator;

public class ProductCodeGenerator implements IdentifierGenerator {

	public ProductCodeGenerator() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public Serializable generate(SessionImplementor arg0, Object object)
			throws HibernateException {
		String idSuffixSql = "SELECT PRODUCT_CODE_SEQ.NEXTVAL FROM DUAL";
		Session session = HibernateUtil.getSession();
		Transaction txn = session.beginTransaction();
		SQLQuery query = session.createSQLQuery(idSuffixSql);
		List<?> result = query.list();
		txn.commit();
		HibernateUtil.closeResources(session);
		return "Prod" + result.get(0);
	}

}
