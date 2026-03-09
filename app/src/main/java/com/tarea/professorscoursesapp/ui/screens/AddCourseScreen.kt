package com.tarea.professorscoursesapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tarea.professorscoursesapp.ui.viewmodel.CourseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCourseScreen(
    navController: NavController,
    courseViewModel: CourseViewModel
) {
    var name by remember { mutableStateOf("") }
    var credits by remember { mutableStateOf("") }
    var professorId by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Curso") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre del curso") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = credits,
                onValueChange = { credits = it },
                label = { Text("Créditos") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = professorId,
                onValueChange = { professorId = it },
                label = { Text("ID del profesor") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val creditsInt = credits.toIntOrNull()
                    val professorIdInt = professorId.toIntOrNull()

                    if (
                        name.isNotBlank() &&
                        creditsInt != null &&
                        professorIdInt != null
                    ) {
                        courseViewModel.insertCourse(
                            name = name,
                            credits = creditsInt,
                            professorId = professorIdInt
                        )
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Curso")
            }
        }
    }
}