# Pastry API

A simple REST API for managing pastry shop ingredients, built with Java and Spring Boot.

This project is a demonstration of a simple backend API following Domain-Driven Design (DDD) principles, SOLID, and Clean Code. It provides basic CRUD (Create, Read, Update, Delete) functionality for ingredients.

## Technologies Used

- **Language:** Java 17
- **Framework:** Spring Boot 3
- **Build Tool:** Maven
- **Database:** SQLite
- **Containerization:** Docker

## Project Structure

The project follows a simple layered architecture:

- `controller`: Handles the API endpoints and HTTP requests/responses.
- `service`: Contains the core business logic.
- `repository`: Manages data access and interaction with the database using JDBC.
- `model`: Defines the core domain object (`Ingredient`).
- `dto`: (Data Transfer Object) Defines the data structure for API communication.
- `config`: Handles database configuration and initialization.

## API Endpoints

All endpoints are available under the base path `/api/ingredients`.

| Method | Endpoint                 | Description                               |
|--------|--------------------------|-------------------------------------------|
| `POST` | `/`                      | Creates a new ingredient.                 |
| `GET`    | `/`                      | Retrieves a list of all ingredients.      |
| `GET`    | `/{id}`                  | Retrieves a single ingredient by its UUID.|
| `PUT`    | `/{id}`                  | Updates an existing ingredient.           |
| `DELETE` | `/{id}`                  | Deletes an ingredient by its UUID.        |

### Ingredient JSON Body

```json
{
  "name": "All-Purpose Flour",
  "brand": "Gold Medal",
  "price": 4.99,
  "status": true,
  "observations": "Keep in a dry, cool place."
}
```
*Note: The `guid` is generated automatically by the server upon creation.*

## How to Run the Application

### Locally with Maven

1.  **Prerequisites:**
    - Java 17 or later installed.
    - Apache Maven installed.

2.  **Clone the repository (or ensure you have the files).**

3.  **Build and Run:**
    Open a terminal in the project's root directory and run the following Maven command:

    ```bash
    mvn spring-boot:run
    ```

### With Docker

1.  **Prerequisites:**
    - Docker installed and running.

2.  **Build the Docker Image:**
    Open a terminal in the project's root directory and run:
    ```bash
    docker build -t pastry-api .
    ```

3.  **Run the Docker Container:**
    Once the image is built, run the following command to start the container:
    ```bash
    docker run -p 8080:8080 --name pastry-container -v "%cd%/database:/app/database" pastry-api
    ```
    - `-p 8080:8080`: Maps port 8080 from the container to port 8080 on your local machine.
    - `--name pastry-container`: Assigns a name to the container for easier management.
    - `-v "%cd%/database:/app/database"`: (Optional) Mounts a local `database` directory to persist the SQLite database file outside the container.

4.  **Access the API:**
    The application will start on `http://localhost:8080`. You can now use a tool like Postman or `curl` to interact with the API endpoints listed above. The SQLite database file (`pastry_shop.db`) will be created automatically in the project's root directory.
