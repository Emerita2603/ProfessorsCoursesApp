package com.tarea.professorscoursesapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.tarea.professorscoursesapp.data.model.Professor
import com.tarea.professorscoursesapp.data.model.ProfessorWithCourses
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfessorDao {

    @Query("SELECT * FROM professors ORDER BY id DESC")
    fun getAllProfessors(): Flow<List<Professor>>

    @Query("SELECT * FROM professors WHERE id = :id")
    suspend fun getProfessorById(id: Int): Professor?

    @Transaction
    @Query("SELECT * FROM professors WHERE id = :id")
    suspend fun getProfessorWithCoursesById(id: Int): ProfessorWithCourses?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfessor(professor: Professor)

    @Update
    suspend fun updateProfessor(professor: Professor)

    @Delete
    suspend fun deleteProfessor(professor: Professor)
}