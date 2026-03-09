package com.tarea.professorscoursesapp.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "courses",
    foreignKeys = [
        ForeignKey(
            entity = Professor::class,
            parentColumns = ["id"],
            childColumns = ["professorId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["professorId"])]
)
data class Course(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val credits: Int,
    val professorId: Int
)