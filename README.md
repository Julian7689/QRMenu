# QRMenu - Sistema de Gestión de Restaurante

**QRMenu** es una aplicación web integral para la gestión de restaurantes, permitiendo a los clientes acceder a menús mediante códigos QR y facilitando la administración completa del negocio.

## 📋 Descripción General

QRMenu es un proyecto full-stack que combina un **backend robusto en Spring Boot** con un **frontend moderno en Next.js/React**. El sistema permite:

- 📱 Visualización de menús mediante códigos QR
- 🏪 Gestión completa de productos y menú
- 👥 Administración de usuarios y permisos
- 📦 Control de inventario
- 🛒 Gestión de pedidos
- 💰 Sistema de caja registradora
- 📊 Dashboard de analytics

## 🏗️ Arquitectura del Proyecto

```
QRMenu/
├── backend/                  # API REST en Spring Boot
│   └── backend/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/frankenstein/
│       │   │   └── resources/
│       │   └── test/
│       ├── build.gradle      # Gradle configuration
│       └── gradlew           # Gradle wrapper
│
└── frontend/                 # Aplicación Next.js
    └── frontend/
        ├── app/
        │   ├── components/restaurant/
        │   │   ├── menu/
        │   │   ├── orders/
        │   │   ├── products/
        │   │   ├── inventory/
        │   │   ├── cash-register/
        │   │   ├── dashboard/
        │   │   ├── customer-view/
        │   │   ├── users/
        │   │   └── shared/
        │   ├── hooks/
        │   ├── lib/
        │   ├── types/
        │   └── styles/
        ├── public/
        ├── package.json
        └── tsconfig.json
```

## 🛠️ Stack Tecnológico

### Backend
- **Framework:** Spring Boot 3.5.7
- **Java:** Version 17
- **Database:** PostgreSQL
- **Build Tool:** Gradle
- **ORM:** JPA (Java Persistence API)
- **Librerías:** 
  - Lombok (para reducir boilerplate)
  - ZXing (generación de códigos QR)
  - Spring Data JPA

### Frontend
- **Framework:** Next.js 16.0.1
- **React:** 19.2.0
- **TypeScript:** 5.0+
- **Styling:** Tailwind CSS 4
- **UI Components:** Componentes customizados con Shadcn/UI
- **Icons:** Lucide React

## 🚀 Características Principales

### 👨‍💼 Panel Administrativo
- **Dashboard:** Vista general de operaciones
- **Gestión de Menú:** CRUD de productos y categorías
- **Inventario:** Control de stock
- **Pedidos:** Seguimiento de órdenes
- **Caja Registradora:** Sistema de ventas
- **Usuarios:** Gestión de empleados y permisos

### 🧑‍🤝‍🧑 Vista del Cliente
- Acceso mediante código QR
- Visualización de menú interactivo
- Realizar pedidos
- Historial de órdenes

## 📦 Instalación y Configuración

### Requisitos Previos
- Java 17 o superior
- Node.js 18+ y pnpm
- PostgreSQL 12+
- Git

### Backend Setup

```bash
cd backend/backend

# Configurar base de datos en application.properties
# spring.datasource.url=jdbc:postgresql://localhost:5432/qrmenu
# spring.datasource.username=postgres
# spring.datasource.password=tu_password

# Build del proyecto
./gradlew build

# Ejecutar en desarrollo
./gradlew bootRun
```

El backend estará disponible en `http://localhost:8080`

### Frontend Setup

```bash
cd frontend/frontend

# Instalar dependencias
pnpm install

# Configurar variables de entorno
# Crear archivo .env.local con:
# NEXT_PUBLIC_API_URL=http://localhost:8080/api

# Ejecutar en desarrollo
pnpm dev

# Build de producción
pnpm build
pnpm start
```

El frontend estará disponible en `http://localhost:3000`

## 🔧 Configuración

### Variables de Entorno - Backend
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/qrmenu
spring.datasource.username=postgres
spring.datasource.password=password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect

# Server
server.port=8080
server.servlet.context-path=/api
```

### Variables de Entorno - Frontend
```env
NEXT_PUBLIC_API_URL=http://localhost:8080/api
```

## 📁 Estructura de Componentes Frontend

```
components/restaurant/
├── menu/              # Gestión del menú
├── orders/            # Gestión de pedidos
├── products/          # Gestión de productos
├── inventory/         # Control de inventario
├── cash-register/     # Sistema de caja
├── dashboard/         # Panel principal
├── customer-view/     # Vista del cliente
├── users/             # Gestión de usuarios
└── shared/            # Componentes compartidos
```

## 🔌 API Endpoints (Ejemplos)

- `GET /api/menu` - Obtener menú
- `GET /api/products` - Listar productos
- `GET /api/orders` - Listar pedidos
- `POST /api/orders` - Crear pedido
- `GET /api/users` - Listar usuarios
- `POST /api/generate-qr` - Generar código QR

## 📊 Scripts Disponibles

### Frontend
```bash
pnpm dev      # Iniciar servidor de desarrollo
pnpm build    # Build de producción
pnpm start    # Iniciar servidor de producción
pnpm lint     # Ejecutar ESLint
```

### Backend
```bash
./gradlew bootRun      # Ejecutar en desarrollo
./gradlew build        # Build del proyecto
./gradlew test         # Ejecutar tests
```

## 🧪 Testing

### Backend
```bash
./gradlew test
```

### Frontend
```bash
pnpm test
```

## 📝 Licencia

Este proyecto es privado.

## 👥 Contribuidores

- Julian7689 (Owner)

## 🐛 Reporte de Bugs

Para reportar bugs o sugerir features, por favor abre un issue en el repositorio.

---

**Última actualización:** Noviembre 2025
