package com.example.projetocadastro

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projetocadastro.databinding.ActivityBuscaUsuariosBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BuscaUsuariosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBuscaUsuariosBinding
    private lateinit var usuarioViewModel: UsuarioViewModel
    private lateinit var adapter: UsuarioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuscaUsuariosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        usuarioViewModel = ViewModelProvider(this).get(UsuarioViewModel::class.java)

        binding.recyclerViewBusca.layoutManager = LinearLayoutManager(this)
        adapter = UsuarioAdapter(emptyList(), this::editarUsuario, this::deletarUsuario)
        binding.recyclerViewBusca.adapter = adapter

        usuarioViewModel.usuariosFiltrados.observe(this) { usuarios ->
            adapter.updateData(usuarios ?: emptyList())
        }

        binding.searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                usuarioViewModel.filtrarUsuarios(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun editarUsuario(usuario: Usuario) {
        val intent = Intent(this, MainActivity::class.java).apply {
            putExtra("usuarioId", usuario.id)
        }
        startActivity(intent)
    }

    private fun deletarUsuario(id: String) {
        AlertDialog.Builder(this)
            .setTitle("Excluir Usuário")
            .setMessage("Tem certeza que deseja excluir este usuário?")
            .setPositiveButton("Sim") { dialog, which ->
                // Chame a função de deletar do ViewModel passando o ID como String diretamente
                usuarioViewModel.deletarUsuario(id)
            }
            .setNegativeButton("Não", null)
            .show()
    }
}
