package com.acme.cxf.impl;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import jakarta.jws.WebService;

/**
 * Implémentation du service SOAP HelloService
 * endpointInterface lie cette classe au contrat JAX-WS
 */
@WebService(
    serviceName = "HelloService",
    portName = "HelloServicePort",
    endpointInterface = "com.acme.cxf.api.HelloService",
    targetNamespace = "http://api.cxf.acme.com/"
)
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        System.out.println("[HelloService] sayHello appelé avec: " + name);
        return "Bonjour, " + (name == null || name.isEmpty() ? "inconnu" : name) + " !";
    }

    @Override
    public Person findPersonById(String id) {
        System.out.println("[HelloService] findPersonById appelé avec: " + id);
        
        // Simulation de recherche en base de données
        if ("1".equals(id)) {
            return new Person(id, "Ada Lovelace", 36);
        } else if ("2".equals(id)) {
            return new Person(id, "Alan Turing", 41);
        } else if ("3".equals(id)) {
            return new Person(id, "Grace Hopper", 85);
        }
        
        // Personne par défaut
        return new Person(id, "Personne Inconnue", 0);
    }
}
