# Officina API

API REST realizzata con **Quarkus** per gestire i veicoli presenti in un'officina.
Ogni ingresso di un veicolo è un *servizio* con il proprio stato e le proprie date, così si ottengono storico e presenze per giorno.

## Tecnologie

- Java 21, Quarkus (REST Jackson)
- Hibernate ORM con Panache
- PostgreSQL
- Apache POI (export Excel)

## Database

1. Crea un database PostgreSQL vuoto (es. `officina`).
2. Esegui lo script `database.sql`, che crea le tabelle `proprietario`, `veicolo` e `servizio`.

## Configurazione

In `src/main/resources/application.properties` imposta URL, utente e password del database:

```properties
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/officina
quarkus.datasource.username=postgres
quarkus.datasource.password=la_tua_password
```

Il nome nell'URL deve coincidere con quello del database creato.

## Avvio

```
./mvnw quarkus:dev
```

L'applicazione risponde su `http://localhost:8080`.

## API

| Metodo | Indirizzo | Descrizione |
|---|---|---|
| POST | `/veicoli` | Nuovo veicolo (stato `arrivato`) |
| GET | `/veicoli/presenti` | Veicoli presenti in officina ora |
| GET | `/veicoli/presenti/{giorno}` | Veicoli presenti il giorno indicato (`AAAA-MM-GG`) |
| GET | `/veicoli/{targa}/storico` | Storico di un veicolo |
| GET | `/veicoli/presenti/excel` | Esporta i presenti in un file Excel |
| PUT | `/servizi/{id}/stato` | Modifica lo stato di un servizio |

Esempio di corpo per `POST /veicoli`:

```json
{ "targa": "AB123CD", "nome": "Mario", "cognome": "Rossi" }
```

Esempio di corpo per `PUT /servizi/{id}/stato`:

```json
{ "stato": "accettato" }
```

## Stati e vincoli

Gli stati si possono cambiare solo in ordine:

`arrivato` → `accettato` → `in_lavorazione` → `pronto` → `ritirato`

- `in_lavorazione` registra la data di inizio lavorazione, `pronto` quella di fine, `ritirato` quella di ritiro.
- Non si può saltare uno stato né modificare un servizio già ritirato.
- Un veicolo non può avere due servizi aperti contemporaneamente. Dopo il ritiro può rientrare con un nuovo servizio.