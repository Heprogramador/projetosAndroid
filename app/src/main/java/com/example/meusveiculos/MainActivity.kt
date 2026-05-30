package com.example.meusveiculos

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.meusveiculos.databinding.ActivityMainBinding
import com.example.meusveiculos.data.Veiculo
import com.example.meusveiculos.data.VeiculoTotalRow
import com.example.meusveiculos.ui.VeiculoAdapter
import com.example.meusveiculos.ui.VeiculoViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: VeiculoViewModel
    private lateinit var adapter: VeiculoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[VeiculoViewModel::class.java]

        adapter = VeiculoAdapter(
            emptyList(),
            onClick = { veiculoRow ->
                val intent = Intent(this, VeiculoDetailActivity::class.java)
                intent.putExtra("veiculoId", veiculoRow.id)
                startActivity(intent)
            },
            onLongClick = { veiculoRow ->
                showOpcoesVeiculoDialog(veiculoRow)
            }
        )
        binding.rvVeiculos.layoutManager = LinearLayoutManager(this)
        binding.rvVeiculos.adapter = adapter

        viewModel.allVeiculos.observe(this) { veiculos ->
            adapter.updateList(veiculos)
        }

        binding.btnNovoVeiculo.setOnClickListener {
            showNovoVeiculoDialog()
        }
    }

    private fun showOpcoesVeiculoDialog(veiculoRow: VeiculoTotalRow) {
        AlertDialog.Builder(this)
            .setTitle(veiculoRow.nome)
            .setItems(arrayOf("Editar", "Excluir")) { _, which ->
                when (which) {
                    0 -> showEditarVeiculoDialog(veiculoRow)
                    1 -> {
                        AlertDialog.Builder(this)
                            .setTitle("Excluir Veículo")
                            .setMessage("Deseja excluir ${veiculoRow.nome}?")
                            .setPositiveButton("Sim") { _, _ ->
                                viewModel.deleteVeiculo(Veiculo(id = veiculoRow.id, nome = veiculoRow.nome, placa = veiculoRow.placa, dataCadastro = veiculoRow.dataCadastro))
                            }
                            .setNegativeButton("Não", null)
                            .show()
                    }
                }
            }
            .show()
    }

    private fun showEditarVeiculoDialog(veiculoRow: VeiculoTotalRow) {
        val layout = layoutInflater.inflate(R.layout.dialog_veiculo, null)
        val etNome = layout.findViewById<EditText>(R.id.etNome)
        val etPlaca = layout.findViewById<EditText>(R.id.etPlaca)
        etNome.setText(veiculoRow.nome)
        etPlaca.setText(veiculoRow.placa)

        MaterialAlertDialogBuilder(this)
            .setTitle("Editar Veículo")
            .setView(layout)
            .setPositiveButton("Salvar") { dialog, _ ->
                val nome = etNome.text.toString().trim()
                val placa = etPlaca.text.toString().trim()
                if (nome.isNotEmpty() && placa.isNotEmpty()) {
                    viewModel.updateVeiculo(Veiculo(id = veiculoRow.id, nome = nome, placa = placa, dataCadastro = veiculoRow.dataCadastro))
                }
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun showNovoVeiculoDialog() {
        val layout = layoutInflater.inflate(R.layout.dialog_veiculo, null)
        val etNome = layout.findViewById<EditText>(R.id.etNome)
        val etPlaca = layout.findViewById<EditText>(R.id.etPlaca)

        MaterialAlertDialogBuilder(this)
            .setTitle("Novo Veículo")
            .setView(layout)
            .setPositiveButton("Salvar") { dialog, _ ->
                val nome = etNome.text.toString().trim()
                val placa = etPlaca.text.toString().trim()
                if (nome.isNotEmpty() && placa.isNotEmpty()) {
                    viewModel.insertVeiculo(nome, placa)
                }
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
