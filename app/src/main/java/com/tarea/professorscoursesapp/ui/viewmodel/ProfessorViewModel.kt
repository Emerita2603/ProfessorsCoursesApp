package com.tarea.professorscoursesapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tarea.professorscoursesapp.data.database.AppDatabase
import com.tarea.professorscoursesapp.data.model.Professor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfessorViewModel(application: Application) : AndroidViewModel(application) {

    private val professorDao = AppDatabase.getDatabase(application).professorDao()

    val professors: StateFlow<List<Professor>> = professorDao.getAllProfessors()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertProfessor(name: String, specialty: String) {
        viewModelScope.launch {
            val professor = Professor(
                name = name,
                specialty = specialty
            )
            professorDao.insertProfessor(professor)
        }
    }

    fun updateProfessor(id: Int, name: String, specialty: String) {
        viewModelScope.launch {
            val professor = Professor(
                id = id,
                name = name,
                specialty = specialty
            )
            professorDao.updateProfessor(professor)
        }
    }

    fun deleteProfessor(professor: Professor) {
        viewModelScope.launch {
            professorDao.deleteProfessor(professor)
        }
    }
}