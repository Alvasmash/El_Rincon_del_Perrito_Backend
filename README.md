# El Rincón del Perrito — Backend (Spring Boot + MySQL + Docker + Swagger)

Este repositorio contiene únicamente el **backend** de la tienda online **El Rincón del Perrito**, pensado para abrirse directo en **IntelliJ IDEA** y ejecutarse junto a **MySQL 8.4** usando **Docker**.

---

## 1. Qué programas necesitas instalados

- **Docker Desktop** (para levantar la base de datos MySQL 8.4 y/o el contenedor del backend).
- **Java 21 (o superior)** y **Maven**.
- **IntelliJ IDEA** (para abrir, revisar y ejecutar el backend).
- **Navegador web** (Chrome o Edge) para abrir **Swagger** y ver las consultas.

---

## 2. Qué aplicaciones abrir primero

1. **Docker Desktop:** Ábrelo primero y espera a que abajo a la izquierda diga **Engine running** en verde.
2. **IntelliJ IDEA:** Abre la carpeta de este repositorio:
   `C:\Users\zente\OneDrive\Escritorio\Rincon_Perrito\El_Rincon_del_Perrito_Backend`
   Espera unos segundos a que IntelliJ cargue Maven (`pom.xml`).

---

## 3. Paso a paso para prender el Backend y MySQL

Puedes prenderlo de **dos formas**:

### Opción A: Prender MySQL en Docker y correr el Backend desde IntelliJ IDEA (recomendada para mostrar en clase)

1. Abre la terminal integrada de IntelliJ IDEA (o PowerShell en la carpeta `El_Rincon_del_Perrito_Backend`).
2. Si antes prendiste el contenedor del backend en Docker, detenlo primero para que el puerto `8080` quede libre:
   ```powershell
   docker compose stop backend
   ```
3. Levanta solo la base de datos **MySQL 8.4** en Docker:
   ```powershell
   docker compose up -d mysql
   ```
4. Verifica que MySQL quedó listo (`healthy`):
   ```powershell
   docker ps
   ```
5. En **IntelliJ IDEA**, abre el archivo `src/main/java/com/rinconperrito/backend/RinconPerritoBackendApplication.java` y presiona el botón verde **Run** (Play).
6. Cuando en la consola de IntelliJ veas `Started RinconPerritoBackendApplication`, el backend ya está corriendo en `http://localhost:8080`.

*(Nota: `application.properties` apunta por defecto a `localhost:3307/rincon_perrito` porque el contenedor MySQL de Docker usa el puerto `3307:3306` en el host para no chocar con instalaciones locales de MySQL en el puerto `3306`).*

---

### Opción B: Prender MySQL + Backend juntos dentro de Docker

1. Con Docker Desktop abierto, ejecuta en la raíz de `El_Rincon_del_Perrito_Backend`:
   ```powershell
   docker compose up -d --build
   ```
2. Comprueba que ambos contenedores están activos:
   ```powershell
   docker ps
   ```
   Deberías ver `rincon-perrito-mysql` como `(healthy)` y `rincon-perrito-backend` arriba en el puerto `8080`.
3. Para revisar los logs del backend en Docker:
   ```powershell
   docker logs rincon-perrito-backend --tail 40
   ```

---

## 4. Cómo abrir Swagger para ver y probar todas las consultas

Una vez que el backend esté corriendo en el puerto `8080`, abre tu navegador y entra a cualquiera de estas dos direcciones:

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- *(También funciona el acceso directo: `http://localhost:8080/swagger-ui.html`)*
- **JSON OpenAPI:** `http://localhost:8080/v3/api-docs`

### Cómo probar consultas protegidas dentro de Swagger

1. En Swagger, abre `POST /api/auth/login` -> **Try it out**.
2. Envía las credenciales de administrador:
   ```json
   {
     "correo": "admin@duocuc.cl",
     "clave": "admin123"
   }
   ```
3. Presiona **Execute** y copia el valor del campo `token` que devuelve la respuesta (sin comillas).
4. Sube al inicio de la página de Swagger, haz clic en el botón verde **Authorize**, pega el token y presiona **Authorize** -> **Close**.
5. Ahora ya puedes ejecutar en Swagger endpoints protegidos como `GET /api/users`, `POST /api/products` o `GET /api/orders`.

### Cuentas de prueba precargadas en MySQL

| Rol | Correo | Contraseña |
| :--- | :--- | :--- |
| **Administrador** | `admin@duocuc.cl` | `admin123` |
| **Vendedor** | `vendedor@duocuc.cl` | `vendedor123` |
| **Cliente** | `cliente@gmail.com` | `cliente123` |

---

## 5. Comandos para pruebas y apagado

- **Correr pruebas unitarias (JUnit 5 + Mockito):**
  ```powershell
  mvn test
  ```
- **Apagar los contenedores de Docker sin borrar datos de MySQL:**
  ```powershell
  docker compose down
  ```
- **Apagar y borrar también los datos guardados de MySQL:**
  ```powershell
  docker compose down -v
  ```
