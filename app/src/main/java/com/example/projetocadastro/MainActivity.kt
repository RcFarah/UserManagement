package com.example.projetocadastro

import android.os.Bundle
import android.widget.Toast
import android.content.Intent
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.projetocadastro.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.UUID

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val usuarioViewModel: UsuarioViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSearchUser.setOnClickListener {
            startActivity(Intent(this, BuscaUsuariosActivity::class.java))
        }

        val usuarioId = intent.getStringExtra("usuarioId")
        if (usuarioId.isNullOrEmpty()) {
            binding.btnAddOrUpdateUser.text = getString(R.string.adicionar_usuario)
            binding.btnAddOrUpdateUser.setOnClickListener {
                inserirUsuario()
            }
        } else {
            binding.btnAddOrUpdateUser.text = getString(R.string.atualizar_usuario)
            binding.btnAddOrUpdateUser.setOnClickListener {
                atualizarUsuario(usuarioId)
            }
            preencherCamposParaEdicao(usuarioId)
        }
    }

    private fun inserirUsuario() {
        try {
            Log.d("MainActivity", "Operação de usuário foi chamada.")
            val nome = binding.nomeEditText.text?.toString() ?: ""
            val email = binding.emailEditText.text?.toString() ?: ""
            val telefone = binding.telefoneEditText.text?.toString() ?: ""
            val endereco = binding.enderecoEditText.text?.toString() ?: ""

            if (nome.isEmpty() || email.isEmpty() || telefone.isEmpty() || endereco.isEmpty()) {
                Toast.makeText(this, getString(R.string.preencha_todos_os_campos), Toast.LENGTH_SHORT).show()
                return
            }

            if (!Utils.isEmailValid(email)) {
                Toast.makeText(this, getString(R.string.email_invalido), Toast.LENGTH_SHORT).show()
                return
            }

            if (!Utils.isTelefoneValid(telefone)) {
                Toast.makeText(this, getString(R.string.telefone_invalido), Toast.LENGTH_SHORT).show()
                return
            }

            val usuarioId = intent.getStringExtra("usuarioId")
            val usuario = Usuario(id = usuarioId ?: UUID.randomUUID().toString(), nome = nome, email = email, telefone = telefone, endereco = endereco)

            if (usuarioId.isNullOrEmpty()) {
                usuarioViewModel.inserirUsuario(usuario)
            } else {
                usuarioViewModel.atualizarUsuario(usuario)
            }
        } catch (e: Exception) {
            Log.e("MainActivity", "Erro ao inserir ou atualizar usuário", e)
        }
    }

    private fun atualizarUsuario(usuarioId: String) {
        try {
            // Recupere e atualize o usuário existente
            val nome = binding.nomeEditText.text?.toString() ?: ""
            val email = binding.emailEditText.text?.toString() ?: ""
            val telefone = binding.telefoneEditText.text?.toString() ?: ""
            val endereco = binding.enderecoEditText.text?.toString() ?: ""

            val usuario = Usuario(id = usuarioId, nome = nome, email = email, telefone = telefone, endereco = endereco)
            usuarioViewModel.atualizarUsuario(usuario)
        } catch (e: Exception) {
            Log.e("MainActivity", "Erro ao atualizar usuário", e)
        }
    }

    private fun preencherCamposParaEdicao(usuarioId: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val usuario = usuarioViewModel.buscarUsuarioPorId(usuarioId)
            runOnUiThread {
                if (usuario != null) {
                    binding.nomeEditText.setText(usuario.nome)
                    binding.emailEditText.setText(usuario.email)
                    binding.telefoneEditText.setText(usuario.telefone)
                    binding.enderecoEditText.setText(usuario.endereco)
                } else {
                    Toast.makeText(this@MainActivity, "Usuário não encontrado", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun limparCampos() {
        binding.nomeEditText.text?.clear()
        binding.emailEditText.text?.clear()
        binding.telefoneEditText.text?.clear()
        binding.enderecoEditText.text?.clear()
    }
}