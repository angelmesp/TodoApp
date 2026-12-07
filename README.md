# Mis Tareas - To-do list App

Proyecto del curso Introducción al desarrollo de aplicaciones móviles - Universidad Galileo.

Estudiante: Angel Estuardo Montesflores España - 16003654

Aplicación nativa para Android hecha en Java con Android Studio para manejar una lista de tareas. Las tareas se guardan en el teléfono con SQLite, así que no se pierden al cerrar la app.

## Funciones

- **Inicio:** resumen con el número de tareas pendientes y completadas, y las pendientes por tipo.
- **Agregar tarea:** nombre, descripción y tipo (Trabajo, Casa o Negocios). El nombre es obligatorio.
- **Lista de tareas:** muestra las pendientes o las completadas. Cada tarea se puede marcar como completada con la casilla o eliminar con el botón de basura (pide confirmación).
- **Detalle de tarea:** al tocar una tarea se ve su título, descripción, tipo y estado. Desde ahí se puede cambiar el estado o eliminarla.

## Tecnologías

- Java 11
- Android SDK 36 (mínimo Android 7.0, API 24)
- Material Components
- RecyclerView
- SQLite (SQLiteOpenHelper)

## Estructura

```
app/src/main/java/com/galileo/todoapp/
    MainActivity.java          Pantalla de inicio con el resumen
    AgregarTareaActivity.java  Formulario para agregar tareas
    ListaTareasActivity.java   Lista con filtro de pendientes y completadas
    DetalleTareaActivity.java  Detalle de una tarea
    TareaAdapter.java          Adaptador del RecyclerView
    TareasDB.java              Base de datos SQLite
    Tarea.java                 Modelo de la tarea
    Colores.java               Color de la etiqueta según el tipo
```

## Cómo ejecutarla

### Opción 1: instalar el APK

1. Descargar `TodoApp_16003654.apk` desde la sección Releases o desde la entrega.
2. Copiarlo al teléfono y abrirlo. Si el teléfono lo pide, permitir la instalación de apps de origen desconocido.
3. También se puede instalar en un emulador arrastrando el APK a la ventana del emulador, o con:

```
adb install TodoApp_16003654.apk
```

### Opción 2: desde Android Studio

1. Clonar el repositorio:

```
git clone <url-del-repositorio>
```

2. En Android Studio elegir **Open** y seleccionar la carpeta `TodoApp`.
3. Esperar a que termine la sincronización de Gradle.
4. Crear o elegir un emulador en **Device Manager** (o conectar un teléfono con depuración USB).
5. Presionar **Run 'app'** (el botón verde de play).

Para generar el APK: **Build > Build App Bundle(s) / APK(s) > Build APK(s)**. Queda en `app/build/outputs/apk/debug/app-debug.apk`.

## Capturas

| Inicio | Agregar | Lista |
|---|---|---|
| ![Inicio](capturas/06_inicio_con_tareas.png) | ![Agregar](capturas/04_agregar_lleno.png) | ![Lista](capturas/07_lista_pendientes.png) |

| Completadas | Detalle |
|---|---|
| ![Completadas](capturas/12_lista_completadas.png) | ![Detalle](capturas/11_detalle_pendiente.png) |
