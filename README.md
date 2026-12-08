# FAD – Gestor de películas

## 1. Descripción del proyecto

FAD es una aplicación hecha para gestionar películas y valorarlas al estilo de otras como LetterBox.
Ha sido desarrollada por Farah, Adrian y Daniel

## 2. Funcionalidades

### 2.1. Pantalla principal

- Muestra una lista de las películas guardadas
- Puedes pinchar en cada una para ver detalles de las mismas
- También puedes añadir mas mediante el botón +
- Puedes abrir un menú pulsando en los tres puntos que te da acceso a:
  - Borrar todas las películas de la lista
  - Ver información de la App

### 2.2. Formulario

- Sirve para añadir películas a la colección con los siguientes datos:
  - Título
  - Director
  - Género
  - Valoración
  - Marcar como vista

### 2.3. Detalles

- Puedes ver la información completa de una película:
  - Título
  - Director
  - Género
  - Valoración
  - Si ya la has visto

- Tambien puedes eliminarla

### 2.4. Apariencia

- FAD utiliza una paleta de morado y blanco para el tema claro y morado y negro para el oscuro

### 2.5. Idiomas

- La aplicación también viene con textos tanto en inglés como en español

## 3. Implementaciones

- Kotlin como lenguaje de programación
- Android Studio como entorno de desarrollo
- XML para el diseño de las interfaces
- View Binding
- RecyclerView
- ConstraintLayout

## 4. Requisitos e instalación

### Requisitos

- Android Studio.
- Android SDK compatible con el proyecto.
- Dispositivo Android o emulador.
- JDK compatible con la versión de Gradle utilizada.

### Instalación

1. Abrir Android Studio.
2. Seleccionar la opción Open y elegir la carpeta del proyecto.
3. Esperar a que termine la sincronización de Gradle.
4. Seleccionar un dispositivo físico o emulador.
5. Pulsar Run para compilar e instalar la aplicación.

## 5. Clases del proyecto


### Pelicula.kt

Contiene el constructor de Pelicula:

- `id`
- `titulo`
- `director`
- `genero`
- `valoracion`
- `visto`

### Videoclub.kt

Gestiona la colección de películas

Contiene una lista mutable con tres películas iniciales y las funciones:

- `anadir()`
- `buscar()`
- `borrar()`
- `borrarTodos()`

### MainActivity.kt

Es pantalla principal de la aplicación y contiene la lista de películas.

Se encarga de gestionar toda la aplicación.

### PeliculaAdapter.kt

Es el adaptador  que conecta los datos de las películas con el RecyclerView.

También gestiona los clics sobre las tarjetas para abrir los detalles

### FormularioActivity.kt

Es  la clase encargada de añadir una pelicula en base a los datos introducidos

### DetalleActivity.kt

Se encarga de mostrar los datos guardados de cada pelicula.

También permite marcarla como vista y/o eliminarla.

### Recursos

| Ruta | Función |
|---|---|
| `res/layout/activity_main.xml` | Diseño de la pantalla principal |
| `res/layout/item_pelicula.xml` | Diseño de cada tarjeta |
| `res/layout/activity_formulario.xml` | Diseño del formulario |
| `res/layout/activity_detalle.xml` | Diseño del detalle |
| `res/menu/menu_principal.xml` | Menú de la pantalla principal |
| `res/values/strings.xml` | Textos en español |
| `res/values-en/strings.xml` | Textos en inglés |
| `res/values/arrays.xml` | Opciones de los desplegables |
| `res/values/colors.xml` | Recursos de colores |
| `res/values/themes.xml` | Tema claro |
| `res/values-night/themes.xml` | Tema oscuro |

## 6. Pruebas realizadas

Los siguientes casos de prueba se utilizarán para comprobar el funcionamiento de la aplicación.

**Importante:** completar la columna «Resultado obtenido» después de ejecutar cada prueba en el dispositivo.

| Nº | Casos | Resultados | Captura |
|---|---|---|---|
| 1 | Abrir la aplicación. | Se muestran las tres películas iniciales. | Pendiente |
| 2 | Pulsar una tarjeta de la lista. | Se abre el detalle de la película seleccionada. | Pendiente |
| 3 | Añadir una película rellenando todos los campos. | Se guarda, aparece un Toast y vuelve a la lista. | Pendiente |
| 4 | Intentar guardar el formulario sin título. | Aparece un error en el campo título y se solicita el foco. | Pendiente |
| 5 | Intentar guardar el formulario sin director. | Aparece un error en el campo director y se solicita el foco. | Pendiente |
| 6 | Abrir el formulario y pulsar Cancelar. | Se cierra sin añadir ninguna película. | Pendiente |
| 7 | Marcar una película como vista desde el detalle. | Se actualiza su estado y aparece un aviso. | Pendiente |
| 8 | Intentar borrar una película y cancelar la confirmación. | La película permanece en la colección. | Pendiente |
| 9 | Confirmar el borrado de una película. | Se elimina y aparece un Toast. | Pendiente |
| 10 | Utilizar «Borrar todos» y confirmar. | Se elimina toda la colección y aparece el mensaje de lista vacía. | Pendiente |
| 11 | Abrir «Acerca de» desde el menú. | Se muestra la información de la aplicación. | Pendiente |
| 12 | Pulsar Atrás desde el formulario. | Se cierra el formulario sin guardar la película. | Pendiente |

## 7. Créditos y licencias

Aplicación desarrollada por Farah, Adrián y Daniel como parte de la práctica de la unidad 2 de Programación Multimedia y Dispositivos Móviles

Icono desarrollado mediante una prompt por chatGPT