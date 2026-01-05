# TP 12 : Service SOAP avec Apache CXF

> **Cours** : Architecture Microservices : Conception, Déploiement et Orchestration

Service SOAP en Java avec Apache CXF, JAX-WS, JAXB et WS-Security (UsernameToken).

## 🎬 Démo

[![Demo Video](https://img.shields.io/badge/▶️-Voir_la_démo-red?style=for-the-badge)](https://www.youtube.com/watch?v=VOTRE_VIDEO_ID)

## 📋 Fonctionnalités

- **Service SOAP JAX-WS** avec Apache CXF
- **Modèle JAXB** sérialisable XML (Person)
- **WSDL auto-généré** à partir du code
- **Client Java** avec proxy dynamique
- **WS-Security** (UsernameToken) pour l'authentification

## 🛠️ Technologies

| Composant | Version |
|-----------|---------|
| Java | 17 |
| Apache CXF | 4.0.3 |
| JAXB | 4.0.3 |
| WSS4J | Inclus dans CXF |
| Jetty | Embarqué |

## 📁 Structure

```
src/main/java/com/acme/cxf/
├── Server.java              # Serveur SOAP non sécurisé
├── SecureServer.java        # Serveur SOAP avec WS-Security
├── api/
│   └── HelloService.java    # Interface JAX-WS (contrat)
├── impl/
│   └── HelloServiceImpl.java # Implémentation métier
├── model/
│   └── Person.java          # POJO JAXB
├── security/
│   └── UTPasswordCallback.java # Callback WS-Security
└── client/
    └── ClientDemo.java      # Client Java
```

## 🚀 Démarrage

### Compiler le projet
```bash
mvn clean package -DskipTests
```

### Lancer le serveur (non sécurisé)
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.Server"
```

### Lancer le serveur sécurisé
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.SecureServer"
```

### Lancer le client Java
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.client.ClientDemo"
```

## 📡 Endpoints

| Endpoint | URL | Sécurité |
|----------|-----|----------|
| Non sécurisé | `http://localhost:8080/services/hello` | Aucune |
| Sécurisé | `http://localhost:8080/services/hello-secure` | WS-Security |
| WSDL | `http://localhost:8080/services/hello?wsdl` | - |

## 📄 WSDL - Structure

Le WSDL généré contient :
- **types** : Définitions XSD (Person)
- **messages** : Requêtes/réponses SOAP
- **portType** : Interface logique (SayHello, FindPerson)
- **binding** : Protocole SOAP/HTTP
- **service** : Endpoint réel

## 🔒 WS-Security (UsernameToken)

### Credentials autorisés
| Username | Password |
|----------|----------|
| `student` | `secret123` |
| `admin` | `admin456` |

### Configuration SoapUI

1. Importer le WSDL : `http://localhost:8080/services/hello-secure?wsdl`
2. Clic droit sur le projet → **Show Project View**
3. Onglet **WS-Security Configurations**
4. Ajouter **Outgoing WS-Security Configuration**
5. Ajouter **WSS Entry** → **Username**
6. Configurer :
   - Username: `student`
   - Password: `secret123`
   - Password Type: `PasswordText`

## 🧪 Test avec SoapUI

### Requête SayHello
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:api="http://api.cxf.acme.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <api:SayHello>
         <name>Karim</name>
      </api:SayHello>
   </soapenv:Body>
</soapenv:Envelope>
```

### Réponse attendue
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:SayHelloResponse xmlns:ns2="http://api.cxf.acme.com/">
         <greeting>Bonjour, Karim !</greeting>
      </ns2:SayHelloResponse>
   </soap:Body>
</soap:Envelope>
```

### Requête FindPerson
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:api="http://api.cxf.acme.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <api:FindPerson>
         <id>1</id>
      </api:FindPerson>
   </soapenv:Body>
</soapenv:Envelope>
```

### Réponse attendue
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:FindPersonResponse xmlns:ns2="http://api.cxf.acme.com/">
         <person>
            <id>1</id>
            <name>Ada Lovelace</name>
            <age>36</age>
         </person>
      </ns2:FindPersonResponse>
   </soap:Body>
</soap:Envelope>
```

## 🔧 Test avec cURL

### Appel SayHello (non sécurisé)
```bash
curl -X POST http://localhost:8080/services/hello \
  -H "Content-Type: text/xml" \
  -d '<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:api="http://api.cxf.acme.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <api:SayHello>
         <name>Test</name>
      </api:SayHello>
   </soapenv:Body>
</soapenv:Envelope>'
```

### Obtenir le WSDL
```bash
curl http://localhost:8080/services/hello?wsdl
```

## 📊 Architecture du flux SOAP

```
┌─────────────┐     HTTP/SOAP      ┌─────────────────────────────────┐
│  SoapUI /   │ ──────────────────►│      Apache CXF Runtime         │
│   Client    │                    │  ┌─────────────────────────┐    │
└─────────────┘                    │  │ Transport HTTP (Jetty)  │    │
      │                            │  └───────────┬─────────────┘    │
      │ GET ?wsdl                  │              ▼                  │
      │                            │  ┌─────────────────────────┐    │
      └───────────────────────────►│  │ Interceptors IN (WSS4J) │    │
                                   │  │ - UsernameToken         │    │
                                   │  │ - Signature/Decrypt     │    │
                                   │  └───────────┬─────────────┘    │
                                   │              ▼                  │
                                   │  ┌─────────────────────────┐    │
                                   │  │ JAX-WS (@WebService)    │    │
                                   │  │ Routage vers opération  │    │
                                   │  └───────────┬─────────────┘    │
                                   │              ▼                  │
                                   │  ┌─────────────────────────┐    │
                                   │  │ JAXB Unmarshal          │    │
                                   │  │ XML → POJO              │    │
                                   │  └───────────┬─────────────┘    │
                                   │              ▼                  │
                                   │  ┌─────────────────────────┐    │
                                   │  │ HelloServiceImpl        │    │
                                   │  │ (Logique métier)        │    │
                                   │  └───────────┬─────────────┘    │
                                   │              ▼                  │
                                   │  ┌─────────────────────────┐    │
                                   │  │ JAXB Marshal            │    │
                                   │  │ POJO → XML              │    │
                                   │  └───────────┬─────────────┘    │
                                   │              ▼                  │
                                   │  ┌─────────────────────────┐    │
                                   │  │ Interceptors OUT        │    │
                                   │  │ - Sign/Encrypt          │    │
                                   │  └─────────────────────────┘    │
                                   └─────────────────────────────────┘
```

## ✅ Checklist de validation

- [ ] WSDL accessible sur `http://localhost:8080/services/hello?wsdl`
- [ ] Opération `SayHello` fonctionne (SoapUI + Client Java)
- [ ] Opération `FindPerson` retourne un objet Person (JAXB)
- [ ] Endpoint sécurisé rejette les appels sans token
- [ ] Endpoint sécurisé accepte `student/secret123`

## 👤 Auteur

**CHAKRAhossam**
