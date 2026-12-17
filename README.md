# Online Business School Backend

A Spring Boot backend for an online business school. The project uses Java, Maven, and MySQL.

## Development workflow

- Use one branch and one pull request per focused change.
- Open pull requests against `main`.
- Fill in the pull request template. Explain what changed, why it changed, and how you tested it.
- Tick only the boxes that apply and that you have verified. If you didn't run any tests, say why.


## API DTOs

The `/api/accounts`, `/api/administrators`, `/api/courses` and `/api/teachers`
endpoints use separate request and response records in the `dto` package.
Repositories still use JPA entities. URLs, CRUD methods and scalar JSON field
names remain unchanged.

- Accounts accept `email` and `password_hash`. Responses contain `account_id`,
  `email` and `roles`, never `password_hash`. Requests cannot assign roles or IDs.
  Password hashing/authentication is not implemented by this DTO change:
  `password_hash` retains the existing API contract and must contain a hash,
  not a plaintext password.
- Administrators accept `name`, `phone_number` and optional `account_id`.
- Teachers accept `name`, `phone_number`, `subject`, `country` and optional
  `account_id`.
- Courses accept `course_code`, `title`, `description`, `duration`, `price`,
  `image_url`, `duration_unit` and optional `teacher_id`, `admin_id`, `teacher_ids`.
  `title`, `description`, `duration` and `price` are required.

**Relationship payload change:** relations are now numeric IDs, not nested
entities. Administrator/teacher `account_id` is a number; course `teacher` and
`teachers` are replaced by `teacher_id` and `teacher_ids`. Responses use the
same ID representation and include the resource's own ID.
Unknown referenced IDs return `400`; invalid request fields also return `400`.
Missing resources return `404`, database conflicts return `409`.
On `PUT`, omitted/null optional relations are cleared; omitted/null `teacher_ids`
becomes an empty set. Use existing IDs from the corresponding endpoints.

Example course request:

```json
{
  "course_code": "JAVA",
  "title": "Java basics",
  "description": "Introduction to Java",
  "duration": 10,
  "duration_unit": "hours",
  "price": 100,
  "teacher_id": 1,
  "admin_id": 1,
  "teacher_ids": [1]
}
```

Run the controller DTO tests without a database:

```powershell
.\mvnw.cmd "-Dtest=DtoControllerTest" test
```

The project targets Java 25. On a machine with only Java 21, the DTO tests can
also run with `.\mvnw.cmd "-Djava.version=21" "-Dtest=DtoControllerTest" test`.
These tests use MockMvc and mocked repositories; they do not verify MySQL
persistence or Flyway migrations.

## Course modules

`GET /courses/{courseId}/modules` returns the course's modules ordered by
`sequenceNumber` ascending. Each module contains `id`, `title`, `description`
and `sequenceNumber`. An existing course without modules returns `200` with
`[]`; a missing course returns `404`.

Run the integration tests with Java 25 and the configured MySQL database:

```powershell
.\mvnw.cmd "-Dtest=CourseModuleControllerIntegrationTest" test
```

## Flyway migrations

- Flyway is configured to manage database changes.
- Do not modify V1__init.sql after it has been applied to a database.
- Add the next change as a new file in src/main/resources/db/migration/,
  for example V2__add_description.sql.
- Build and restart the application. Flyway will apply the new migration
  to the configured database and record it in the history table.
- Use a new version number for each later change, such as V3, V4, and so on.


## Docker

Docker Compose runs two containers: the Spring Boot app and a MySQL database.
You need Docker Desktop installed and running before you start.

### Set up your environment

Create a file named `.env` in the project folder, next to `docker-compose.yml`.
Add these values and replace the example passwords with your own:

```dotenv
MYSQL_ROOT_PASSWORD=replace_with_a_root_password
DOCKER_DB_USER=school_user
DOCKER_DB_PASSWORD=replace_with_a_database_password
```

Docker Compose reads this file and passes the settings to the containers.
The `.env` file is ignored by Git. Keep your passwords out of commits.

### Start the app and database

Run this command from the project folder:

```powershell
docker compose up --build -d
```

The app waits for MySQL to be ready before it starts. On a new, empty database,
Flyway runs `V1__init.sql` to create the tables. Later starts apply any new migrations.
The migration creates tables but does not add sample data.

The app listens at `http://localhost:8080`. To connect with a database tool, use:

- Host: `localhost`
- Port: `3307`
- Database: `online_business_school_flyway`
- Username and password: the `DOCKER_DB_USER` and `DOCKER_DB_PASSWORD` values in `.env`

Inside the Docker network, the app connects to `school-database:3306`.

### Check logs and stop the containers

Check the container status and app logs:

```powershell
docker compose ps -a
docker compose logs --tail=100 online-school-backend
```

Stop and remove the containers:

```powershell
docker compose down
```

The database is stored in a named volume, so its data stays when you remove the
containers. Running `docker compose up --build -d` starts them again with the same data.
Do not add `-v` to `docker compose down` unless you want to delete the database volume
and all its data.

Changing passwords in `.env` does not update users in an existing database volume.
Use the existing passwords or update the users in MySQL first.
