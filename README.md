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

### AVISO: Los colores presentados en las imágenes son ligeramente diferentes a los que se ven en la aplicación debido a que los retocamos un poco en el último momento
### Caso 1
- Abrir la aplicación
  - Se muestran las tres películas iniciales

  ![Pantalla principal](images/Captura%20de%20pantalla%202026-12-08%20170233.png)

### Caso 2
- Pulsar una tarjeta de la lista
  - Se abre el detalle de la película seleccionada

  ![Detalle](images/detalle.png)

### Caso 3
- Añadir una película rellenando todos los campos
  - Se guarda, aparece un Toast y vuelve a la lista

  ![Formulario](images/formulario1.png)

  ![Formulario](images/formulario2.png)

### Caso 4
- Intentar guardar el formulario sin título
  - Aparece un error en el campo título

  ![Error de título](images/formularioError1.png)

### Caso 5
- Intentar guardar el formulario sin director
  - Aparece un error en el campo director

  ![Error de director](images/formularioError2.png)

### Caso 6
- Marcar una película como vista desde el detalle
  - Se actualiza su estado y aparece un aviso

  ![Aviso del detalle](images/detalleAviso.png)

### Caso 7
- Intentar borrar una película
  - Aparece un aviso de confirmación

  ![Confirmación de borrado](images/AvisoBorrar.png)

### Caso 8
- Confirmar el borrado de una película
  - Se elimina de la lista

  ![Película borrada](images/PeliBorrada.png)

### Caso 9
- Utilizar «Borrar todos» y confirmar
  - Se elimina toda la colección y aparece el mensaje de lista vacía

  ![Borrar todos](images/TodoBorrar.png)

### Caso 10
- Abrir «Acerca de» desde el menú
  - Se muestra la información de la aplicación

  ![Menú](images/Menu.png)

  ![Acerca de](images/AcercaDe.png)

## 7. Matriz de configuraciones

### Caso 1
- Girar el dispositivo con el formulario rellenado
  - Se mantienen los datos introducidos en el formulario

### Caso 2
- Girar el dispositivo con un diálogo abierto
  - El diálogo sigue mostrándose correctamente

### Caso 3
- Activar el tema oscuro
  - La aplicación cambia a su apariencia de tema oscuro

### Caso 4
- Cambiar el idioma del dispositivo a inglés
  - Los textos de la aplicación aparecen traducidos al inglés

### Caso 5
- Aumentar el tamaño de letra del dispositivo
  - Los textos de la aplicación se adaptan al nuevo tamaño

### Caso 6
- Cerrar el proceso de la aplicación
  - La aplicación vuelve a iniciarse correctamente al abrirla de nuevo

## 8. Problemas conocidos

- Interfaz escasa
- Al añadir una película en un idioma y luego cambiar el idioma, algunos datos se quedan en el idioma original en vez de traducirse

## 9. Créditos y licencias

Aplicación desarrollada por Farah, Adrián y Daniel como parte de la práctica de la unidad 2 de Programación Multimedia y Dispositivos Móviles

Icono desarrollado mediante una prompt por chatGPT