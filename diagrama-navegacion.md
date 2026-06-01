# Diagrama de Navegación — EA2 Taller SQL

El siguiente diagrama ilustra el flujo de navegación entre las pantallas de la
aplicación, evidenciando las transiciones implementadas mediante **Intents** y la
conexión del **Login** y el **Registro** con la base de datos **SQLite**.

```mermaid
flowchart TD
    Splash["🚀 SplashActivity<br/>(espera 5 s)"]
    Login["🔐 LoginActivity"]
    Registro["📝 RegisterActivity"]
    Menu["📋 MenuActivity<br/>(Menú de usuario)"]
    Contacto["👤 ContactoFormActivity<br/>(Formulario de contacto)"]
    DB[("🗄️ Base de datos SQLite<br/>DatabaseHelper")]

    Splash -- "Intent (auto, 5 s)" --> Login

    Login -- "Intent: ¿No tienes cuenta?" --> Registro
    Registro -- "Intent: volver / registro exitoso" --> Login

    Login -- "Intent: credenciales válidas" --> Menu

    Menu -- "Intent: gestionar contacto" --> Contacto
    Contacto -- "Intent: volver / guardar" --> Menu

    Menu -- "Intent: cerrar sesión" --> Login

    Login -. "valida usuario (UsuarioDao)" .-> DB
    Registro -. "inserta usuario (UsuarioDao)" .-> DB
    Contacto -. "CRUD contactos (ContactoDao)" .-> DB

    classDef screen fill:#1e88e5,stroke:#0d47a1,color:#fff;
    classDef db fill:#43a047,stroke:#1b5e20,color:#fff;
    class Splash,Login,Registro,Menu,Contacto screen;
    class DB db;
```

## Descripción del flujo

| # | Origen | Destino | Disparador (Intent) |
|---|--------|---------|---------------------|
| 1 | `SplashActivity` | `LoginActivity` | Automático tras **5 segundos** |
| 2 | `LoginActivity` | `RegisterActivity` | El usuario pulsa "Registrarse" |
| 3 | `RegisterActivity` | `LoginActivity` | Registro exitoso o botón volver |
| 4 | `LoginActivity` | `MenuActivity` | Credenciales válidas (verificadas en SQLite) |
| 5 | `MenuActivity` | `ContactoFormActivity` | El usuario abre el formulario de contacto |
| 6 | `ContactoFormActivity` | `MenuActivity` | Guardar o volver |
| 7 | `MenuActivity` | `LoginActivity` | **Cerrar sesión** |

## Conexión con la base de datos (SQLite)

- **`LoginActivity`** consulta la tabla de usuarios mediante `UsuarioDao` para validar las credenciales.
- **`RegisterActivity`** inserta un nuevo usuario en la base de datos mediante `UsuarioDao`.
- **`ContactoFormActivity`** realiza operaciones CRUD sobre los contactos mediante `ContactoDao`.
- El acceso a datos se centraliza en `DatabaseHelper` (clase que extiende `SQLiteOpenHelper`).

> **Convención del diagrama:** las flechas continuas (→) representan transiciones de
> navegación entre pantallas mediante `Intent`; las flechas punteadas (-.→) representan
> el acceso a la base de datos SQLite.
