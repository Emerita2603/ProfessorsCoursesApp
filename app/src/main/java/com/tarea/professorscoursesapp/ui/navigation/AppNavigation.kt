package com.tarea.professorscoursesapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tarea.professorscoursesapp.ui.screens.AddCourseScreen
import com.tarea.professorscoursesapp.ui.screens.AddProfessorScreen
import com.tarea.professorscoursesapp.ui.screens.CourseListScreen
import com.tarea.professorscoursesapp.ui.screens.ProfessorListScreen
import com.tarea.professorscoursesapp.ui.viewmodel.CourseViewModel
import com.tarea.professorscoursesapp.ui.viewmodel.ProfessorViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val professorViewModel: ProfessorViewModel = viewModel()
    val courseViewModel: CourseViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "professor_list"
    ) {
        composable("professor_list") {
            ProfessorListScreen(
                navController = navController,
                professorViewModel = professorViewModel
            )
        }

        composable("add_professor") {
            AddProfessorScreen(
                navController = navController,
                professorViewModel = professorViewModel
            )
        }

        composable("course_list") {
            CourseListScreen(
                navController = navController,
                courseViewModel = courseViewModel
            )
        }

        composable("add_course") {
            AddCourseScreen(
                navController = navController,
                courseViewModel = courseViewModel
            )
        }
    }
}