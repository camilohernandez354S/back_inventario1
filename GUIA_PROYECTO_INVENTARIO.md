# 📦 Guía Completa: Sistema de Inventario de Productos

## 🎯 Descripción del Proyecto

Sistema de gestión de inventario de productos desarrollado con **Spring Boot 3.3.1**, siguiendo los principios **SRP**, **KISS** y **DRY**.

**Arquitectura**: MVC con separación de capas (Controller, Service, Repository, Entity)

---

## 📁 Estructura de Carpetas

```
inventario/
├── .mvn/                           (carpeta Maven wrapper - copiar del proyecto original)
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── inventario/
│   │   │           └── inventario/
│   │   │               ├── controller/
│   │   │               │   └── ProductoController.java
│   │   │               ├── producto/
│   │   │               │   └── Producto.java
│   │   │               ├── repository/
│   │   │               │   └── ProductoRepository.java
│   │   │               ├── service/
│   │   │               │   └── ProductoService.java
│   │   │               └── InventarioApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── inventario/
│                   └── inventario/
│                       └── InventarioApplicationTests.java
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

---

## 📄 Contenido de Cada Archivo

### 1. `pom.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>3.3.1</version>
		<relativePath/> <!-- lookup parent from repository -->
	</parent>
	<groupId>com.inventario</groupId>
	<artifactId>inventario</artifactId>
	<version>0.0.1-SNAPSHOT</version>
	<name>inventario</name>
	<description>Sistema de Inventario de Productos</description>
	<url/>
	<licenses>
		<license/>
	</licenses>
	<developers>
		<developer/>
	</developers>
	<scm>
		<connection/>
		<developerConnection/>
		<tag/>
		<url/>
	</scm>
	<properties>
		<java.version>21</java.version>
	</properties>
	<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-jpa</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-web</artifactId>
		</dependency>

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-devtools</artifactId>
			<scope>runtime</scope>
			<optional>true</optional>
		</dependency>
		<dependency>
			<groupId>com.h2database</groupId>
			<artifactId>h2</artifactId>
			<scope>runtime</scope>
		</dependency>
		<dependency>
			<groupId>com.mysql</groupId>
			<artifactId>mysql-connector-j</artifactId>
			<scope>runtime</scope>
		</dependency>
		<dependency>
			<groupId>org.projectlombok</groupId>
			<artifactId>lombok</artifactId>
			<optional>true</optional>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springdoc</groupId>
			<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
			<version>2.3.0</version>
		</dependency>
	</dependencies>

	<build>
		<plugins>
			<plugin>
				<groupId>org.apache.maven.plugins</groupId>
				<artifactId>maven-compiler-plugin</artifactId>
				<configuration>
					<annotationProcessorPaths>
						<path>
							<groupId>org.projectlombok</groupId>
							<artifactId>lombok</artifactId>
						</path>
					</annotationProcessorPaths>
				</configuration>
			</plugin>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
				<configuration>
					<excludes>
						<exclude>
							<groupId>org.projectlombok</groupId>
							<artifactId>lombok</artifactId>
						</exclude>
					</excludes>
				</configuration>
			</plugin>
		</plugins>
	</build>

</project>
```

---

### 2. `InventarioApplication.java`
**Ruta**: `src/main/java/com/inventario/inventario/InventarioApplication.java`

```java
package com.inventario.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventarioApplication.class, args);
	}

}
```

---

### 3. `Producto.java` (Entidad)
**Ruta**: `src/main/java/com/inventario/inventario/producto/Producto.java`

```java
package com.inventario.inventario.producto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "precio")
    private Double precio;

    @Column(name = "cantidad")
    private Integer cantidad;
    
    @Column(name = "categoria")
    private String categoria;

    @Column(name = "proveedor")
    private String proveedor;

}
```

**Atributos del Producto:**
1. ✅ `id` (Long) - Autogenerado
2. ✅ `nombre` (String)
3. ✅ `descripcion` (String)
4. ✅ `precio` (Double)
5. ✅ `cantidad` (Integer)
6. ✅ `categoria` (String)
7. ✅ `proveedor` (String)

---

### 4. `ProductoRepository.java`
**Ruta**: `src/main/java/com/inventario/inventario/repository/ProductoRepository.java`

```java
package com.inventario.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventario.inventario.producto.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
```

**Responsabilidad**: Acceso a datos (Principio SRP)

---

### 5. `ProductoService.java`
**Ruta**: `src/main/java/com/inventario/inventario/service/ProductoService.java`

```java
package com.inventario.inventario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventario.inventario.producto.Producto;
import com.inventario.inventario.repository.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public void createProducto(Producto producto){
        productoRepository.save(producto);
    }    

    public List<Producto> verProductos() {
        return productoRepository.findAll();
    }

    @Transactional
    public Producto buscarProductoId(Long id){
        return productoRepository.findById(id).orElse(null);
    }

    @Transactional
    public void eliminarProducto(Producto producto){
        productoRepository.delete(producto);
    }

    @Transactional
    public Producto actualizarProducto(Long id, Producto producto) {
        producto.setId(id);                 // asegura que se actualiza el recurso {id}
        return productoRepository.save(producto);
    }

}
```

**Responsabilidad**: Lógica de negocio (Principio SRP)

---

### 6. `ProductoController.java`
**Ruta**: `src/main/java/com/inventario/inventario/controller/ProductoController.java`

```java
package com.inventario.inventario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.inventario.inventario.producto.Producto;
import com.inventario.inventario.service.ProductoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v1/producto")
// @CrossOrigin(origins = "http://localhost:5173")
@CrossOrigin
public class ProductoController {
    @Autowired
    private ProductoService productoService;

