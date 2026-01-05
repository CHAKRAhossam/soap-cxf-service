package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.security.UTPasswordCallback;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;

import java.util.HashMap;
import java.util.Map;

/**
 * Serveur SOAP CXF sécurisé avec WS-Security (UsernameToken)
 * Publie le service sur http://localhost:8080/services/hello-secure
 * 
 * Credentials requis: student / secret123
 */
public class SecureServer {
    
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello-secure";
        
        // Configuration WS-Security
        Map<String, Object> inProps = new HashMap<>();
        inProps.put("action", "UsernameToken");
        inProps.put("passwordType", "PasswordText");
        inProps.put("passwordCallbackRef", new UTPasswordCallback(
            Map.of(
                "student", "secret123",
                "admin", "admin456"
            )
        ));
        
        WSS4JInInterceptor wssIn = new WSS4JInInterceptor(inProps);
        
        // Création du serveur
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress(address);
        
        org.apache.cxf.endpoint.Server server = factory.create();
        server.getEndpoint().getInInterceptors().add(wssIn);
        
        System.out.println("============================================================");
        System.out.println("  Service SOAP CXF SÉCURISÉ démarré (WS-Security)");
        System.out.println("============================================================");
        System.out.println();
        System.out.println("🔒 Endpoint: " + address);
        System.out.println("📄 WSDL:     " + address + "?wsdl");
        System.out.println();
        System.out.println("🔑 Credentials autorisés:");
        System.out.println("   - Username: student  | Password: secret123");
        System.out.println("   - Username: admin    | Password: admin456");
        System.out.println();
        System.out.println("📋 Configuration SoapUI:");
        System.out.println("   1. Importer le WSDL");
        System.out.println("   2. Aller dans 'Auth' → 'Add New Authorization'");
        System.out.println("   3. Choisir 'Basic' puis configurer Username/Password");
        System.out.println("   4. OU ajouter le header WS-Security manuellement");
        System.out.println();
        System.out.println("⚠️  Sans authentification → SOAP Fault");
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
