# Guía de Uso - Star Wars App

## 📱 Flujo de la Aplicación

### 1. Pantalla Principal - Lista de Personajes
Al iniciar la app verás:
- Un loading circular mientras se cargan los datos
- Lista de personajes de Star Wars con sus nombres
- Ícono de corazón (♥) en los que ya son favoritos
- Barra superior con dos botones:
  - 🔍 **Buscar**: Abre el buscador
  - ♥ **Favoritos**: Muestra tus favoritos

**Interacciones:**
- Click en cualquier personaje → Ver detalles
- Click en 🔍 → Ir a búsqueda
- Click en ♥ → Ver favoritos

---

### 2. Pantalla de Detalles
Muestra información completa:
- **Nombre** del personaje (título grande)
- **Datos físicos:**
  - Altura en cm
  - Peso en kg
  - Color de cabello
  - Color de piel
  - Color de ojos
- **Datos personales:**
  - Año de nacimiento
  - Género
- **Estadísticas:**
  - Número de películas
  - Número de vehículos
  - Número de naves

**Interacciones:**
- ← **Flecha atrás**: Volver a lista
- ♡/♥ **Corazón**: Agregar/quitar de favoritos
  - Vacío (♡) = No es favorito (click para agregar)
  - Lleno (♥) = Es favorito (click para quitar)

---

### 3. Pantalla de Búsqueda
Permite buscar personajes específicos:
- **Campo de texto** para escribir el nombre
- **Botón "Buscar"** para ejecutar la búsqueda
- **X** en el campo para limpiar
- **Lista de resultados** con coincidencias

**Interacciones:**
- Escribe el nombre (ej: "Luke", "Vader", "Leia")
- Click en "Buscar"
- Click en resultado → Ver detalles
- ← **Flecha atrás**: Volver a lista principal

---

### 4. Pantalla de Favoritos
Lista todos tus personajes favoritos guardados:
- **Tarjetas** con información básica de cada favorito
- **Ícono de basura** (🗑️) para eliminar

**Interacciones:**
- Click en tarjeta → Ver detalles completos
- Click en 🗑️ → Eliminar de favoritos (sin confirmación)
- ← **Flecha atrás**: Volver a lista principal

**Nota:** Los favoritos se guardan permanentemente en tu dispositivo

---

## 🎯 Casos de Uso Comunes

### Agregar un Personaje a Favoritos
1. Desde la lista principal, click en un personaje
2. En la pantalla de detalles, click en el corazón vacío (♡)
3. El corazón se llena (♥) confirmando que se agregó
4. Vuelve a la lista y verás el corazón lleno en la tarjeta

### Buscar un Personaje Específico
1. Click en 🔍 en la barra superior
2. Escribe "Luke" en el campo de búsqueda
3. Click en "Buscar"
4. Verás a Luke Skywalker en los resultados
5. Click en él para ver sus detalles

### Ver y Gestionar Favoritos
1. Click en ♥ en la barra superior
2. Verás todos tus favoritos guardados
3. Para quitar uno: Click en 🗑️
4. Para ver detalles: Click en la tarjeta

---

## ⚠️ Mensajes de Error

### "Error al cargar personajes"
- **Causa:** No hay conexión a Internet
- **Solución:** Verifica tu conexión WiFi/datos móviles

### "No se encontraron resultados"
- **Causa:** El nombre buscado no existe en la base de datos
- **Solución:** Intenta con otro nombre o verifica la ortografía

### "No tienes favoritos aún"
- **Causa:** No has agregado ningún personaje a favoritos
- **Solución:** Ve a la lista principal y agrega algunos

---

## 💡 Tips y Trucos

1. **Búsqueda parcial**: No necesitas escribir el nombre completo
   - "Luke" encontrará "Luke Skywalker"
   - "Darth" encontrará "Darth Vader" y "Darth Maul"

2. **Sincronización**: Los favoritos se guardan instantáneamente
   - No necesitas guardar manualmente
   - Se mantienen aunque cierres la app

3. **Navegación**: Siempre puedes volver atrás
   - Usa la flecha ← en la barra superior
   - O el botón atrás de tu dispositivo

4. **Actualizaciones**: La lista principal se carga al iniciar
   - Para actualizar, cierra y abre la app

---

## 🚀 Personajes Populares para Buscar

- Luke Skywalker
- Darth Vader
- Leia Organa
- Han Solo
- Obi-Wan Kenobi
- Yoda
- Chewbacca
- R2-D2
- C-3PO
- Anakin Skywalker

---

## 📊 Datos Técnicos

**API Utilizada:** SWAPI (Star Wars API)
- URL: https://swapi.dev/api/
- Total de personajes: 82
- Información actualizada de todas las películas

**Almacenamiento:**
- Favoritos: Base de datos local (Room)
- Persiste entre sesiones
- No requiere Internet para ver favoritos guardados

---

## ❓ Preguntas Frecuentes

**P: ¿Necesito Internet todo el tiempo?**
R: Solo para cargar la lista y buscar. Los favoritos se pueden ver sin Internet.

**P: ¿Cuántos favoritos puedo tener?**
R: Ilimitados (limitado solo por el almacenamiento de tu dispositivo).

**P: ¿Los datos se actualizan automáticamente?**
R: La información viene de la API oficial y es la misma siempre.

**P: ¿Puedo compartir mis favoritos?**
R: No en esta versión, pero es una función futura planeada.

**P: ¿Por qué algunos campos dicen "unknown"?**
R: La API de Star Wars no tiene todos los datos de todos los personajes.

---

## 🎨 Interfaz de Usuario

La app usa **Material Design 3** con:
- Colores del tema de Star Wars
- Animaciones suaves
- Diseño responsivo
- Modo claro (modo oscuro en desarrollo)

---

## 📞 Soporte

Si encuentras algún problema:
1. Verifica tu conexión a Internet
2. Cierra y abre la app
3. Verifica que tienes la última versión

---

**¡Que la Fuerza te acompañe! ⭐**

