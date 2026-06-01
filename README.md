# AppU2 — Gestión de Contactos con SQLite

Evidencia de Aprendizaje 2 — Programación de Dispositivos Móviles
Institución Universitaria Digital de Antioquia · 2026

**Autor:** Jeremy Iván Pedraza Hernández
**Docente:** José Luis Aguilar

## Descripción

Aplicación Android nativa que da continuidad a la Fase 1 incorporando persistencia
con **SQLite** y un **CRUD completo**. Implementa cuatro Activities con navegación:
Splash (5 s), Login conectado a base de datos, Menú de usuario con listado de
contactos, y Formulario de contacto (crear/editar). Incluye además la pantalla de
Registro que persiste nuevos usuarios.

## Stack

- Android 7.0+ (minSdk 24, targetSdk 34)
- Kotlin 1.9.24 (corre sobre la JVM, lenguaje oficial recomendado por Google para Android)
- SQLite vía `SQLiteOpenHelper` (librería nativa `android.database.sqlite`)
- Gradle Kotlin DSL 8.7 · Material Components 1.12

## Base de datos

Archivo `appu2.db` gestionado por `DatabaseHelper` (`SQLiteOpenHelper`).

| Tabla | Columnas | Uso |
|---|---|---|
| `usuarios` | id, nombre, email (UNIQUE), password | Login y registro |
| `contactos` | id, nombre, telefono, email | CRUD completo |

Se inserta un usuario por defecto para el primer ingreso:
`admin@iudigital.edu.co` / `123456`.

DAOs:
- `UsuarioDao` — `autenticar()`, `registrar()`, `existeEmail()`
- `ContactoDao` — `insertar()` (C), `obtenerTodos()`/`obtenerPorId()` (R), `actualizar()` (U), `eliminar()` (D)

## Flujo de navegación

```
SplashActivity (5 s)
      ↓
LoginActivity ──(registrarse)──► RegisterActivity
      │  autentica contra SQLite
      ▼
MenuActivity ──(agregar/editar)──► ContactoFormActivity
   listado CRUD            guarda en SQLite
      │  cerrar sesión
      ▼
LoginActivity
```

## Cómo correr

```bash
./gradlew assembleDebug
./gradlew installDebug
adb shell am start -n com.jeremypedraza.tallerui/.SplashActivity
```

## Rúbrica cumplida (AppU2 — 100 pts)

| Criterio | Pts | Implementación |
|---|---|---|
| Producto software (CRUD + navegación + diseño + persistencia) | 40 | CRUD de contactos sobre SQLite con 4 Activities navegables |
| Construcción de BD | 30 | `SQLiteOpenHelper`, tablas `usuarios`/`contactos`, DAOs y modelos |
| Puntualidad y entrega | 30 | Entrega dentro del cronograma con formato APA |

## Estructura

- `app/src/main/java/com/jeremypedraza/tallerui/` — Activities y Adapter (Kotlin)
- `app/src/main/java/com/jeremypedraza/tallerui/data/` — capa SQLite (Helper, DAOs, modelos)
- `app/src/main/res/layout/` — Layouts XML
- `app/src/main/res/values/` — Colores, textos, temas

## Licencia

Académica.
