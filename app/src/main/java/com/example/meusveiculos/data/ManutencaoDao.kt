package com.example.meusveiculos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ManutencaoDao {
    @Query("SELECT * FROM manutencoes WHERE veiculoId = :veiculoId ORDER BY dataManutencao DESC")
    fun getManutencoesByVeiculoId(veiculoId: Long): Flow<List<Manutencao>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(manutencao: Manutencao): Long

    @Update
    suspend fun update(manutencao: Manutencao)

    @Delete
    suspend fun delete(manutencao: Manutencao)

    @Query("SELECT * FROM manutencoes WHERE id = :id")
    suspend fun getManutencaoById(id: Long): Manutencao?
}
