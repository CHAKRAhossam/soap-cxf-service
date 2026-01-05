package com.acme.cxf.api;

import com.acme.cxf.model.Person;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

/**
 * Contrat JAX-WS - Interface de service SOAP
 * CXF génère automatiquement le WSDL à partir de cette interface
 */
@WebService(targetNamespace = "http://api.cxf.acme.com/")
public interface HelloService {

    /**
     * Opération SayHello - Salutation personnalisée
     * @param name Le nom de la personne à saluer
     * @return Message de salutation
     */
    @WebMethod(operationName = "SayHello")
    @WebResult(name = "greeting")
    String sayHello(@WebParam(name = "name") String name);

    /**
     * Opération FindPerson - Recherche une personne par ID
     * @param id Identifiant de la personne
     * @return Objet Person sérialisé via JAXB
     */
    @WebMethod(operationName = "FindPerson")
    @WebResult(name = "person")
    Person findPersonById(@WebParam(name = "id") String id);
}
