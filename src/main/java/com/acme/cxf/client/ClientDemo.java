package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;

import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;

/**
 * Client Java minimal pour consommer le service SOAP
 * Utilise l'API standard JAX-WS pour créer un proxy dynamique
 */
public class ClientDemo {
    
    public static void main(String[] args) {
        try {
            // URL du WSDL
            URL wsdlUrl = new URL("http://localhost:8080/services/hello?wsdl");
            
            // QName du service (namespace + serviceName du WSDL)
            QName serviceName = new QName("http://api.cxf.acme.com/", "HelloService");
            
            // Création du service JAX-WS
            Service service = Service.create(wsdlUrl, serviceName);
            
            // Obtention du proxy (port)
            HelloService port = service.getPort(HelloService.class);
            
            System.out.println("============================================================");
            System.out.println("  Client SOAP Java - Test du service HelloService");
            System.out.println("============================================================");
            System.out.println();
            
            // Test de l'opération SayHello
            System.out.println("📞 Appel de SayHello('Monde')...");
            String greeting = port.sayHello("Monde");
            System.out.println("   Réponse: " + greeting);
            System.out.println();
            
            // Test de l'opération FindPerson
            System.out.println("📞 Appel de FindPerson('1')...");
            Person person1 = port.findPersonById("1");
            System.out.println("   Réponse: " + person1);
            System.out.println();
            
            System.out.println("📞 Appel de FindPerson('2')...");
            Person person2 = port.findPersonById("2");
            System.out.println("   Réponse: " + person2);
            System.out.println();
            
            System.out.println("📞 Appel de FindPerson('999')...");
            Person person3 = port.findPersonById("999");
            System.out.println("   Réponse: " + person3);
            System.out.println();
            
            System.out.println("============================================================");
            System.out.println("  ✅ Tous les tests ont réussi !");
            System.out.println("============================================================");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
            System.err.println("   Assurez-vous que le serveur est démarré sur http://localhost:8080/services/hello");
            e.printStackTrace();
        }
    }
}
