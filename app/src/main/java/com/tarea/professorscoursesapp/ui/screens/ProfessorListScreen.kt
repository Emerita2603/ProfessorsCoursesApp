package com.tarea.professorscoursesapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tarea.professorscoursesapp.data.model.Professor
import com.tarea.professorscoursesapp.ui.viewmodel.ProfessorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfessorListScreen(
    navController: NavController,
    professorViewModel: ProfessorViewModel
) {
    val professors by professorViewModel.professors.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profesores") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("add_professor") }
            ) {
                Text("+")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Button(
                onClick = { navController.navigate("course_list") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Ir a Cursos")
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(professors) { professor ->
                    ProfessorItem(
                        professor = professor,
                        onDelete = { professorViewModel.deleteProfessor(professor) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfessorItem(
    professor: Professor,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = professor.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Especialidad: ${professor.specialty}",
                style = MaterialTheme.typography.bodyMedium
            )

            TextButton(
                onClick = onDelete,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Eliminar")
            }
        }
    }
}