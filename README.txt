Pet Services, Spring Boot + PostgreSQL + Docker

Un microservizio Java per la gestione dei “Pet” (animali domestici) con persistenza su PostgreSQL.
Include build automatizzata, schema SQL iniziale e configurazione multi-container tramite Docker Compose.

------------------Stack Tecnologico---------------------------

Java 17

Spring Boot 3.3.4

Spring Web

Spring Data JPA

Spring Validation

PostgreSQL 16

MapStruct per il mapping Entity ↔ DTO

Lombok per ridurre boilerplate

Docker Compose per orchestrazione locale

------------------------Struttura del progetto--------------------------
petServices/
├── src/
│   ├── main/java/it/nesea/nservices/pet/
│   │   ├── controller/      # REST controller (CRUD)
│   │   ├── service/         # Business logic
│   │   ├── repository/      # JPA Repository
│   │   ├── entity/          # Entity JPA (Pet.java)
│   │   ├── dto/             # DTO per scambio dati
│   │   └── mapper/          # MapStruct mapper
│   └── resources/
│       ├── application.yml  # Configurazioni Spring Boot
│       └── db-init/         # Script SQL di schema iniziale
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md


Lo schema viene creato automaticamente al primo avvio tramite lo script:

db-init/01_schema.sql


-----------------Configurazione------------------------

Le variabili d’ambiente sono gestite tramite placeholders negli .yml:

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/petdb?currentSchema=nservices
    username: ${DB_USER:postgres}
    password: ${DB_PASS:postgres}

iMPOSTAZIONE IN LOCALE

setx DB_USER postgres
setx DB_PASS postgres

------------------------Build e avvio da zero-------------------------

docker compose down -v
docker compose build --no-cache
docker compose up -d
docker compose logs -f app

---------------------------

API disponibili
Metodo	Endpoint	Descrizione
GET	/pets	Elenca tutti i pet
POST	/pets	Crea un nuovo pet
GET	/pets/{id}	Recupera un pet per ID
PUT	/pets/{id}	Aggiorna un pet
DELETE	/pets/{id}	Elimina un pet
GET	/pets?name=Fufi	Ricerca per nome
GET	/pets?species=DOG	Filtra per specie



-----------------TEST RAPIDI VIA POWERSHELL-----------------

# Create
$body = @{ name="Fufi"; species="DOG"; age=3; ownerName="Luca" } | ConvertTo-Json
curl -Method POST http://localhost:8080/pets -Headers @{ "Content-Type"="application/json" } -Body $body

# Get All
curl http://localhost:8080/pets

# Search
curl "http://localhost:8080/pets?name=fu&species=DOG"

# Update
$upd = @{ name="Fufi"; species="DOG"; age=4; ownerName="Luca B." } | ConvertTo-Json
curl -Method PUT http://localhost:8080/pets/1 -Headers @{ "Content-Type"="application/json" } -Body $upd

# Delete
curl -i -X DELETE http://localhost:8080/pets/1
--------------------------------------------------------

----------------Build manuale senza docker-------------------

mvn -DskipTests package
java -jar target/pet-app-0.0.1-SNAPSHOT.jar



