package com.example.meusveiculos.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "manutencoes",
    foreignKeys = [
        ForeignKey(
            entity = Veiculo::class,
            parentColumns = ["id"],
            childColumns = ["veiculoId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("veiculoId")]
)
data class Manutencao(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val veiculoId: Long,
    val descricao: String,
    val km: Int? = null,
    val valor: Double? = null,
    val dataManutencao: Long,
    val dataCadastro: Long = System.currentTimeMillis()
)
