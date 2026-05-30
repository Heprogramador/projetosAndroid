package com.example.meusveiculos.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface VeiculoDao {
    @Query("SELECT * FROM veiculos ORDER BY dataCadastro DESC")
    fun getAllVeiculos(): Flow<List<Veiculo>>

    @Query("""
        SELECT v.id, v.nome, v.placa, v.dataCadastro,
          COALESCE((SELECT SUM(m.valor) FROM manutencoes m WHERE m.veiculoId = v.id), 0) AS totalManutencao,
          COALESCE((SELECT SUM(a.total) FROM abastecimentos a WHERE a.veiculoId = v.id), 0) AS totalAbastecimento,
          COALESCE(
            (SELECT MAX(sub.km) FROM (
              SELECT m.km FROM manutencoes m WHERE m.veiculoId = v.id AND m.km IS NOT NULL
              UNION ALL
              SELECT a.km FROM abastecimentos a WHERE a.veiculoId = v.id AND a.km IS NOT NULL
            ) sub),
            0
          ) AS ultimoKm
        FROM veiculos v
        ORDER BY v.dataCadastro DESC
    """)
    fun getAllVeiculosComTotais(): Flow<List<VeiculoTotalRow>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(veiculo: Veiculo): Long

    @Update
    suspend fun update(veiculo: Veiculo)

    @Delete
    suspend fun delete(veiculo: Veiculo)

    @Query("SELECT * FROM veiculos WHERE id = :id")
    suspend fun getVeiculoById(id: Long): Veiculo?
}
