package com.example.appbdroom.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonaDao {

    // Crear / Insertar
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(persona: PersonaEntity)

    // Leer todos (observables en tiempo real)
    @Query("SELECT * FROM personas")
    fun obtenerTodas(): Flow<List<PersonaEntity>>

    // Leer por teléfono (clave primaria)
    @Query("SELECT * FROM personas WHERE telefono = :telefono")
    suspend fun obtenerPorTelefono(telefono: String): PersonaEntity?

    // Actualizar un registro existente
    @Update
    suspend fun actualizar(persona: PersonaEntity)

    // Eliminar un registro específico
    @Delete
    suspend fun eliminar(persona: PersonaEntity)

    // Eliminar todos los registros
    @Query("DELETE FROM personas")
    suspend fun eliminarTodos()
}
