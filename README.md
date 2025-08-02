# Golf Club API

This is a Spring Boot REST API for managing golf club members and tournaments. It supports creating, updating, deleting, and searching for members and tournaments.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Docker & Docker Compose

## How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/golfclub-api.git
cd golfclub-api
```

### 2. Run with Docker

Make sure Docker is installed and running, then:

```bash
docker compose up --build
```

The API will be accessible at:

```
http://localhost:8080
```

---

## Example Endpoints

| Method | Endpoint                                      | Description                            |
|--------|-----------------------------------------------|----------------------------------------|
| GET    | `/api/members`                                | Get all members                        |
| POST   | `/api/members`                                | Create a new member                    |
| GET    | `/api/tournaments`                            | Get all tournaments                    |
| POST   | `/api/tournaments`                            | Create a new tournament                |
| POST   | `/api/tournaments/{tournamentId}/members/{memberId}` | Add a member to a tournament |
| GET    | `/api/members/search?name=John`               | Search members by name                 |

---

## Notes

- MySQL is containerized.
- Spring Boot auto-creates the `golfclub` database.
- Port `8080` is used for the API.
