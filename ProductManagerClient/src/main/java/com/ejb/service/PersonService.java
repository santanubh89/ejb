package com.ejb.service;

import javax.ejb.Remote;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

import com.model.entity.PersonModel;
import com.model.vo.ResponseStatus;

@Remote
@WebService
public interface PersonService {
	
	@WebMethod(operationName="getPerson")
	@WebResult(name="PersonDetails")
	public PersonModel getPerson(@WebParam(name="personId") int personId);
	
	@WebMethod(operationName="addNewProduct")
	@WebResult(name="ResponseStatus")
	public ResponseStatus addPerson(@WebParam(name="person") PersonModel person);

}
