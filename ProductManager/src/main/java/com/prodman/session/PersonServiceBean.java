package com.prodman.session;

import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.interceptor.Interceptors;
import javax.jws.WebService;

import com.ejb.service.PersonService;
import com.model.entity.PersonModel;
import com.model.vo.ResponseStatus;
import com.util.logging.ServiceInterceptor;

@Stateless(name = "PersonService", mappedName = "PersonService")
@Remote(PersonService.class)
@TransactionAttribute(TransactionAttributeType.NEVER)
@Interceptors(ServiceInterceptor.class)
@WebService(endpointInterface = "com.ejb.service.PersonService", name = "PersonWebService", portName = "PersonPort", serviceName = "PersonService")
public class PersonServiceBean implements PersonService{

	@Override
	public PersonModel getPerson(int personId) {
		PersonModel person = new PersonModel("Santanu", "Bhattacharyya");
		person.setPersonId(25);
		return person;
	}

	@Override
	public ResponseStatus addPerson(PersonModel person) {
		System.out.println("Person added with ID: "+25);
		return new ResponseStatus("Added", 0);
	}

}
