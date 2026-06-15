# Country Land Route Service

Spring Boot service that calculates the shortest land route between two countries using border data from [mledoze/countries](https://github.com/mledoze/countries).

## Prerequisites

- JDK 17 or newer
- Maven 3.9+ (or use the included Maven Wrapper)

## Build

```bash
./mvnw clean package
```

On Windows:

```cmd
mvnw.cmd clean package
```

## Run

```bash
./mvnw spring-boot:run
```

The application starts on port `8080` and downloads country data from GitHub at startup.

## API

### Find a land route

```
GET /routing/{origin}/{destination}
```

Countries are identified by their ISO 3166-1 alpha-3 code (`cca3`).

**Example — Czech Republic to Italy:**

```bash
curl http://localhost:8080/routing/CZE/ITA
```

Response:

```json
{"route":["CZE","AUT","ITA"]}
```

**Example — no land crossing:**

```bash
curl -i http://localhost:8080/routing/CZE/ISL
```

Response: `HTTP 400 Bad Request`

## Configuration

| Property | Default | Description |
|----------|---------|-------------|
| `countries.data.url` | `https://raw.githubusercontent.com/mledoze/countries/master/countries.json` | Source of country border data |
| `server.port` | `8080` | HTTP port |

## Algorithm

At startup the service builds an undirected graph where vertices are countries and edges represent shared land borders. Route lookup uses **Breadth-First Search (BFS)**, which finds the shortest path (fewest border crossings) in O(V + E) time.

## Tests

```bash
./mvnw test
```

Tests use a local JSON fixture and do not require network access.
