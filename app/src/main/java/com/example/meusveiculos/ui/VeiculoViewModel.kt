package com.example.meusveiculos.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.meusveiculos.data.Abastecimento
import com.example.meusveiculos.data.AppDatabase
import com.example.meusveiculos.data.Manutencao
import com.example.meusveiculos.data.Veiculo
import com.example.meusveiculos.data.VeiculoRepository
import com.example.meusveiculos.data.VeiculoTotalRow
import kotlinx.coroutines.launch

class VeiculoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: VeiculoRepository
    val allVeiculos: LiveData<List<VeiculoTotalRow>>

    private val _currentVeiculo = MutableLiveData<Veiculo?>()
    val currentVeiculo: LiveData<Veiculo?> = _currentVeiculo

    init {
        val db = AppDatabase.getInstance(application)
        repository = VeiculoRepository(db.veiculoDao(), db.manutencaoDao(), db.abastecimentoDao())
        allVeiculos = repository.allVeiculosComTotais.asLiveData()
    }

    fun insertVeiculo(nome: String, placa: String) {
        viewModelScope.launch {
            repository.insertVeiculo(Veiculo(nome = nome, placa = placa))
        }
    }

    fun updateVeiculo(veiculo: Veiculo) {
        viewModelScope.launch {
            repository.updateVeiculo(veiculo)
        }
    }

    fun deleteVeiculo(veiculo: Veiculo) {
        viewModelScope.launch {
            repository.deleteVeiculo(veiculo)
        }
    }

    fun setCurrentVeiculo(veiculo: Veiculo?) {
        _currentVeiculo.value = veiculo
    }

    fun getManutencoesByVeiculoId(veiculoId: Long): LiveData<List<Manutencao>> {
        return repository.getManutencoesByVeiculoId(veiculoId).asLiveData()
    }

    fun insertManutencao(veiculoId: Long, descricao: String, km: Int?, valor: Double?, dataManutencao: Long) {
        viewModelScope.launch {
            repository.insertManutencao(
                Manutencao(veiculoId = veiculoId, descricao = descricao, km = km, valor = valor, dataManutencao = dataManutencao)
            )
        }
    }

    fun updateManutencao(manutencao: Manutencao) {
        viewModelScope.launch {
            repository.updateManutencao(manutencao)
        }
    }

    fun deleteManutencao(manutencao: Manutencao) {
        viewModelScope.launch {
            repository.deleteManutencao(manutencao)
        }
    }

    fun getAbastecimentosByVeiculoId(veiculoId: Long): LiveData<List<Abastecimento>> {
        return repository.getAbastecimentosByVeiculoId(veiculoId).asLiveData()
    }

    fun insertAbastecimento(
        veiculoId: Long, km: Int?, litros: Double?, valorLitro: Double?,
        total: Double?, posto: String?, dataAbastecimento: Long
    ) {
        viewModelScope.launch {
            repository.insertAbastecimento(
                Abastecimento(
                    veiculoId = veiculoId, km = km, litros = litros,
                    valorLitro = valorLitro, total = total, posto = posto,
                    dataAbastecimento = dataAbastecimento
                )
            )
        }
    }

    fun updateAbastecimento(abastecimento: Abastecimento) {
        viewModelScope.launch {
            repository.updateAbastecimento(abastecimento)
        }
    }

    fun deleteAbastecimento(abastecimento: Abastecimento) {
        viewModelScope.launch {
            repository.deleteAbastecimento(abastecimento)
        }
    }
}
