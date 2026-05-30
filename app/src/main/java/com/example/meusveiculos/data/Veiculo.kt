package com.example.meusveiculos.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "veiculos")
data class Veiculo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nome: String,
    val placa: String,
    val dataCadastro: Long = System.currentTimeMillis()
)
