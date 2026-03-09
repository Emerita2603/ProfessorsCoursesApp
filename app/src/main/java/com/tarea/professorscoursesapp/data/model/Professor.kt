package com.tarea.professorscoursesapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "professors")
data class Professor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val specialty: String
)