# 📱 ProfessorsCoursesApp

**ProfessorsCoursesApp** es una aplicación Android desarrollada en **Kotlin** utilizando **Jetpack Compose, Room, Navigation Compose y arquitectura MVVM**.

La aplicación permite gestionar **dos entidades relacionadas entre sí**:

- Profesores
- Cursos

Un profesor puede tener **varios cursos asociados**, implementando una relación **1 a N (uno a muchos)** en la base de datos.

Este proyecto fue desarrollado con fines educativos para practicar:

- Arquitectura MVVM
- Persistencia de datos con Room
- Navegación entre pantallas
- Implementación de CRUD

---

# 🚀 Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Room Database
- KSP (Kotlin Symbol Processing)
- Coroutines
- Arquitectura MVVM
- Gradle Kotlin DSL

---

# 🧱 Arquitectura del proyecto

El proyecto sigue el patrón **MVVM (Model - View - ViewModel)** para mantener el código organizado, escalable y fácil de mantener.

```text
UI (Compose Screens)
       ↓
ViewModel
       ↓
DAO
       ↓
Room Database
📂 Estructura del proyecto
com.tarea.professorscoursesapp
│
├── data
│   ├── model
│   │   ├── Professor.kt
│   │   ├── Course.kt
│   │   └── ProfessorWithCourses.kt
│   │
│   ├── dao
│   │   ├── ProfessorDao.kt
│   │   └── CourseDao.kt
│   │
│   └── database
│       └── AppDatabase.kt
│
├── ui
│   ├── navigation
│   │   └── AppNavigation.kt
│   │
│   ├── screens
│   │   ├── ProfessorListScreen.kt
│   │   ├── AddProfessorScreen.kt
│   │   ├── CourseListScreen.kt
│   │   └── AddCourseScreen.kt
│   │
│   └── viewmodel
│       ├── ProfessorViewModel.kt
│       └── CourseViewModel.kt
│
└── MainActivity.kt
🗄️ Base de datos (Room)

Se utiliza Room Database para almacenar la información de profesores y cursos de forma local en el dispositivo.

Entidad: Professor

Representa a un profesor.

@Entity(tableName = "professors")
data class Professor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val specialty: String
)
Entidad: Course

Representa un curso asociado a un profesor.

@Entity(
    tableName = "courses",
    foreignKeys = [
        ForeignKey(
            entity = Professor::class,
            parentColumns = ["id"],
            childColumns = ["professorId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Course(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val credits: Int,
    val professorId: Int
)
Relación entre entidades

Un profesor puede tener varios cursos.

data class ProfessorWithCourses(
    @Embedded val professor: Professor,
    @Relation(
        parentColumn = "id",
        entityColumn = "professorId"
    )
    val courses: List<Course>
)
📊 DAO (Data Access Object)

Los DAO se encargan de realizar operaciones sobre la base de datos.

ProfessorDao

Permite realizar operaciones CRUD sobre los profesores.

Operaciones:

Obtener todos los profesores

Obtener profesor por ID

Insertar profesor

Actualizar profesor

Eliminar profesor

Obtener profesor con sus cursos

CourseDao

Permite realizar operaciones CRUD sobre los cursos.

Operaciones:

Obtener todos los cursos

Obtener curso por ID

Obtener cursos por profesor

Insertar curso

Actualizar curso

Eliminar curso

🧠 ViewModel

Los ViewModel gestionan la lógica de la aplicación y la comunicación entre la interfaz y la base de datos.

ProfessorViewModel

Funciones principales:

Obtener lista de profesores

Insertar profesor

Actualizar profesor

Eliminar profesor

CourseViewModel

Funciones principales:

Obtener lista de cursos

Insertar curso

Actualizar curso

Eliminar curso

🖥️ Pantallas de la aplicación
1️⃣ Lista de Profesores

Permite:

visualizar profesores

eliminar profesores

navegar a cursos

agregar nuevos profesores

2️⃣ Agregar Profesor

Formulario para registrar:

nombre

especialidad

3️⃣ Lista de Cursos

Permite:

visualizar cursos

eliminar cursos

4️⃣ Agregar Curso

Formulario para registrar:

nombre del curso

créditos

ID del profesor

🔀 Navegación

Se implementa Navigation Compose para manejar la navegación entre pantallas.

Rutas principales:

professor_list
add_professor
course_list
add_course
🔧 Funcionalidades implementadas

✔ Crear profesor

✔ Ver lista de profesores

✔ Eliminar profesor

✔ Crear curso

✔ Ver lista de cursos

✔ Eliminar curso

✔ Relación entre profesores y cursos

✔ Persistencia de datos con Room

✔ Arquitectura MVVM

✔ Navegación entre pantallas

📸 Ejemplo de uso

Crear un profesor

Obtener su ID generado automáticamente

Crear un curso asignando ese ID de profesor

Visualizar cursos registrados

🎓 Objetivo del proyecto

El objetivo de esta aplicación es practicar el desarrollo de aplicaciones Android modernas utilizando:

Jetpack Compose

Room Database

Navigation Compose

Arquitectura MVVM

y aplicar conceptos fundamentales como:

persistencia de datos

relaciones entre entidades

separación de responsabilidades

👨‍💻 Autor

Proyecto desarrollado por:

Emerita Chimboras Sandi

como práctica académica para el curso de desarrollo de aplicaciones Android.
