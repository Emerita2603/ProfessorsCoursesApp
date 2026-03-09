package com.tarea.professorscoursesapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.tarea.professorscoursesapp.data.dao.CourseDao
import com.tarea.professorscoursesapp.data.dao.ProfessorDao
import com.tarea.professorscoursesapp.data.model.Course
import com.tarea.professorscoursesapp.data.model.Professor

@Database(
    entities = [Professor::class, Course::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun professorDao(): ProfessorDao
    abstract fun courseDao(): CourseDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "professors_courses_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}