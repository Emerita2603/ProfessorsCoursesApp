package com.tarea.professorscoursesapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tarea.professorscoursesapp.data.database.AppDatabase
import com.tarea.professorscoursesapp.data.model.Course
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CourseViewModel(application: Application) : AndroidViewModel(application) {

    private val courseDao = AppDatabase.getDatabase(application).courseDao()

    val courses: StateFlow<List<Course>> = courseDao.getAllCourses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertCourse(name: String, credits: Int, professorId: Int) {
        viewModelScope.launch {
            val course = Course(
                name = name,
                credits = credits,
                professorId = professorId
            )
            courseDao.insertCourse(course)
        }
    }

    fun updateCourse(id: Int, name: String, credits: Int, professorId: Int) {
        viewModelScope.launch {
            val course = Course(
                id = id,
                name = name,
                credits = credits,
                professorId = professorId
            )
            courseDao.updateCourse(course)
        }
    }

    fun deleteCourse(course: Course) {
        viewModelScope.launch {
            courseDao.deleteCourse(course)
        }
    }
}