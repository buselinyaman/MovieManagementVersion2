# Movie Management System

A full-stack movie management application developed with Spring Boot, React and PostgreSQL.

---

## Features

- Movie CRUD operations
- Category CRUD operations
- Classification management
- PDF report generation
- Image upload and display
- Responsive modern UI
- REST API architecture

---

## Technologies

### Backend
- Java
- Spring Boot
- PostgreSQL
- JPA / Hibernate
- Gradle

### Frontend
- React
- Vite
- Axios
- React Bootstrap
- Bootstrap CSS

---

## Project Structure

```text
backend/
frontend/
```

## Run Backend

```bash
cd backend
./gradlew bootRun
```

---

## Run Frontend

```bash
cd frontend
npm install
npm run dev
```

---

## API Endpoints

### Movies

| GET | `/movie/all` |
| GET | `/movie/get/{id}` |
| POST | `/movie/add` |
| PUT | `/movie/update/{id}` |
| DELETE | `/movie/delete/{id}` |
| POST | `/movie/upload` |
| GET | `/movie/image/{fileName}` |
| GET | `/movie/pdf` |

### Categories

| GET | `/category/all` |
| GET | `/category/get/{id}` |
| POST | `/category/add` |
| PUT | `/category/update/{id}` |
| DELETE | `/category/delete/{id}` |
| GET | `/category/pdf` |


### Classifications

| GET | `/classification/all` |
| GET | `/classification/get/{id}` |
| POST | `/classification/add` |
| PUT | `/classification/update/{id}` |
| DELETE | `/classification/delete/{id}` |
| GET | `/classification/pdf` |

### Reports

| GET | `/report/all` |

## Developed By

Buse Selin Yaman
