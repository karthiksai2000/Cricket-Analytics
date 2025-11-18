<div align="center">

# 🏏 Mahotsav Cricket Championship Qualifier

A comprehensive Spring Boot application for managing the Mahotsav Cricket Championship, handling team registrations, player management, and tournament scheduling with real-time updates.

---

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white" alt="Hibernate" />
  <br />
  <img src="https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=Spring-Security&logoColor=white" alt="Spring Security" />
  <img src="https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger" />
  <img src="https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5" />
</p>

<p>
  <a href="#-features">Features</a> •
  <a href="#-tech-stack">Tech Stack</a> •
  <a href="#-getting-started">Quick Start</a> •
  <a href="#-api-endpoints">API Docs</a> •
  <a href="#-database-schema">Database</a>
</p>

</div>

---

## ✨ Features

### 🏆 Team Management
- **Institute-wise Registration**
  - Register teams from VFSTR, VLITS, and VPC institutes
  - Unique team naming and validation
  - Automatic institute verification
  - Team captain and vice-captain assignment

- **Team Operations**
  - CRUD operations for teams
  - Team search and filtering
  - Export team rosters
  - Team statistics and performance metrics

### 👥 Player Management
- **Player Registration**
  - Register 13-15 players per team
  - Unique player identification
  - Academic details tracking
  - Contact information management

- **Player Details**
  - Name and registration number
  - Academic year, branch, and section
  - Player statistics and performance history
  - Role specialization (Batsman, Bowler, All-rounder, Wicket-keeper)

### 🏟️ Tournament Management
- **Pool System**
  - Automatic pool generation (batches of 8 teams)
  - Balanced team distribution
  - Pool-based match scheduling
  - Promotion and relegation tracking

- **Match Management**
  - Automated fixture generation
  - Real-time score updates
  - Match statistics and results
  - Player performance tracking

### 📊 Administrative Tools
- **User Management**
  - Role-based access control
  - Admin and organizer dashboards
  - User activity logging
  - Audit trails

- **Reporting**
  - Team and player statistics
  - Match results and standings
  - Tournament progress reports
  - Exportable data formats (PDF, Excel, CSV)

---

## 🛠️ Tech Stack

### Core Components
| Component | Technology |
|-----------|------------|
| **Backend Framework** | Spring Boot 3.1.0 |
| **Java Version** | Java 17 (LTS) |
| **Build Tool** | Apache Maven 3.8.6+ |
| **Database** | MySQL 8.0+ |
| **ORM** | Hibernate 6.2.0 |
| **API Documentation** | Springdoc OpenAPI 2.0 |
| **Testing** | JUnit 5, Mockito, Testcontainers |

### Dependencies
| Dependency | Purpose |
|------------|---------|
| Spring Data JPA | Database access |
| Spring Web | RESTful web services |
| Spring Validation | Request validation |
| Spring Security | Authentication & Authorization |
| Lombok | Boilerplate reduction |
| MapStruct | Object mapping |
| Spring Boot Actuator | Application monitoring |
| Flyway | Database migration |
| Spring Cache | Caching for better performance |
| Spring Batch | Batch processing for reports |

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- MySQL 8.0+ server
- Maven 3.8.6 or later
- Git (for version control)
- (Optional) Docker for containerized deployment

### Installation Guide

1. **Clone the Repository**
   ```bash
   git clone [your-repository-url]
   cd cricket-championship
   ```

2. **Database Setup**
   ```sql
   CREATE DATABASE cricket_championship;
   CREATE USER 'cricket_user'@'localhost' IDENTIFIED BY 'secure_password';
   GRANT ALL PRIVILEGES ON cricket_championship.* TO 'cricket_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Configure Application**
   Create `application-local.yml` in `src/main/resources/`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/cricket_championship
       username: cricket_user
       password: secure_password
     jpa:
       hibernate:
         ddl-auto: validate
     flyway:
       enabled: true
   ```

4. **Build the Application**
   ```bash
   # For development (with H2)
   mvn clean install -DskipTests
   ```

5. **Run the Application**
   ```bash
   # Development profile (default)
   mvn spring-boot:run -Dspring-boot.run.profiles=local
   ```

6. **Access the Application**
   - API Documentation: `http://localhost:8080/swagger-ui.html`
   - Health Check: `http://localhost:8080/actuator/health`
   - Base URL: `http://localhost:8080/api`

---

## 📚 API Endpoints

### Teams
| Method | Endpoint | Description | Authentication |
|--------|----------|-------------|----------------|
| GET    | `/api/teams` | List all teams | Public |
| POST   | `/api/teams` | Create new team | ROLE_ADMIN |
| GET    | `/api/teams/{id}` | Get team by ID | Public |
| PUT    | `/api/teams/{id}` | Update team | ROLE_ADMIN |
| DELETE | `/api/teams/{id}` | Delete team | ROLE_ADMIN |
| GET    | `/api/teams/institute/{institute}` | Get teams by institute | Public |

