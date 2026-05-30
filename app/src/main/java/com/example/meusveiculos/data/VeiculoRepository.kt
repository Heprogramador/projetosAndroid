package com.example.meusveiculos.data

import kotlinx.coroutines.flow.Flow

class VeiculoRepository(
    private val veiculoDao: VeiculoDao,
    private val manutencaoDao: ManutencaoDao,
    private val abastecimentoDao: AbastecimentoDao
) {

    val allVeiculosComTotais: Flow<List<VeiculoTotalRow>> = veiculoDao.getAllVeiculosComTotais()

    suspend fun insertVeiculo(veiculo: Veiculo): Long = veiculoDao.insert(veiculo)

    suspend fun updateVeiculo(veiculo: Veiculo) = veiculoDao.update(veiculo)

    suspend fun deleteVeiculo(veiculo: Veiculo) = veiculoDao.delete(veiculo)

    suspend fun getVeiculoById(id: Long): Veiculo? = veiculoDao.getVeiculoById(id)

    fun getManutencoesByVeiculoId(veiculoId: Long): Flow<List<Manutencao>> =
        manutencaoDao.getManutencoesByVeiculoId(veiculoId)

    suspend fun insertManutencao(manutencao: Manutencao): Long = manutencaoDao.insert(manutencao)

    suspend fun updateManutencao(manutencao: Manutencao) = manutencaoDao.update(manutencao)

    suspend fun deleteManutencao(manutencao: Manutencao) = manutencaoDao.delete(manutencao)

    fun getAbastecimentosByVeiculoId(veiculoId: Long): Flow<List<Abastecimento>> =
        abastecimentoDao.getAbastecimentosByVeiculoId(veiculoId)

    suspend fun insertAbastecimento(abastecimento: Abastecimento): Long = abastecimentoDao.insert(abastecimento)

    suspend fun updateAbastecimento(abastecimento: Abastecimento) = abastecimentoDao.update(abastecimento)

    suspend fun deleteAbastecimento(abastecimento: Abastecimento) = abastecimentoDao.delete(abastecimento)
}
