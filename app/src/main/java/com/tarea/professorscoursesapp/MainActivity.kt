package com.tarea.professorscoursesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.tarea.professorscoursesapp.ui.navigation.AppNavigation
import com.tarea.professorscoursesapp.ui.theme.ProfessorsCoursesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProfessorsCoursesAppTheme {
                AppNavigation()
            }
        }
    }
}