    @PostMapping()
    public void createProducto(@RequestBody Producto producto) {
        productoService.createProducto(producto);
    }

    @GetMapping()
    public List<Producto> verProducto() {
        return productoService.verProductos();
    }    

    @GetMapping("/{id}")
    public Producto buscarProductoId(@PathVariable Long id){
        return productoService.buscarProductoId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id){
        Producto producto = productoService.buscarProductoId(id);
        if (producto != null) productoService.eliminarProducto(producto);
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return productoService.actualizarProducto(id, producto);
    }
}
```

**Responsabilidad**: Endpoints REST API (Principio SRP)

**Endpoints disponibles:**
- `POST /api/v1/producto` - Crear producto
- `GET /api/v1/producto` - Listar todos los productos
- `GET /api/v1/producto/{id}` - Obtener producto por ID
- `PUT /api/v1/producto/{id}` - Actualizar producto
- `DELETE /api/v1/producto/{id}` - Eliminar producto

---

### 7. `application.properties`
**Ruta**: `src/main/resources/application.properties`

```properties
#variables de entorno para el despliegue
spring.datasource.url = jdbc:mysql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}

#ejecucion variables de entorno local
# spring.config.import=optional:file:.env[.properties]
# spring.datasource.url = ${SPRING_DATASOURCE_URL}
# spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
# spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}

spring.datasource.drive-class-name=com.mysql.jdbc.Driver

#Configuración hibernate
spring.jpa.show-sql:true
spring.jpa.hibernate.ddl-auto:update

#Configuración para la documentación con Swagger
springdoc.swagger-ui.path=/swagger-ui-custom.html
```

---

### 8. `InventarioApplicationTests.java`
**Ruta**: `src/test/java/com/inventario/inventario/InventarioApplicationTests.java`

```java
package com.inventario.inventario;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InventarioApplicationTests {

	@Test
	void contextLoads() {
	}

}
```

---

### 9. `.gitignore`

```
HELP.md
target/
!.mvn/wrapper/maven-wrapper.jar
!**/src/main/**/target/
!**/src/test/**/target/

### STS ###
.apt_generated
.classpath
.factorypath
.project
.settings
.springBeans
.sts4-cache

### IntelliJ IDEA ###
.idea
*.iws
*.iml
*.ipr

### NetBeans ###
/nbproject/private/
/nbbuild/
/dist/
/nbdist/
/.nb-gradle/
build/
!**/src/main/**/build/
!**/src/test/**/build/

### VS Code ###
.vscode/

### Environment ###
.env
.env.properties
```

---

## 🚀 Instrucciones de Creación

### Paso 1: Crear la estructura de carpetas
1. Crea una carpeta llamada `inventario` en la ubicación que prefieras
2. Copia los archivos `mvnw`, `mvnw.cmd` y la carpeta `.mvn/` del proyecto original
3. Crea la estructura de carpetas mostrada arriba

### Paso 2: Crear los archivos
Crea cada archivo en su ubicación correspondiente y copia el contenido proporcionado.

### Paso 3: Configurar la base de datos
1. Crea una base de datos MySQL llamada `inventario` (o el nombre que prefieras)
2. Configura las variables de entorno:
   - `DB_HOST` (ej: localhost)
   - `DB_PORT` (ej: 3306)
   - `DB_NAME` (ej: inventario)
   - `DB_USER` (tu usuario MySQL)
   - `DB_PASSWORD` (tu contraseña MySQL)

### Paso 4: Ejecutar el proyecto
```bash
./mvnw spring-boot:run
```

O en Windows:
```bash
mvnw.cmd spring-boot:run
```

---

## 📡 Probar los Endpoints

### Swagger UI
Accede a: `http://localhost:8080/swagger-ui-custom.html`

### Ejemplo de JSON para crear producto:
```json
{
  "nombre": "Laptop HP",
  "descripcion": "Laptop HP Pavilion 15.6 pulgadas",
  "precio": 899.99,
  "cantidad": 15,
  "categoria": "Electrónica",
  "proveedor": "HP Store"
}
```

---

## ✅ Principios Aplicados

- **SRP (Single Responsibility Principle)**: Cada clase tiene una única responsabilidad
  - Controller: Manejo de peticiones HTTP
  - Service: Lógica de negocio
  - Repository: Acceso a datos
  - Entity: Modelo de datos

- **KISS (Keep It Simple, Stupid)**: Código simple y directo, sin complejidad innecesaria

- **DRY (Don't Repeat Yourself)**: Reutilización mediante herencia de JpaRepository y anotaciones de Lombok

---

## 🎓 Tecnologías Utilizadas

- ☕ **Java 21**
- 🍃 **Spring Boot 3.3.1**
- 🗄️ **JPA/Hibernate**
- 🐬 **MySQL**
- 📦 **Lombok**
- 📚 **Swagger/OpenAPI**
- 🔧 **Maven**

---

## 📝 Notas Adicionales

- El proyecto utiliza Lombok para reducir código boilerplate (getters, setters, constructores)
- La documentación API se genera automáticamente con Swagger
- CORS está habilitado para permitir peticiones desde cualquier origen
- Hibernate creará automáticamente la tabla `producto` en la base de datos

---

¡Proyecto listo para usar! 🎉

