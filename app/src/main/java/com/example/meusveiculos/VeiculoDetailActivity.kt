package com.example.meusveiculos

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.meusveiculos.data.Abastecimento
import com.example.meusveiculos.data.Manutencao
import com.example.meusveiculos.databinding.ActivityVeiculoDetailBinding
import com.example.meusveiculos.ui.AbastecimentoAdapter
import com.example.meusveiculos.ui.ManutencaoAdapter
import com.example.meusveiculos.ui.VeiculoViewModel
import java.util.Calendar

class VeiculoDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVeiculoDetailBinding
    private lateinit var viewModel: VeiculoViewModel
    private lateinit var manutencaoAdapter: ManutencaoAdapter
    private lateinit var abastecimentoAdapter: AbastecimentoAdapter
    private var veiculoId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVeiculoDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[VeiculoViewModel::class.java]

        veiculoId = intent.getLongExtra("veiculoId", -1)

        viewModel.allVeiculos.observe(this) { veiculos ->
            val veiculo = veiculos.find { it.id == veiculoId }
            veiculo?.let {
                binding.tvVeiculoNome.text = it.nome
                binding.tvVeiculoPlaca.text = it.placa
            }
        }

        manutencaoAdapter = ManutencaoAdapter(emptyList()) { manutencao ->
            showOpcoesManutencaoDialog(manutencao)
        }
        binding.rvManutencoes.layoutManager = LinearLayoutManager(this)
        binding.rvManutencoes.adapter = manutencaoAdapter

        abastecimentoAdapter = AbastecimentoAdapter(emptyList()) { abastecimento ->
            showOpcoesAbastecimentoDialog(abastecimento)
        }
        binding.rvAbastecimentos.layoutManager = LinearLayoutManager(this)
        binding.rvAbastecimentos.adapter = abastecimentoAdapter

        viewModel.getManutencoesByVeiculoId(veiculoId).observe(this) { manutencoes ->
            manutencaoAdapter.updateList(manutencoes)
        }

        viewModel.getAbastecimentosByVeiculoId(veiculoId).observe(this) { abastecimentos ->
            abastecimentoAdapter.updateList(abastecimentos)
        }

        binding.btnNovaManutencao.setOnClickListener {
            showNovaManutencaoDialog()
        }

        binding.btnNovoAbastecimento.setOnClickListener {
            showNovoAbastecimentoDialog()
        }
    }

    // --- Manutenção ---

    private fun showOpcoesManutencaoDialog(manutencao: Manutencao) {
        AlertDialog.Builder(this)
            .setTitle(manutencao.descricao)
            .setItems(arrayOf("Editar", "Excluir")) { _, which ->
                when (which) {
                    0 -> showEditarManutencaoDialog(manutencao)
                    1 -> {
                        AlertDialog.Builder(this)
                            .setTitle("Excluir Manutenção")
                            .setMessage("Deseja excluir esta manutenção?")
                            .setPositiveButton("Sim") { _, _ ->
                                viewModel.deleteManutencao(manutencao)
                            }
                            .setNegativeButton("Não", null)
                            .show()
                    }
                }
            }
            .show()
    }

    private fun showEditarManutencaoDialog(manutencao: Manutencao) {
        val layout = layoutInflater.inflate(R.layout.dialog_manutencao, null)
        val etDescricao = layout.findViewById<EditText>(R.id.etDescricao)
        val etKm = layout.findViewById<EditText>(R.id.etKm)
        val etValor = layout.findViewById<EditText>(R.id.etValor)
        etDescricao.setText(manutencao.descricao)
        if (manutencao.km != null) etKm.setText(manutencao.km.toString())
        if (manutencao.valor != null) etValor.setText(String.format("%.2f", manutencao.valor))

        val cal = Calendar.getInstance().apply { timeInMillis = manutencao.dataManutencao }
        val dialog = AlertDialog.Builder(this)
            .setTitle("Editar Manutenção")
            .setView(layout)
            .setPositiveButton("Salvar", null)
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val descricao = etDescricao.text.toString().trim()
                if (descricao.isEmpty()) {
                    etDescricao.error = "Informe a descrição"
                    return@setOnClickListener
                }
                val km = etKm.text.toString().trim().toIntOrNull()
                val valor = etValor.text.toString().trim().toDoubleOrNull()
                DatePickerDialog(this, { _, year, month, dayOfMonth ->
                    cal.set(year, month, dayOfMonth, 0, 0, 0)
                    viewModel.updateManutencao(manutencao.copy(descricao = descricao, km = km, valor = valor, dataManutencao = cal.timeInMillis))
                    dialog.dismiss()
                }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
            }
        }
        dialog.show()
    }

    private fun showNovaManutencaoDialog() {
        val layout = layoutInflater.inflate(R.layout.dialog_manutencao, null)
        val etDescricao = layout.findViewById<EditText>(R.id.etDescricao)
        val etKm = layout.findViewById<EditText>(R.id.etKm)
        val etValor = layout.findViewById<EditText>(R.id.etValor)
        val cal = Calendar.getInstance()

        val dialog = AlertDialog.Builder(this)
            .setTitle("Nova Manutenção")
            .setView(layout)
            .setPositiveButton("Próximo", null)
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val descricao = etDescricao.text.toString().trim()
                if (descricao.isEmpty()) { etDescricao.error = "Informe a descrição"; return@setOnClickListener }
                val km = etKm.text.toString().trim().toIntOrNull()
                val valor = etValor.text.toString().trim().toDoubleOrNull()
                DatePickerDialog(this, { _, year, month, dayOfMonth ->
                    cal.set(year, month, dayOfMonth, 0, 0, 0)
                    viewModel.insertManutencao(veiculoId, descricao, km, valor, cal.timeInMillis)
                    dialog.dismiss()
                }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
            }
        }
        dialog.show()
    }

    // --- Abastecimento ---

    private fun showOpcoesAbastecimentoDialog(abastecimento: Abastecimento) {
        AlertDialog.Builder(this)
            .setTitle("Abastecimento")
            .setItems(arrayOf("Editar", "Excluir")) { _, which ->
                when (which) {
                    0 -> showEditarAbastecimentoDialog(abastecimento)
                    1 -> {
                        AlertDialog.Builder(this)
                            .setTitle("Excluir Abastecimento")
                            .setMessage("Deseja excluir este abastecimento?")
                            .setPositiveButton("Sim") { _, _ ->
                                viewModel.deleteAbastecimento(abastecimento)
                            }
                            .setNegativeButton("Não", null)
                            .show()
                    }
                }
            }
            .show()
    }

    private fun showEditarAbastecimentoDialog(abastecimento: Abastecimento) {
        val layout = layoutInflater.inflate(R.layout.dialog_abastecimento, null)
        val etKm = layout.findViewById<EditText>(R.id.etKm)
        val etLitros = layout.findViewById<EditText>(R.id.etLitros)
        val etValorLitro = layout.findViewById<EditText>(R.id.etValorLitro)
        val etPosto = layout.findViewById<EditText>(R.id.etPosto)

        if (abastecimento.km != null) etKm.setText(abastecimento.km.toString())
        if (abastecimento.litros != null) etLitros.setText(String.format("%.2f", abastecimento.litros))
        if (abastecimento.valorLitro != null) etValorLitro.setText(String.format("%.2f", abastecimento.valorLitro))
        if (abastecimento.posto != null) etPosto.setText(abastecimento.posto)

        val cal = Calendar.getInstance().apply { timeInMillis = abastecimento.dataAbastecimento }

        val dialog = AlertDialog.Builder(this)
            .setTitle("Editar Abastecimento")
            .setView(layout)
            .setPositiveButton("Salvar", null)
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val km = etKm.text.toString().trim().toIntOrNull()
                val litros = etLitros.text.toString().trim().toDoubleOrNull()
                val valorLitro = etValorLitro.text.toString().trim().toDoubleOrNull()
                val posto = etPosto.text.toString().trim().takeIf { it.isNotEmpty() }
                val total = if (litros != null && valorLitro != null) litros * valorLitro else null

                DatePickerDialog(this, { _, year, month, dayOfMonth ->
                    cal.set(year, month, dayOfMonth, 0, 0, 0)
                    viewModel.updateAbastecimento(
                        abastecimento.copy(km = km, litros = litros, valorLitro = valorLitro, total = total, posto = posto, dataAbastecimento = cal.timeInMillis)
                    )
                    dialog.dismiss()
                }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
            }
        }
        dialog.show()
    }

    private fun showNovoAbastecimentoDialog() {
        val layout = layoutInflater.inflate(R.layout.dialog_abastecimento, null)
        val etKm = layout.findViewById<EditText>(R.id.etKm)
        val etLitros = layout.findViewById<EditText>(R.id.etLitros)
        val etValorLitro = layout.findViewById<EditText>(R.id.etValorLitro)
        val etPosto = layout.findViewById<EditText>(R.id.etPosto)
        val cal = Calendar.getInstance()

        val dialog = AlertDialog.Builder(this)
            .setTitle("Novo Abastecimento")
            .setView(layout)
            .setPositiveButton("Próximo", null)
            .setNegativeButton("Cancelar", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val km = etKm.text.toString().trim().toIntOrNull()
                val litros = etLitros.text.toString().trim().toDoubleOrNull()
                val valorLitro = etValorLitro.text.toString().trim().toDoubleOrNull()
                val posto = etPosto.text.toString().trim().takeIf { it.isNotEmpty() }
                val total = if (litros != null && valorLitro != null) litros * valorLitro else null

                DatePickerDialog(this, { _, year, month, dayOfMonth ->
                    cal.set(year, month, dayOfMonth, 0, 0, 0)
                    viewModel.insertAbastecimento(veiculoId, km, litros, valorLitro, total, posto, cal.timeInMillis)
                    dialog.dismiss()
                }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
            }
        }
        dialog.show()
    }
}
