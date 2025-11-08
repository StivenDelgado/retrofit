# Retrofit Demo Pokédex

Aplicación Android escrita en Kotlin que muestra una lista de Pokémon consumiendo la [PokeAPI](https://pokeapi.co/). Utiliza Retrofit para las peticiones HTTP y Jetpack Compose para la interfaz de usuario, siguiendo una arquitectura MVVM.

## Características
- **Jetpack Compose + Material 3** para la UI.
- Arquitectura **MVVM** con capas claras: data (Remote + Repository), presentación (ViewModel + UI).
- **Retrofit + OkHttp + Moshi** con `HttpLoggingInterceptor` para depurar las peticiones.
- **Coroutines** para llamadas asíncronas y `StateFlow` para exponer el estado de la UI.
- Manejo de estados de pantalla: carga, éxito, error y reintentos.
- Pruebas unitarias con **JUnit**, **MockWebServer** y aserciones con **Strikt**.

## Requisitos
- Android Studio Ladybug o más reciente.
- JDK 17.
- Min SDK 24, Target/Compile SDK 35.

## Configuración y ejecución
1. Clona el repositorio: `git clone <URL_DEL_REPOSITORIO>` (reemplaza por la URL final).
2. Abre el proyecto en Android Studio y deja que Gradle sincronice.
3. Ejecuta la app en un emulador o dispositivo con Android 7.0 (API 24) o superior.

También puedes compilar desde la línea de comandos:
```bash
./gradlew assembleDebug
```

## Pruebas
Las pruebas unitarias se ejecutan con:
```bash
./gradlew test
```

Las pruebas usan `MockWebServer` para simular las respuestas de la API y verificar casos de éxito y error:
- `PokemonRepositoryTest` comprueba que el repositorio parsea correctamente la respuesta 200.
- El mismo test cubre un escenario 500 y valida el mensaje de error amigable.

## Estructura de paquetes
```
com.example.retrofitdemo
├── data
│   ├── remote
│   │   ├── model
│   │   └── PokemonApiService.kt
│   └── repository
├── di
│   └── AppContainer.kt
├── domain
│   └── model
├── presentation
│   ├── ui
│   └── viewmodel
└── ui
    └── theme
```

## Notas
- La app inicia la carga de datos al crear el `PokemonViewModel` y muestra un `Snackbar` con botón de reintento si algo falla.
- El tema Compose se define en `RetrofitDemoTheme`, por lo que es fácil personalizar colores y tipografías.
- Coloca aquí las capturas de pantalla si las tienes disponibles.

## Licencia
Este proyecto es solo para fines demostrativos.
