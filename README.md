# 📦 Sistema de Inventario de Productos

API REST desarrollada con **Spring Boot 3.5.6** siguiendo los principios **SRP**, **KISS** y **DRY**.

## 🚀 Tecnologías Utilizadas

- ☕ **Java 25**
- 🍃 **Spring Boot 3.5.6**
- 🗄️ **JPA/Hibernate**
- 🐬 **MySQL** (Base de datos: `db_inventario`)
- 📦 **Lombok**
- 📚 **Swagger/OpenAPI**
- 🔧 **Maven**

## 📁 Arquitectura

```
src/main/java/com/adso/inventario/
├── controller/          # Endpoints REST API
│   └── ProductoController.java
├── service/            # Lógica de negocio
│   └── ProductoService.java
├── repository/         # Acceso a datos
│   └── ProductoRepository.java
├── producto/           # Entidades
│   └── Producto.java
└── InventarioApplication.java
```

## 🎯 Endpoints Disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/v1/producto` | Crear producto |
| `GET` | `/api/v1/producto` | Listar todos los productos |
| `GET` | `/api/v1/producto/{id}` | Obtener producto por ID |
| `PUT` | `/api/v1/producto/{id}` | Actualizar producto |
| `DELETE` | `/api/v1/producto/{id}` | Eliminar producto |

## 📊 Modelo de Datos - Producto

```json
{
  "id": 1,
  "nombre": "Laptop HP",
  "descripcion": "Laptop HP Pavilion 15.6 pulgadas",
  "precio": 899.99,
  "cantidad": 15,
  "categoria": "Electrónica",
  "proveedor": "HP Store"
}
```

## ⚙️ Configuración Local

### Variables de Entorno

Crea un archivo `.env.properties` en la raíz del proyecto:

```properties
DB_HOST=localhost
DB_PORT=3306
DB_NAME=db_inventario
DB_USER=tu_usuario
DB_PASSWORD=tu_contraseña
```

### Ejecutar el Proyecto

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

## 🚂 Despliegue en Railway

### Variables de Entorno en Railway

Configura las siguientes variables en tu proyecto Railway:

```
DB_HOST=tu_host_mysql
DB_PORT=3306
DB_NAME=db_inventario
DB_USER=tu_usuario
DB_PASSWORD=tu_contraseña
```

### Comandos para Railway

Railway detectará automáticamente el proyecto Maven. Si necesitas configurar manualmente:

- **Build Command**: `./mvnw clean package -DskipTests`
- **Start Command**: `java -jar target/inventario-0.0.1-SNAPSHOT.jar`

## 📚 Documentación Swagger

Accede a la documentación interactiva de la API:

```
http://localhost:8080/swagger-ui-custom.html
```

En producción:
```
https://tu-dominio.railway.app/swagger-ui-custom.html
```

## ✅ Principios Aplicados

- **SRP (Single Responsibility Principle)**: Cada clase tiene una única responsabilidad
  - Controller: Manejo de peticiones HTTP
  - Service: Lógica de negocio
  - Repository: Acceso a datos
  - Entity: Modelo de datos

- **KISS (Keep It Simple, Stupid)**: Código simple y directo

- **DRY (Don't Repeat Yourself)**: Reutilización mediante JpaRepository y Lombok

## 🧪 Probar la API

### Crear un producto

```bash
curl -X POST http://localhost:8080/api/v1/producto \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop HP",
    "descripcion": "Laptop HP Pavilion 15.6 pulgadas",
    "precio": 899.99,
    "cantidad": 15,
    "categoria": "Electrónica",
    "proveedor": "HP Store"
  }'
```

### Listar todos los productos

```bash
curl http://localhost:8080/api/v1/producto
```

## 📝 Notas

- Hibernate creará automáticamente la tabla `producto` en la base de datos
- CORS habilitado para permitir peticiones desde cualquier origen
- Lombok reduce el código boilerplate (getters, setters, constructores)

---

¡Proyecto listo para desplegar! 🎉

