package com.example.meusveiculos.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "abastecimentos",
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
data class Abastecimento(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val veiculoId: Long,
    val km: Int? = null,
    val litros: Double? = null,
    val valorLitro: Double? = null,
    val total: Double? = null,
    val posto: String? = null,
    val dataAbastecimento: Long,
    val dataCadastro: Long = System.currentTimeMillis()
)
