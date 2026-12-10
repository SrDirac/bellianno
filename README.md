# Bellianno

Tienda de ropa. El proyecto está dividido en dos partes:

| Carpeta | Tecnología | Puerto |
|---|---|---|
| `frontend/` | Angular 22 (Angular CLI, router) | 4200 |
| `backend/` | Spring Boot (Spring Web, DevTools), Java 21 | 8080 |

## Requisitos

- Node.js LTS (`node -v`)
- JDK 17 o superior (`java -version`)
- Git

## Arrancar el front-end

```bash
cd frontend
npm install
npm start
```

Abrir http://localhost:4200

## Arrancar el back-end

```bash
cd backend
./mvnw spring-boot:run
```

Comprobar que responde: http://localhost:8080/api/estado

## Estructura

```
bellianno/
├── frontend/          aplicación Angular
├── backend/           API Spring Boot
│   └── src/main/java/com/bellianno/backend/
│       ├── BackendApplication.java
│       └── controller/EstadoController.java
├── README.md
└── .gitignore
```

## Autor

Agustin Sarrate
