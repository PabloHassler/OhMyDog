# 🐕 OhMyDog - Sistema de Gestión Veterinaria

![Java](https://img.shields.io/badge/Java-11-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.16-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

**OhMyDog** es una aplicación web completa para la gestión de clínicas veterinarias que incluye administración de clientes, mascotas, turnos médicos, historiales clínicos y funcionalidades comunitarias como adopción de perros, búsqueda de mascotas perdidas y servicios de cuidadores.

---

## 📋 Tabla de Contenidos

- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación](#-instalación)
- [Configuración](#-configuración)
- [Ejecución](#-ejecución)
- [API Endpoints](#-api-endpoints)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Seguridad](#-seguridad)
- [Contribuir](#-contribuir)
- [Licencia](#-licencia)

---

## ✨ Características

### Gestión Veterinaria
- ✅ **Gestión de Clientes**: Registro, actualización y eliminación de usuarios
- ✅ **Gestión de Mascotas**: CRUD completo de perros con información detallada
- ✅ **Sistema de Turnos**: Solicitud, aprobación y gestión de citas veterinarias
- ✅ **Historial Médico Completo**:
  - Libreta de vacunación
  - Registro de desparasitaciones
  - Revisiones médicas
  - Castraciones

### Funcionalidades Comunitarias
- 🏠 **Adopción de Perros**: Publicación y búsqueda de perros en adopción
- 🔍 **Perros Perdidos/Encontrados**: Sistema de publicación con fotos
- 👨‍🦰 **Servicios de Cuidadores**: Registro y búsqueda de cuidadores
- 🚶 **Servicios de Paseadores**: Registro y búsqueda de paseadores

### Características Técnicas
- 🔐 **Autenticación JWT**: Sistema seguro de autenticación
- 📧 **Notificaciones por Email**: Alertas automáticas para eventos importantes
- 📁 **Upload de Archivos**: Gestión de imágenes (hasta 20MB)
- 👥 **Sistema de Roles**: ADMIN y CUSTOMER con permisos diferenciados
- 🔒 **Seguridad**: Spring Security con encriptación BCrypt

---

## 🛠️ Tecnologías

### Backend
- **Java**: 11
- **Spring Boot**: 2.7.16
- **Spring Security**: Autenticación y autorización
- **Spring Data JPA**: Persistencia de datos
- **Hibernate**: ORM
- **JWT**: JSON Web Tokens (Auth0 java-jwt 4.3.0)

### Base de Datos
- **PostgreSQL**: Base de datos relacional

### Herramientas y Librerías
- **MapStruct**: 1.5.5.Final - Mapeo de objetos
- **Lombok**: 1.18.30 - Reducción de boilerplate
- **Spring Boot Mail**: Envío de correos electrónicos
- **Maven**: Gestión de dependencias

---

## 📦 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

- ☕ **Java JDK 11** o superior
- 🐘 **PostgreSQL** 12 o superior
- 📦 **Maven** 3.6+ (o usar el Maven Wrapper incluido)
- 📧 **Cuenta de Gmail** (para notificaciones por email - opcional en desarrollo)

---

## 🚀 Instalación

### 1. Clonar el Repositorio

```bash
git clone https://github.com/PabloHassler/OhMyDog
cd ohmydog
```

### 2. Crear la Base de Datos

Conectarse a PostgreSQL y ejecutar:

```sql
CREATE DATABASE ohmydog;
```

### 3. Configurar Variables de Entorno (Recomendado)

Crear un archivo `.env` o configurar las siguientes variables:

```bash
DB_URL=jdbc:postgresql://localhost:5432/ohmydog
DB_USERNAME=postgres
DB_PASSWORD=tu_password
MAIL_USERNAME=tu_email@gmail.com
MAIL_PASSWORD=tu_app_password
```

---

## ⚙️ Configuración

### Archivo `application.properties`

Editar el archivo `src/main/resources/application.properties`:

```properties
# Servidor
server.port=8082
server.servlet.context-path=/ohmydog/api

# Base de Datos
spring.datasource.url=jdbc:postgresql://localhost:5432/ohmydog
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD_AQUI
spring.jpa.hibernate.ddl-auto=update

# Email (Opcional para desarrollo)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=TU_EMAIL_AQUI
spring.mail.password=TU_APP_PASSWORD_AQUI
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Archivos
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=20MB
media.location=mediafiles
```

> **⚠️ Importante**: No subir credenciales reales al repositorio. Usar variables de entorno en producción.

---

## 🏃 Ejecución

### Opción 1: Con Maven Wrapper (Recomendado)

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

### Opción 2: Con Maven Instalado

```bash
mvn spring-boot:run
```

### Opción 3: Compilar y Ejecutar JAR

```bash
mvn clean package
java -jar target/ohmydog-0.0.1-SNAPSHOT.jar
```

La aplicación estará disponible en: **http://localhost:8082/ohmydog/api**

---

## 📡 API Endpoints

### Autenticación

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| POST | `/auth/login` | Iniciar sesión | Público |

**Request Body (Login)**:
```json
{
  "username": "usuario@example.com",
  "password": "contraseña"
}
```

**Response**:
```json
[
  "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "CUSTOMER"
]
```

### Usuarios/Clientes

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/clientes/listarUsuarios` | Listar todos los usuarios | ADMIN |
| GET | `/clientes/getUsuario/{username}` | Obtener usuario por username | ADMIN, CUSTOMER |
| POST | `/clientes/saveUsuario` | Crear nuevo usuario | ADMIN |
| PUT | `/clientes/updateUsuario` | Actualizar usuario | ADMIN |
| DELETE | `/clientes/deleteUsuario/{id}` | Eliminar usuario | ADMIN |
| POST | `/clientes/updatePassword/{id}/{password}` | Cambiar contraseña | ADMIN, CUSTOMER |

### Perros

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/perros/listarPerros/{idUsuario}` | Listar perros de un usuario | ADMIN |
| GET | `/perros/listarPerrosMail/{mail}` | Listar perros por email | ADMIN, CUSTOMER |
| POST | `/perros/savePerro/{idUsuario}` | Registrar nuevo perro | ADMIN |
| PUT | `/perros/updatePerro` | Actualizar información del perro | ADMIN |
| DELETE | `/perros/deletePerro/{idPerro}` | Eliminar perro | ADMIN |

### Turnos

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/turnos/adminPendientes` | Turnos pendientes de aprobación | ADMIN |
| GET | `/turnos/adminAceptados` | Turnos aceptados | ADMIN |
| GET | `/turnos/usuarios/{mail}` | Turnos de un usuario | ADMIN, CUSTOMER |
| POST | `/turnos/saveUsuario` | Solicitar nuevo turno | ADMIN, CUSTOMER |
| POST | `/turnos/adminSave/{id}/{fecha}/{hora}` | Aprobar turno | Público |
| DELETE | `/turnos/adminDelete/{id}` | Cancelar turno | ADMIN, CUSTOMER |
| POST | `/turnos/usuarioUpdate/{id}` | Modificar turno | ADMIN, CUSTOMER |

### Adopción

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/adopcion/perrosEnAdopcion` | Listar perros en adopción | Público |
| GET | `/adopcion/perrosEnAdopcionPorMail/{mail}` | Perros en adopción por email | CUSTOMER |
| POST | `/adopcion/guardar` | Publicar perro en adopción | CUSTOMER |
| DELETE | `/adopcion/deleteAdopcion/{id}` | Eliminar publicación | CUSTOMER |
| POST | `/adopcion/contacto/{mailUsuario}/{nombre}/{mailReceptor}` | Contactar por adopción | Público |

### Perros Perdidos

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/perdidos/usuarios` | Listar perros perdidos activos | Público |
| GET | `/perdidos/admin` | Listar perros perdidos inactivos | ADMIN |
| POST | `/perdidos/usuarioSave` | Publicar perro perdido (con foto) | Público |
| POST | `/perdidos/adminSave/{id}` | Aprobar publicación | ADMIN |
| DELETE | `/perdidos/delete/{id}/{mail}` | Eliminar publicación | ADMIN, CUSTOMER |

### Cuidadores

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/cuidadores/usuarios` | Listar cuidadores activos | Público |
| GET | `/cuidadores/admin` | Listar cuidadores pendientes | ADMIN |
| POST | `/cuidadores/usuarioSave` | Registrarse como cuidador | Público |
| POST | `/cuidadores/adminSave/{id}` | Aprobar cuidador | ADMIN |
| DELETE | `/cuidadores/adminDelete/{id}` | Rechazar cuidador | ADMIN |
| POST | `/cuidadores/contacto/{mailUsuario}/{nombre}/{mailReceptor}` | Contactar cuidador | Público |

### Paseadores

Similar estructura a Cuidadores, bajo el prefijo `/paseadores/*`

### Historial Médico

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/historial/**` | Diversos endpoints para gestión médica | ADMIN |

### Media

| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/media/{filename}` | Obtener archivo multimedia | Público |

---

## 📁 Estructura del Proyecto

```
ohmydog/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/veterinaria/ohmydog/
│   │   │       ├── configuracion/       # Configuración (Security, JWT, CORS)
│   │   │       ├── controller/          # Controladores REST
│   │   │       ├── domain/
│   │   │       │   ├── dto/            # Data Transfer Objects
│   │   │       │   ├── repository/     # Interfaces de repositorio
│   │   │       │   └── service/        # Lógica de negocio
│   │   │       └── persistence/
│   │   │           ├── crud/           # Repositorios CRUD
│   │   │           ├── entity/         # Entidades JPA
│   │   │           └── mapper/         # Mappers MapStruct
│   │   └── resources/
│   │       ├── application.properties  # Configuración de la aplicación
│   │       ├── static/                 # Recursos estáticos
│   │       └── templates/              # Plantillas
│   └── test/                           # Tests
├── mediafiles/                         # Archivos multimedia
├── pom.xml                             # Configuración Maven
└── README.md                           # Este archivo
```

---

## 🔐 Seguridad

### Autenticación JWT

1. **Login**: Enviar credenciales a `/auth/login`
2. **Recibir Token**: El servidor retorna un JWT
3. **Usar Token**: Incluir en el header de cada request:
   ```
   Authorization: Bearer <tu_token_jwt>
   ```

### Roles y Permisos

- **ADMIN**: Acceso completo al sistema
  - Gestión de usuarios
  - Aprobación de turnos
  - Aprobación de publicaciones comunitarias
  - Acceso a historiales médicos

- **CUSTOMER**: Acceso limitado
  - Gestión de sus propios perros
  - Solicitud de turnos
  - Publicación en secciones comunitarias

### Endpoints Públicos

Los siguientes endpoints no requieren autenticación:
- `/auth/**` - Autenticación
- `/media/**` - Archivos multimedia
- Listados públicos (adopción, perros perdidos, cuidadores)

---

## 📧 Sistema de Notificaciones

El sistema envía emails automáticos para:

- ✉️ Alta de nuevos clientes (con credenciales)
- ✉️ Confirmación de turnos
- ✉️ Cancelación de turnos
- ✉️ Aprobación/rechazo de servicios (cuidadores/paseadores)
- ✉️ Códigos de verificación para usuarios no registrados
- ✉️ Notificaciones de contacto

---

## 🧪 Testing

```bash
# Ejecutar tests
mvn test

# Ejecutar tests con cobertura
mvn test jacoco:report
```

---

## 🐛 Troubleshooting

### Error de Conexión a la Base de Datos

```
Caused by: org.postgresql.util.PSQLException: Connection refused
```

**Solución**: Verificar que PostgreSQL esté corriendo y las credenciales sean correctas.

### Error de Puerto en Uso

```
Web server failed to start. Port 8082 was already in use.
```

**Solución**: Cambiar el puerto en `application.properties` o detener el proceso que usa el puerto 8082.

### Error al Enviar Emails

```
Mail server connection failed
```

**Solución**: Verificar credenciales de Gmail y habilitar "Contraseñas de aplicación" en la cuenta de Google.

---

## 🤝 Contribuir

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

---

## 📝 Roadmap

- [ ] Implementar Swagger/OpenAPI para documentación automática
- [ ] Agregar tests unitarios y de integración
- [ ] Implementar paginación en listados
- [ ] Agregar caché con Redis
- [ ] Implementar migraciones con Flyway
- [ ] Dockerizar la aplicación
- [ ] Agregar CI/CD con GitHub Actions
- [ ] Implementar frontend con React/Angular

---

## 👥 Autores

- **Pablo N. Hassler** - *Desarrollo inicial* - [Pablo N. Hassler](https://github.com/PabloHassler)

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.

---

## 📞 Contacto

Para preguntas o sugerencias, contactar a: hashy07@gmail.com

---

## 🙏 Agradecimientos

- Spring Boot Team
- PostgreSQL Community
- MapStruct Contributors
- Lombok Project

---

<div align="center">
  <p>Hecho con ❤️ para la comunidad veterinaria</p>
  <p>🐕 OhMyDog - Cuidando a tus mejores amigos 🐕</p>
</div>
