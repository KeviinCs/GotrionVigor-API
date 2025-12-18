# Proyecto API – Gotrion Vigor

Aprendiz: Keven Stheben Cuellar Soler
CC: 1000698290
Ficha: 2977346
Instructor: Luis Edilberto Diaz Sandoval
Programa: Análisis y Desarrollo de Software  
Componente: Construcción de API  
Evidencia: Diseño y desarrollo de servicios web -
proyecto AA5-EV03

---

## Descripción del proyecto

Gotrion Vigor es un proyecto orientado a brindar información sobre una
alimentación adecuada a través de una página web y una aplicación móvil.

Esta API permite el registro e inicio de sesión de usuarios, quienes podrán
acceder posteriormente a contenidos como asesorías nutricionales, dietas,
recetas saludables y recomendaciones alimenticias.

---

## Tecnologías utilizadas

- Java
- Spring Boot
- MySQL
- IntelliJ IDEA Community
- Git y GitHub

---

## Base de datos

- Nombre: gotrion_vigor_api
- Motor: MySQL
- Conexión: Configurada en el archivo application.properties

---

## Servicios Web (API)

### 1. Registro de usuario

- Descripción: Permite registrar un usuario en el sistema.
- Método: POST
- Endpoint: /api/usuarios/registro
- Parámetros:
    - username
    - email
    - password

- Respuesta: Mensaje de confirmación de registro.

---

### 2. Inicio de sesión

- Descripción: Permite autenticar un usuario en el sistema.
- Método: POST
- Endpoint: /api/usuarios/login
- Parámetros:
    - username
    - password
- Respuesta: Mensaje de autenticación exitosa o error.

---

## Estructura del proyecto
El proyecto se organizó utilizando una arquitectura en capas para facilitar
el mantenimiento y la comprensión del código:

- controller
- entity
- repository
- service
---
## Control de versiones
El proyecto fue versionado utilizando Git y publicado en un repositorio remoto
en GitHub, permitiendo el control de cambios y el respaldo del código fuente.