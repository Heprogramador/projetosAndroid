package com.example.meusveiculos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AbastecimentoDao {
    @Query("SELECT * FROM abastecimentos WHERE veiculoId = :veiculoId ORDER BY dataAbastecimento DESC")
    fun getAbastecimentosByVeiculoId(veiculoId: Long): Flow<List<Abastecimento>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(abastecimento: Abastecimento): Long

    @Update
    suspend fun update(abastecimento: Abastecimento)

    @Delete
    suspend fun delete(abastecimento: Abastecimento)

    @Query("SELECT * FROM abastecimentos WHERE id = :id")
    suspend fun getAbastecimentoById(id: Long): Abastecimento?
}
