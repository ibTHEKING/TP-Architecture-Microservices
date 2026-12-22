# TP Architecture microservices – ESEN M2 DSSD

Ibrahim Ammar – 2026/2027

| Dossier | TP |
|---|---|
| `TP1_RMI` | Lab 1 : Java RMI (serveur_RMI et client_RMI) |
| `TP2_SOAP` | Lab 2 : produire un service web SOAP avec Spring Boot |
| `TP3_SOAP_client` | Lab 3 : consommer le service SOAP (client Spring Boot) |
| `TP4_REST` | Lab 4 : service web REST (CRUD employés, JPA, H2) |

Environnement : JDK 21, Spring Boot 3.5.7, Maven (wrapper `mvnw` inclus).

## Lancement

TP1 (dans `serveur_RMI` puis `client_RMI`) :

    javac -d bin src/service/*.java
    cd bin && java service.ServeurRMI     (serveur)
    cd bin && java service.ClientRMI      (client)

TP2, TP3, TP4 (dans le dossier du projet) :

    mvnw clean install
    java -jar target/<nom-du-projet>-0.0.1-SNAPSHOT.jar

Ports : service SOAP et service REST sur 8090, client SOAP sur 8081.
Les dossiers `requetes` contiennent les requêtes de test (XML et JSON).
