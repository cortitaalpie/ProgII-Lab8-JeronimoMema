# Sistema de Gestión de Biblioteca (Lab 8 - Programación II)

Aplicación de consola en Java que se conecta por JDBC a la base `Biblioteca_DB` (MariaDB/MySQL) y permite administrar libros, socios, ejemplares y préstamos.

## Requisitos

- **JDK 11** o más nuevo.
- **XAMPP** (trae MariaDB y phpMyAdmin).
- **IntelliJ IDEA** (o cualquier IDE con soporte para Maven).
- Internet la primera vez, para que Maven descargue el driver.

El driver JDBC (`mysql-connector-j`) está declarado en el `pom.xml`: Maven lo descarga solo, no hace falta copiar ningún `.jar`.

## Cómo correrlo en otra PC

1. **Prender la base:** abrir el panel de XAMPP y prender **MySQL**.
2. **Crear la base:** entrar a phpMyAdmin (`http://localhost/phpmyadmin`) y crear una base llamada **`Biblioteca_DB`**. El `.sql` no trae `CREATE DATABASE`, así que hay que crearla antes.
3. **Importar los datos:** entrar a `Biblioteca_DB` → pestaña **Importar** → elegir `src/main/resources/Biblioteca_DB.sql` → **Continuar**. Tienen que aparecer las tablas `LIBRO`, `SOCIO`, `EJEMPLAR` y `PRESTAMO`.
4. **Bajar el proyecto:**
   ```
   git clone https://github.com/cortitaalpie/ProgII-Lab8.git
   ```
5. **Abrirlo en IntelliJ:** *File → Open* → elegir la carpeta del proyecto. IntelliJ lo reconoce como proyecto Maven y descarga el driver.
6. **Ejecutar** la clase `biblioteca.test.Main`. Tiene que aparecer:
   ```
   Conexión exitosa a la base de datos.
   ```

### Datos de conexión

Están todos en las constantes de `src/main/java/biblioteca/connection/ConnectionDB.java`:

| Constante | Valor |
|---|---|
| `URL_BASEDATOS` | `jdbc:mysql://localhost/Biblioteca_DB` |
| `USER` | `root` |
| `PASS` | `""` (vacía, como viene XAMPP) |

Si en otra PC cambian el usuario, la contraseña o el puerto, se modifican solo ahí.

## Problemas comunes y cómo solucionarlos

### Al conectar

| Mensaje | Causa | Solución |
|---|---|---|
| `Communications link failure` | MySQL no está prendido. | Prender **MySQL** en el panel de XAMPP. |
| XAMPP no puede prender MySQL ("Port 3306 in use") | Otro MySQL instalado (por ejemplo el servicio `MySQL80` de Windows) ya ocupa el puerto 3306. | Detener ese servicio: `services.msc` → `MySQL80` → **Detener**. O cambiar el puerto de XAMPP y el de `URL_BASEDATOS`. |
| `Access denied for user 'root'@'localhost'` | En esa PC el usuario `root` tiene contraseña. | Poner la contraseña en `PASS` de `ConnectionDB.java`. |
| `Unknown database 'biblioteca_db'` | La base no existe o tiene otro nombre. | Crearla con el nombre `Biblioteca_DB` (paso 2). En Linux/Mac las mayúsculas importan: tiene que ser exactamente `Biblioteca_DB`. |
| `Table 'biblioteca_db.libro' doesn't exist` | El `.sql` se importó en otra base o la importación falló. | Entrar a `Biblioteca_DB` y volver a importar el `.sql` (paso 3). |
| `Public Key Retrieval is not allowed` | Se usa un MySQL 8 con contraseña en lugar del MariaDB de XAMPP. | Usar XAMPP, o agregar `?allowPublicKeyRetrieval=true&useSSL=false` al final de `URL_BASEDATOS`. |
| `Error: no se encontró el driver JDBC` | Maven no descargó la dependencia. | Con internet: clic derecho en `pom.xml` → **Maven → Reload project**. |

### Al importar el `.sql` en phpMyAdmin

| Mensaje | Causa | Solución |
|---|---|---|
| `#1046 - No database selected` | Se importó sin entrar antes a una base. | Crear y seleccionar `Biblioteca_DB` en el panel izquierdo, y después importar. |
| `#1050 - Table 'LIBRO' already exists` | La base ya tenía las tablas. | Borrar las tablas (o la base entera), crearla vacía y volver a importar. |
| Acentos raros en los datos (`GarcÃ­a`) | El archivo se importó con otra codificación. | Al importar, elegir el conjunto de caracteres **utf-8**. |

### Al compilar o ejecutar

| Problema | Causa | Solución |
|---|---|---|
| `release version 11 not supported` / `Unsupported class file major version` | El JDK configurado es anterior a Java 11. | *File → Project Structure → SDK*: elegir un JDK 11 o más nuevo (IntelliJ puede descargarlo). |
| Todo el código marcado en rojo (`Cannot resolve symbol String`) | El proyecto no tiene JDK configurado. | Igual que arriba: elegir un SDK en *Project Structure*. |
| IntelliJ no lo reconoce como Maven (no aparece el panel de Maven) | Se abrió una carpeta equivocada. | Abrir la carpeta que contiene el `pom.xml`, o clic derecho en `pom.xml` → **Add as Maven Project**. |
| Acentos raros en la consola (`Ã³`) | La consola no usa UTF-8. | *Run → Edit Configurations* → configuración de `Main` → *Modify options → Add VM options* → escribir `-Dfile.encoding=UTF-8`. |

### Al usar el programa

| Problema | Causa | Solución |
|---|---|---|
| `Fecha inválida. Use el formato aaaa-mm-dd.` | La fecha se escribió como `11/12/2026`. | Escribirla como `2026-12-11`. |
| Los datos no son los originales | Quedaron cambios de pruebas anteriores. | Borrar la base, crearla de nuevo e importar el `.sql`. |
| Un ejemplar figura "Prestado" pero no tiene préstamo pendiente (ej.: *Pedro Páramo*, ejemplar 1) | Viene así en los datos originales, o se cambió a mano con "Modificar estado". | Gestionar ejemplares → Modificar estado → **Disponible**. |
