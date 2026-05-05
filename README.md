# Weather Monitoring Service

Questo microservizio è realizzato in **Java Spring Boot** per il monitoraggio e l'analisi dei dati meteorologici in tempo reale. Il sistema raccoglie dati da fonti esterne (Open-Meteo), li memorizza nel database relazionale H2 e offre un'interfaccia API REST per la consultazione delle medie statistiche.

## Scopo del Microservizio
1.  **Raccogliere automaticamente** dati meteo (Temperatura e Velocità del vento) per un set di 5 città italiane.
2.  **Persistere i dati** su un database in-memory per consultazioni veloci e analisi.
3.  **Esporre API REST** che restituiscono un oggetto JSON contenente le medie delle misurazioni per ogni singola città, complete di unità di misura.

## Stack
*   **Backend**: Java 21, Spring Boot 3.2.3
*   **Database**: H2
*   **Integrazione**: RestTemplate per Open-Meteo API
*   **Utility**: Lombok, Maven
*   **DevOps**: Docker 
---

## Architettura e Flusso dei Dati
Il funzionamento dell'applicazione si basa su un ciclo continuo di raccolta dei dati, garantendo dati sempre aggiornati senza intervento manuale.

Il sistema utilizza un **Job Schedulato**:
*   **Trigger**: Il Job si attiva automaticamente ogni **60 secondi**.
*   **Integrazione**: Interroga le API di *Open-Meteo* per recuperare le condizioni atmosferiche attuali di un set di città italiane (Palermo, Milano, Roma, Torino, Napoli).
*   **Salvataggio**: Ogni singola lettura viene mappata in un'entità JPA e persistita nel database relazionale H2, creando uno storico delle misurazioni.

### Elaborazione delle Medie
Quando un client effettua una richiesta REST, il sistema esegue un'elaborazione dinamica:
*   **Query**: Il servizio recupera dal database tutti i record associati alla città richiesta.
*   **Analisi Statistica**: Attraverso le **Java Streams**, il sistema calcola la media aritmetica di:
    *   **Temperatura** (°C)
    *   **Velocità del vento** (km/h)

### Configurazione
L'elenco delle città monitorate non è hard-coded, ma è gestito esternamente tramite il file `src/main/resources/application.properties`, rendendo il sistema facilmente scalabile.

---

## Guida all'avvio

Il progetto include un Dockerfile 

```bash
# 1.Compilazione del progetto e generazione del JAR
./mvnw clean package

# 2.Build dell'immagine Docker
docker build -t meteo-api-image .

# 3.Esecuzione del container
docker run -p 8080:8080 --name meteo-service-container meteo-api-image

