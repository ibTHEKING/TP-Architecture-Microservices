# Travaux pratiques – Architecture microservices

**Module :** Architecture distribuée et microservices – ESEN, Master 2 DSSD, 2026/2027
**Étudiant :** Ibrahim Ammar

Ce dépôt contient le code source des quatre travaux pratiques du module. Chaque TP fait l'objet d'un compte rendu, rédigé selon le modèle fourni, qui renvoie au dossier correspondant.

## Contenu

| Dossier | Compte rendu | Sujet |
|---|---|---|
| [`TP1_RMI`](TP1_RMI) | Lab 1 : Java RMI | Application client/serveur en Java RMI : invocation d'un objet distant (conversion d'un montant, date du serveur) via le registre RMI. |
| [`TP2_SOAP`](TP2_SOAP) | Lab 2 : WS SOAP – Partie I | Service web SOAP « contract-first » avec Spring Web Services : évaluation de l'éligibilité d'un client à un prêt, classes générées à partir du XSD, WSDL publié automatiquement. |
| [`TP3_SOAP_client`](TP3_SOAP_client) | Lab 3 : WS SOAP – Partie II | Consommateur du service SOAP : stub généré à partir du WSDL, appel via `WebServiceTemplate`, exposition du résultat par un endpoint REST. |
| [`TP4_REST`](TP4_REST) | Lab 4 : WS REST | Service web RESTful (CRUD des employés) avec Spring Web, Spring Data JPA et H2, gestion globale des exceptions. |

## Environnement

- JDK 21 (code compilé en Java 17 pour les projets Spring Boot)
- Spring Boot 3.5.7, Spring Web Services, Spring Data JPA, H2
- Maven, via le wrapper `mvnw` fourni dans chaque projet

## Compilation et exécution

**TP1 – RMI** (projets `serveur_RMI` et `client_RMI`) :

```
javac -d bin src/service/*.java
cd bin
java service.ServeurRMI      # serveur : registre RMI sur le port 1099, objet publié sous le nom « BK »
java service.ClientRMI       # client
```

**TP2, TP3, TP4 – Spring Boot** (dans le dossier de chaque projet) :

```
mvnw clean install
java -jar target/<artifactId>-0.0.1-SNAPSHOT.jar
```

| Application | Port | Point d'accès |
|---|---|---|
| Service SOAP (TP2) | 8090 | `/ws`, WSDL : `/ws/loanEligibility.wsdl` |
| Client SOAP (TP3) | 8081 | `POST /getLoanStatus` (JSON) |
| Service REST (TP4) | 8090 | `/api/v1/employees` (GET, POST, PUT, DELETE) |

Le TP3 nécessite que le service du TP2 soit démarré. Les requêtes de test utilisées dans les comptes rendus (enveloppes SOAP et corps JSON) se trouvent dans le dossier `requetes` de chaque projet.

## Écarts par rapport aux supports de TP

- **Ports :** le port 8080 étant occupé sur le poste de développement, les services écoutent sur le port 8090.
- **TP3 :** le plugin `maven-jaxb2-plugin` 0.14.0 génère des classes `javax.xml.bind`, incompatibles avec Spring Boot 3 (Jakarta EE). Il est remplacé par sa version actuelle, `org.jvnet.jaxb:jaxb-maven-plugin` 4.0.16. Le package généré est `com.example.soap.ws.stub`, cohérent avec les imports du code.
- **TP4 :** la propriété `spring.jpa.database-platform=org.hibernate.dialect.H2` empêche le démarrage (classe inexistante) ; la valeur correcte est `org.hibernate.dialect.H2Dialect`. Les méthodes `createEmployee`, `updateEmployee` et `deleteEmployee`, absentes du support, ont été complétées.
- **Tests :** SoapUI et Postman n'étant pas installés, les requêtes ont été envoyées avec `curl`.
