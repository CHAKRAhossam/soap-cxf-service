package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

/**
 * Serveur SOAP CXF - Endpoint non sécurisé
 * Publie le service sur http://localhost:8080/services/hello
 */
public class Server {
    
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello";
        
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress(address);
        factory.create();
        
        System.out.println("============================================================");
        System.out.println("  Service SOAP CXF démarré");
        System.out.println("============================================================");
        System.out.println();
        System.out.println("📡 Endpoint: " + address);
        System.out.println("📄 WSDL:     " + address + "?wsdl");
        System.out.println();
        System.out.println("📋 Opérations disponibles:");
        System.out.println("   - SayHello(name)      → Retourne une salutation");
        System.out.println("   - FindPerson(id)      → Retourne un objet Person");
        System.out.println();
        System.out.println("🧪 Test avec SoapUI:");
        System.out.println("   1. Importer le WSDL: " + address + "?wsdl");
        System.out.println("   2. Exécuter les opérations SayHello et FindPerson");
        System.out.println();
        System.out.println("Appuyez sur Ctrl+C pour arrêter le serveur...");
        System.out.println("============================================================");
        
        // Garder le serveur actif
        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException e) {
            System.out.println("Serveur arrêté.");
        }
    }
}