### Players
| Method | Endpoint | Description | Authentication |
|--------|----------|-------------|----------------|
| GET    | `/api/players` | List all players | Public |
| POST   | `/api/players` | Add new player | ROLE_ADMIN |
| GET    | `/api/players/{id}` | Get player by ID | Public |
| PUT    | `/api/players/{id}` | Update player | ROLE_ADMIN |
| GET    | `/api/teams/{teamId}/players` | Get players by team | Public |
| GET    | `/api/players/search` | Search players | Public |

### Tournament
| Method | Endpoint | Description | Authentication |
|--------|----------|-------------|----------------|
| GET    | `/api/tournament/pools` | View pools | Public |
| POST   | `/api/tournament/generate-pools` | Generate pools | ROLE_ADMIN |
| GET    | `/api/tournament/fixtures` | View fixtures | Public |
| POST   | `/api/tournament/fixtures/generate` | Generate fixtures | ROLE_ADMIN |
| GET    | `/api/tournament/standings` | View standings | Public |

---

## 📊 Database Schema

### Entity Relationship Diagram
```mermaid
erDiagram
    TEAM ||--o{ PLAYER : has
    TEAM ||--o{ MATCH : home_team
    TEAM ||--o{ MATCH : away_team
    POOL ||--o{ TEAM : contains
    INSTITUTE ||--o{ TEAM : belongs_to
    
    TEAM {
        Long id PK
        String name
        String logoUrl
        String captainName
        String viceCaptainName
        Integer totalMatches
        Integer matchesWon
        Integer matchesLost
        Integer matchesDrawn
        Float netRunRate
        Integer points
        Institute institute
        Pool pool
    }
    
    PLAYER {
        Long id PK
        String name
        String registrationNumber
        String email
        String phone
        String academicYear
        String branch
        String section
        String role
        Integer matchesPlayed
        Integer runsScored
        Integer wicketsTaken
        Team team
    }
    
    MATCH {
        Long id PK
        Date matchDate
        String venue
        Team team1
        Team team2
        Integer team1Score
        Integer team2Score
        Team winner
        String status
        Pool pool
    }
    
    POOL {
        Long id PK
        String name
        Integer maxTeams
    }
    
    INSTITUTE {
        Long id PK
        String name
        String code
    }
```

### Tables
1. **teams**
   - id (PK), name, logo_url, captain_name, vice_captain_name
   - total_matches, matches_won, matches_lost, matches_drawn
   - net_run_rate, points, institute_id (FK), pool_id (FK)

2. **players**
   - id (PK), name, registration_number, email, phone
   - academic_year, branch, section, role
   - matches_played, runs_scored, wickets_taken, team_id (FK)

3. **matches**
   - id (PK), match_date, venue
   - team1_id (FK), team2_id (FK)
   - team1_score, team2_score, winner_id (FK), status, pool_id (FK)

4. **pools**
   - id (PK), name, max_teams

5. **institutes**
   - id (PK), name, code

---

## 🧪 Testing

### Running Tests
```bash
# Run all tests
mvn test

# Run integration tests only
mvn test -Pintegration-test

# Run with coverage report
mvn clean test jacoco:report
```

### Test Coverage
- **Unit Tests**: 80%+ coverage
- **Integration Tests**: API endpoints and database operations
- **Security Tests**: Role-based access control
- **Performance Tests**: Load testing with JMeter

---

## 🚀 Deployment

### Docker Deployment
```bash
# Build the application
mvn clean package -DskipTests

# Build the Docker image
docker build -t cricket-championship .

# Run the container
docker run -d -p 8080:8080 --name cricket-app cricket-championship
```

### Environment Variables
```properties
SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/cricket_championship
SPRING_DATASOURCE_USERNAME=db_user
SPRING_DATASOURCE_PASSWORD=db_password
SPRING_PROFILES_ACTIVE=prod
```

---

## 🤝 Contributing

We welcome contributions! Here's how you can help:

1. **Report Bugs**
   - Check existing issues before creating a new one
   - Provide detailed reproduction steps

2. **Suggest Enhancements**
   - Open an issue to discuss your ideas
   - Follow the project's coding standards

3. **Submit Pull Requests**
   - Fork the repository
   - Create a feature branch
   - Add tests for new functionality
   - Submit a pull request with a clear description

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 📧 Contact

Project Maintainer: [Your Name]  
Email: [your.email@example.com](mailto:your.email@example.com)  
GitHub: [@yourusername](https://github.com/yourusername)

---

## 🙏 Acknowledgments

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Hibernate ORM](https://hibernate.org/)
- [MySQL](https://www.mysql.com/)
- [Springdoc OpenAPI](https://springdoc.org/)
- [Maven](https://maven.apache.org/)
