# Star Wars App - Aplicación Android

Esta es una aplicación Android que consume la API de Star Wars (SWAPI) para mostrar información sobre los personajes de la saga.

## Características

### 🎬 4 Pantallas Principales

1. **Lista de Personajes (Loading inicial)**
   - Muestra todos los personajes de Star Wars en una lista
   - Indicador de favoritos en cada tarjeta
   - Barra de navegación con acceso a búsqueda y favoritos

2. **Detalles del Personaje**
   - Información completa del personaje seleccionado
   - Altura, peso, color de cabello, ojos, piel
   - Año de nacimiento y género
   - Cantidad de películas, vehículos y naves
   - Botón de corazón para agregar/quitar de favoritos

3. **Buscador**
   - Campo de búsqueda para encontrar personajes por nombre
   - Resultados en tiempo real desde la API
   - Click en resultado para ver detalles

4. **Favoritos**
   - Lista de personajes marcados como favoritos
   - Guardado persistente con Room Database
   - Botón de basura para eliminar de favoritos
   - Click en favorito para ver detalles

## Tecnologías Utilizadas

### 🌐 Retrofit
- Consumo de API REST de Star Wars (https://swapi.dev/api/)
- Conversión JSON con Gson
- Logging de peticiones HTTP con OkHttp Interceptor

### 💾 Room Database
- Almacenamiento local de favoritos
- DAO para operaciones CRUD
- Flow para observar cambios en tiempo real

### 🎨 Jetpack Compose
- UI moderna y declarativa
- Material Design 3
- Navigation Component para navegación entre pantallas

### 🏗️ Arquitectura
- MVVM (Model-View-ViewModel)
- StateFlow para manejo de estado
- Coroutines para operaciones asíncronas
- AndroidViewModel con acceso al contexto

## Estructura del Proyecto

```
app/src/main/java/com/edmonbl/starawars/
├── model/              # Modelos de datos
│   ├── Person.kt
│   ├── PokemonDetails.kt
│   ├── PokemonResponse.kt
│   └── FavoritePokemon.kt (Entity de Room)
├── network/            # Capa de red
│   ├── PokemonApiService.kt
│   └── RetrofitInstance.kt
├── data/               # Capa de datos local
│   ├── FavoritePokemonDao.kt
│   └── PokemonDatabase.kt
├── viewmodels/         # ViewModels
│   ├── PokemonViewModel.kt
│   └── PokemonViewModelFactory.kt
├── screens/            # Pantallas de UI
│   ├── PokemonListScreen.kt
│   ├── PokemonDetailsScreen.kt
│   ├── SearchScreen.kt
│   └── FavoritesScreen.kt
└── MainActivity.kt     # Actividad principal con navegación
```

## API Utilizada

**SWAPI (Star Wars API)**: https://swapi.dev/api/

Endpoints utilizados:
- `GET /people/` - Lista de personajes
- `GET /people/{id}/` - Detalles de un personaje
- `GET /people/?search={query}` - Búsqueda de personajes

## Funcionalidades Detalladas

### Agregar a Favoritos
1. En la pantalla de detalles, presiona el ícono de corazón (♡)
2. El personaje se guarda en la base de datos local
3. El ícono cambia a corazón lleno (♥)

### Eliminar de Favoritos
1. En la pantalla de favoritos, presiona el ícono de basura (🗑️)
2. El personaje se elimina de la base de datos local
3. También puedes presionar el corazón lleno en detalles

### Buscar Personajes
1. Ve a la pantalla de búsqueda desde el ícono de lupa
2. Escribe el nombre del personaje
3. Presiona "Buscar"
4. Click en cualquier resultado para ver detalles

## Dependencias Principales

```kotlin
// Retrofit para API
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// Room para base de datos local
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// Navigation para navegación entre pantallas
implementation("androidx.navigation:navigation-compose:2.8.4")

// Coil para carga de imágenes (futuro uso)
implementation("io.coil-kt:coil-compose:2.5.0")
```

## Cómo Ejecutar

1. Abre el proyecto en Android Studio
2. Sincroniza Gradle (Build > Make Project)
3. Conecta un dispositivo Android o inicia un emulador
4. Ejecuta la aplicación (Run > Run 'app')

## Permisos Requeridos

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## Requisitos del Sistema

- **Min SDK**: 29 (Android 10)
- **Target SDK**: 36
- **Kotlin**: 2.0.21
- **Compose**: Material 3

## Autor

Desarrollado siguiendo la estructura de proyecto recomendada para aplicaciones Android con arquitectura MVVM.

---

**Nota**: Esta aplicación utiliza nombres de archivos con "Pokemon" en el código (herencia de la estructura del proyecto de referencia), pero implementa completamente la funcionalidad de Star Wars. Los nombres de los archivos se mantuvieron para consistencia con la estructura compartida.

