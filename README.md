# SearchHub

A product search application built using Java, Spring Boot, MongoDB, React, and Bootstrap.

The application allows users to search products by name, filter by category, and navigate through paginated results.

## Tech Stack

**Backend**
- Java 21
- Spring Boot
- Spring Data MongoDB
- MongoDB
- Maven
- JUnit 5 and Mockito

**Frontend**
- React
- Vite
- JavaScript
- Bootstrap
- Vitest
- React Testing Library

## Features

- Search products using partial name matching.
- Filter products by category (TOOLS, OFFICE, ELECTRONICS).
- Display only active products.
- Server-side pagination.
- Sort products by name.
- Display total matching products and total pages.
- Responsive UI for desktop and mobile.
- Input validation and error handling.

## Project Structure

```text
searchhub/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── services/
│   │   ├── test/
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── package.json
│   └── vite.config.js
│
└── README.md
```

## Prerequisites

- Java 21
- Node.js 22 or later
- MongoDB running locally
- Maven (or use the included Maven wrapper)

## Running the Application

### 1. Start MongoDB

Make sure MongoDB is running on:

`mongodb://localhost:27017`

The application uses the `searchhub` database.

### 2. Start Backend

Open a terminal:

```bash
cd backend
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend starts at:

`http://localhost:8080`

On the first run, the application inserts 50,007 sample products if the products collection is empty.

### 3. Start Frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Open:

`http://localhost:5173`

## API

### Search Products

**Endpoint:** `GET /api/products/search`

| Parameter | Default | Description |
|---|---|---|
| q | Empty | Product name search |
| category | Empty | Product category |
| page | 0 | Page number |
| size | 20 | Number of results per page |

Example request:

```http
GET /api/products/search?q=drill&category=TOOLS&page=0&size=20
```

Example response:

```json
{
  "items": [
    {
      "id": "FIX-001",
      "name": "Alpha Drill",
      "category": "TOOLS",
      "priceCents": 10000
    }
  ],
  "page": 0,
  "size": 20,
  "total": 1,
  "totalPages": 1
}
```

## Running Tests

### Backend Tests

```powershell
cd backend
.\mvnw.cmd test
```

### Frontend Tests

```bash
cd frontend
npx vitest run
```

### Frontend Build

```bash
npm run build
```

### Frontend Lint

```bash
npm run lint
```

## Notes

- Product prices are stored in cents.
- Search and pagination are handled by the backend.
- MongoDB indexes are created for search and sorting.
- The application does not include authentication or admin functionality.

## AI Usage and Verification

AI tools: ChatGPT was used for implementation guidance, code review, and debugging.

Verification performed:
- Backend automated tests using Maven.
- Frontend automated tests using Vitest.
- Frontend production build.
- ESLint checks.
- Manual API and UI testing.