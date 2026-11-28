# El Rincón del Perrito — Backend

Aquí está el servidor (**Spring Boot + Java 21 + MySQL + Docker + Swagger**).
Ruta del proyecto: `C:\Users\zente\OneDrive\Escritorio\Backend\El_Rincon_del_Perrito_Backend`

---

## Qué necesitas tener abierto

1. **Docker Desktop** (espera a que abajo diga **Engine running** en verde).
2. **IntelliJ IDEA** (con esta carpeta abierta, si vas a correr el backend desde ahí).
3. **Navegador** (Chrome o Edge).

---

## Cómo prender todo (elige una opción)

### Opción 1: Prender MySQL y Backend juntos con Docker (más rápido)

1. Abre una terminal dentro de esta carpeta (`El_Rincon_del_Perrito_Backend`).
2. Ejecuta:
   ```powershell
   docker compose up -d --build
   ```
3. Comprueba que ambos contenedores estén arriba:
   ```powershell
   docker ps
   ```
   Deben salir `rincon-perrito-mysql` (`healthy` en puerto `3307`) y `rincon-perrito-backend` (`Up` en puerto `8080`).

### Opción 2: Prender MySQL en Docker y el Backend en IntelliJ IDEA (para mostrar en clase)

1. Si ya habías prendido el contenedor `backend`, apágalo primero para dejar libre el puerto `8080`:
   ```powershell
   docker compose stop backend
   ```
2. Prende solo MySQL en Docker:
   ```powershell
   docker compose up -d mysql
   ```
3. En **IntelliJ IDEA**, abre esta carpeta.
   - Si no carga solo, haz clic derecho en `pom.xml` -> **Add as Maven Project** y espera que termine de descargar.
4. Abre `src/main/java/com/rinconperrito/backend/RinconPerritoBackendApplication.java` y dale clic al botón verde **Run**.
5. Espera a ver en la consola: `Started RinconPerritoBackendApplication`.

---

## Qué abrir para comprobar que funciona

1. **Ver que el servidor responde:**
   `http://localhost:8080`
2. **Abrir Swagger (donde salen todas las consultas de la API):**
   `http://localhost:8080/swagger-ui/index.html`
3. **Ver los productos directos en JSON:**
   `http://localhost:8080/api/products`

### Cómo probar consultas protegidas en Swagger

1. Entra a `POST /api/auth/login` -> **Try it out**.
2. Escribe:
   ```json
   {
     "correo": "admin@duocuc.cl",
     "clave": "admin123"
   }
   ```
3. Dale **Execute** y copia el `token` que te devuelve (sin comillas).
4. Sube al botón verde **Authorize**, pega el token y presiona **Authorize** -> **Close**.
5. Listo, ya puedes probar `GET /api/users`, `POST /api/products` o `GET /api/orders`.

### Cuentas de prueba (ya se crean solas en MySQL)

- **Admin:** `admin@duocuc.cl` / `admin123`
- **Vendedor:** `vendedor@duocuc.cl` / `vendedor123`
- **Cliente:** `cliente@gmail.com` / `cliente123`

---

## Cómo correr las pruebas del backend

En la terminal dentro de esta carpeta:

```powershell
mvn test
```

*(Deben pasar las 12 pruebas de JUnit 5 + Mockito).*

---

## Cómo apagar todo cuando termines

1. Si prendiste el backend en **IntelliJ IDEA**, presiona el botón rojo **Stop**.
2. En la terminal de esta carpeta, apaga Docker (sin borrar tus datos de MySQL):
   ```powershell
   docker compose down
   ```
3. *(Opcional)* Si quieres borrar todos los datos y partir con la base desde cero:
   ```powershell
   docker compose down -v
   ```
4. Ya puedes cerrar IntelliJ IDEA y Docker Desktop.
